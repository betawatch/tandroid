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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class pae {
    public static final q8h a;
    public static final nv6 b;

    static {
        i8h.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new uae();
        } else if (i >= 28) {
            a = new tae();
        } else if (i >= 26) {
            a = new sae();
        } else {
            if (i >= 24) {
                if (rae.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new rae();
                }
            }
            a = new qae();
        }
        b = new nv6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, sw4 sw4Var, Resources resources, int i, String str, int i2, int i3, hs hsVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 23;
        if (sw4Var instanceof vw4) {
            vw4 vw4Var = (vw4) sw4Var;
            String str2 = vw4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new eg9(hsVar, typeface, b2));
                return typeface;
            }
            byte b4 = 1;
            boolean z = vw4Var.d == 0;
            int i4 = vw4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            d79 d79Var = new d79();
            d79Var.b = hsVar;
            lw4 lw4Var = vw4Var.b;
            lw4 lw4Var2 = vw4Var.a;
            if (lw4Var != null) {
                Object[] objArr = {lw4Var2, lw4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr2 = {lw4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b5 = 3;
            rl0 rl0Var = new rl0(handler, (byte) 3);
            ea7 ea7Var = new ea7((Object) d79Var, (Object) rl0Var, (byte) 12);
            if (!z) {
                String a3 = rw4.a(i3, unmodifiableList);
                typeface2 = (Typeface) rw4.a.a(a3);
                if (typeface2 != null) {
                    rl0Var.execute(new dwf(d79Var, typeface2, b5));
                } else {
                    pw4 pw4Var = new pw4(ea7Var, b3);
                    synchronized (rw4.c) {
                        y3b y3bVar = rw4.d;
                        ArrayList arrayList3 = (ArrayList) y3bVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(pw4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(pw4Var);
                            y3bVar.put(a3, arrayList4);
                            ow4 ow4Var = new ow4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = rw4.b;
                            pw4 pw4Var2 = new pw4(a3, b4);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            p12 p12Var = new p12();
                            p12Var.b = ow4Var;
                            p12Var.c = pw4Var2;
                            p12Var.d = handler2;
                            threadPoolExecutor.execute(p12Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    no6.j("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                lw4 lw4Var3 = (lw4) unmodifiableList.get(0);
                nv6 nv6Var = rw4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{lw4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = rw4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) rw4.a.a(a4);
                if (typeface2 != null) {
                    rl0Var.execute(new dwf(d79Var, typeface2, b5));
                } else if (i4 == -1) {
                    Object[] objArr3 = {lw4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr3[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    qw4 b6 = rw4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    ea7Var.C(b6);
                    a2 = b6.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    qw4 qw4Var = (qw4) rw4.b.submit(new ow4(a4, context, lw4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    ea7Var.C(qw4Var);
                                    a2 = qw4Var.a;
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
                        ((rl0) ea7Var.c).execute(new px((d79) ea7Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (tw4) sw4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new eg9(hsVar, a2, b2));
            } else {
                hsVar.f();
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
