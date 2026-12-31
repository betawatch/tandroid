// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class qef {
    public static final wdi a;
    public static final lm6 b;

    static {
        pdi.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new vef();
        } else if (i >= 28) {
            a = new uef();
        } else if (i >= 26) {
            a = new tef();
        } else {
            if (i >= 24) {
                if (sef.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new sef();
                }
            }
            a = new ref();
        }
        b = new lm6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, hq4 hq4Var, Resources resources, int i, String str, int i2, int i3, wr wrVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 28;
        if (hq4Var instanceof kq4) {
            kq4 kq4Var = (kq4) hq4Var;
            String str2 = kq4Var.e;
            a2 = null;
            byte b3 = 0;
            if (str2 != null && !str2.isEmpty()) {
                typeface = Typeface.create(str2, 0);
                Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                if (typeface != null) {
                }
            }
            typeface = null;
            if (typeface != null) {
                new Handler(Looper.getMainLooper()).post(new e49(wrVar, typeface, b2));
                return typeface;
            }
            byte b4 = 1;
            boolean z = kq4Var.d == 0;
            int i4 = kq4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            ina inaVar = new ina((byte) 9);
            inaVar.b = wrVar;
            aq4 aq4Var = kq4Var.b;
            aq4 aq4Var2 = kq4Var.a;
            if (aq4Var != null) {
                Object[] objArr = {aq4Var2, aq4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr2 = {aq4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b5 = 3;
            rk0 rk0Var = new rk0(handler, (byte) 3);
            e17 e17Var = new e17(inaVar, rk0Var, (byte) 12);
            if (!z) {
                String a3 = gq4.a(i3, unmodifiableList);
                typeface2 = (Typeface) gq4.a.a(a3);
                if (typeface2 != null) {
                    rk0Var.execute(new hzg(inaVar, typeface2, b5));
                } else {
                    eq4 eq4Var = new eq4(e17Var, b3);
                    synchronized (gq4.c) {
                        zoa zoaVar = gq4.d;
                        ArrayList arrayList3 = (ArrayList) zoaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(eq4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(eq4Var);
                            zoaVar.put(a3, arrayList4);
                            dq4 dq4Var = new dq4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = gq4.b;
                            eq4 eq4Var2 = new eq4(a3, b4);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            ty1 ty1Var = new ty1();
                            ty1Var.b = dq4Var;
                            ty1Var.c = eq4Var2;
                            ty1Var.d = handler2;
                            threadPoolExecutor.execute(ty1Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    qf6.j("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                aq4 aq4Var3 = (aq4) unmodifiableList.get(0);
                lm6 lm6Var = gq4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{aq4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = gq4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) gq4.a.a(a4);
                if (typeface2 != null) {
                    rk0Var.execute(new hzg(inaVar, typeface2, b5));
                } else if (i4 == -1) {
                    Object[] objArr3 = {aq4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr3[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    fq4 b6 = gq4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    e17Var.v(b6);
                    a2 = b6.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    fq4 fq4Var = (fq4) gq4.b.submit(new dq4(a4, context, aq4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    e17Var.v(fq4Var);
                                    a2 = fq4Var.a;
                                } catch (ExecutionException e) {
                                    throw new RuntimeException(e);
                                }
                            } catch (TimeoutException unused) {
                                throw new InterruptedException("timeout");
                            }
                        } catch (InterruptedException e2) {
                            throw e2;
                        }
                    } catch (InterruptedException unused2) {
                        ((rk0) e17Var.c).execute(new yw((ina) e17Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (iq4) hq4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new e49(wrVar, a2, b2));
            } else {
                wrVar.f();
            }
        }
        if (a2 != null) {
            b.b(b(resources, i, str, i2, i3), a2);
        }
        return a2;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
