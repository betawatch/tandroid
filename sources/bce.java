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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class bce {
    public static final eah a;
    public static final pv6 b;

    static {
        v9h.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new gce();
        } else if (i >= 28) {
            a = new fce();
        } else if (i >= 26) {
            a = new ece();
        } else {
            if (i >= 24) {
                if (dce.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new dce();
                }
            }
            a = new cce();
        }
        b = new pv6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, tw4 tw4Var, Resources resources, int i, String str, int i2, int i3, hs hsVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 26;
        if (tw4Var instanceof ww4) {
            ww4 ww4Var = (ww4) tw4Var;
            String str2 = ww4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new wg9(hsVar, typeface, b2));
                return typeface;
            }
            byte b4 = 1;
            boolean z = ww4Var.d == 0;
            int i4 = ww4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            c89 c89Var = new c89();
            c89Var.b = hsVar;
            mw4 mw4Var = ww4Var.b;
            mw4 mw4Var2 = ww4Var.a;
            if (mw4Var != null) {
                Object[] objArr = {mw4Var2, mw4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr2 = {mw4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b5 = 3;
            rl0 rl0Var = new rl0(handler, (byte) 3);
            sa7 sa7Var = new sa7((Object) c89Var, (Object) rl0Var, (byte) 12);
            if (!z) {
                String a3 = sw4.a(i3, unmodifiableList);
                typeface2 = (Typeface) sw4.a.a(a3);
                if (typeface2 != null) {
                    rl0Var.execute(new sxf(c89Var, typeface2, b5));
                } else {
                    qw4 qw4Var = new qw4(sa7Var, b3);
                    synchronized (sw4.c) {
                        x4b x4bVar = sw4.d;
                        ArrayList arrayList3 = (ArrayList) x4bVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(qw4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(qw4Var);
                            x4bVar.put(a3, arrayList4);
                            pw4 pw4Var = new pw4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = sw4.b;
                            qw4 qw4Var2 = new qw4(a3, b4);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            q12 q12Var = new q12();
                            q12Var.b = pw4Var;
                            q12Var.c = qw4Var2;
                            q12Var.d = handler2;
                            threadPoolExecutor.execute(q12Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    po6.j("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                mw4 mw4Var3 = (mw4) unmodifiableList.get(0);
                pv6 pv6Var = sw4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{mw4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = sw4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) sw4.a.a(a4);
                if (typeface2 != null) {
                    rl0Var.execute(new sxf(c89Var, typeface2, b5));
                } else if (i4 == -1) {
                    Object[] objArr3 = {mw4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr3[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    rw4 b6 = sw4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    sa7Var.C(b6);
                    a2 = b6.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    rw4 rw4Var = (rw4) sw4.b.submit(new pw4(a4, context, mw4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    sa7Var.C(rw4Var);
                                    a2 = rw4Var.a;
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
                        ((rl0) sa7Var.c).execute(new px((c89) sa7Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (uw4) tw4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new wg9(hsVar, a2, b2));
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
