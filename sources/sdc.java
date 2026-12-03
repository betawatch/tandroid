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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class sdc {
    public static final o8f a;
    public static final lm6 b;

    static {
        c8f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new xdc();
        } else if (i >= 28) {
            a = new wdc();
        } else if (i >= 26) {
            a = new vdc();
        } else {
            if (i >= 24) {
                if (udc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new udc();
                }
            }
            a = new tdc();
        }
        b = new lm6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, vq4 vq4Var, Resources resources, int i, String str, int i2, int i3, vq vqVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 22;
        if (vq4Var instanceof yq4) {
            yq4 yq4Var = (yq4) vq4Var;
            String str2 = yq4Var.e;
            a2 = null;
            boolean z = false;
            Object[] objArr = 0;
            if (str2 != null && !str2.isEmpty()) {
                typeface = Typeface.create(str2, 0);
                Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                if (typeface != null) {
                }
            }
            typeface = null;
            if (typeface != null) {
                new Handler(Looper.getMainLooper()).post(new s49(vqVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = yq4Var.d == 0;
            int i4 = yq4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            yt8 yt8Var = new yt8((byte) 25);
            yt8Var.b = vqVar;
            oq4 oq4Var = yq4Var.b;
            oq4 oq4Var2 = yq4Var.a;
            if (oq4Var != null) {
                Object[] objArr3 = {oq4Var2, oq4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {oq4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            yj0 yj0Var = new yj0(handler, (byte) 3);
            o17 o17Var = new o17(yt8Var, yj0Var, z, (byte) 12);
            if (objArr2 != true) {
                String a3 = uq4.a(i3, unmodifiableList);
                typeface2 = (Typeface) uq4.a.a(a3);
                if (typeface2 != null) {
                    yj0Var.execute(new cxd(yt8Var, typeface2, b4));
                } else {
                    sq4 sq4Var = new sq4((Object) o17Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (uq4.c) {
                        lra lraVar = uq4.d;
                        ArrayList arrayList3 = (ArrayList) lraVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(sq4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(sq4Var);
                            lraVar.put(a3, arrayList4);
                            rq4 rq4Var = new rq4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = uq4.b;
                            sq4 sq4Var2 = new sq4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            xz1 xz1Var = new xz1();
                            xz1Var.b = rq4Var;
                            xz1Var.c = sq4Var2;
                            xz1Var.d = handler2;
                            threadPoolExecutor.execute(xz1Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    pf6.i("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                oq4 oq4Var3 = (oq4) unmodifiableList.get(0);
                lm6 lm6Var = uq4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{oq4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = uq4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) uq4.a.a(a4);
                if (typeface2 != null) {
                    yj0Var.execute(new cxd(yt8Var, typeface2, b4));
                } else if (i4 == -1) {
                    Object[] objArr5 = {oq4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr5[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    tq4 b5 = uq4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    o17Var.N(b5);
                    a2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    tq4 tq4Var = (tq4) uq4.b.submit(new rq4(a4, context, oq4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    o17Var.N(tq4Var);
                                    a2 = tq4Var.a;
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
                        ((yj0) o17Var.c).execute(new fw((yt8) o17Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (wq4) vq4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new s49(vqVar, a2, b2));
            } else {
                vqVar.e();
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
