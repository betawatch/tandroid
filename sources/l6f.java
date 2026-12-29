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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class l6f {
    public static final t4i a;
    public static final cq6 b;

    static {
        j4i.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new q6f();
        } else if (i >= 28) {
            a = new p6f();
        } else if (i >= 26) {
            a = new o6f();
        } else {
            if (i >= 24) {
                if (n6f.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new n6f();
                }
            }
            a = new m6f();
        }
        b = new cq6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, vs4 vs4Var, Resources resources, int i, String str, int i2, int i3, ur urVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 28;
        if (vs4Var instanceof ys4) {
            ys4 ys4Var = (ys4) vs4Var;
            String str2 = ys4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new n99(urVar, typeface, b2));
                return typeface;
            }
            byte b4 = 1;
            boolean z = ys4Var.d == 0;
            int i4 = ys4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            q8b q8bVar = new q8b((byte) 7);
            q8bVar.b = urVar;
            os4 os4Var = ys4Var.b;
            os4 os4Var2 = ys4Var.a;
            if (os4Var != null) {
                Object[] objArr = {os4Var2, os4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr2 = {os4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b5 = 3;
            xk0 xk0Var = new xk0(handler, (byte) 3);
            c57 c57Var = new c57(q8bVar, xk0Var, (byte) 12);
            if (!z) {
                String a3 = us4.a(i3, unmodifiableList);
                typeface2 = (Typeface) us4.a.a(a3);
                if (typeface2 != null) {
                    xk0Var.execute(new trg(q8bVar, typeface2, b5));
                } else {
                    ss4 ss4Var = new ss4(c57Var, b3);
                    synchronized (us4.c) {
                        qva qvaVar = us4.d;
                        ArrayList arrayList3 = (ArrayList) qvaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(ss4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(ss4Var);
                            qvaVar.put(a3, arrayList4);
                            rs4 rs4Var = new rs4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = us4.b;
                            ss4 ss4Var2 = new ss4(a3, b4);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            wz1 wz1Var = new wz1();
                            wz1Var.b = rs4Var;
                            wz1Var.c = ss4Var2;
                            wz1Var.d = handler2;
                            threadPoolExecutor.execute(wz1Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    ej6.j("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                os4 os4Var3 = (os4) unmodifiableList.get(0);
                cq6 cq6Var = us4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{os4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = us4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) us4.a.a(a4);
                if (typeface2 != null) {
                    xk0Var.execute(new trg(q8bVar, typeface2, b5));
                } else if (i4 == -1) {
                    Object[] objArr3 = {os4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr3[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    ts4 b6 = us4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    c57Var.F(b6);
                    a2 = b6.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    ts4 ts4Var = (ts4) us4.b.submit(new rs4(a4, context, os4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    c57Var.F(ts4Var);
                                    a2 = ts4Var.a;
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
                        ((xk0) c57Var.c).execute(new bx((q8b) c57Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (ws4) vs4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new n99(urVar, a2, b2));
            } else {
                urVar.f();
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
