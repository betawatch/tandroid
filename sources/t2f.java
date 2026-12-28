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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class t2f {
    public static final b1i a;
    public static final hp6 b;

    static {
        s0i.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new y2f();
        } else if (i >= 28) {
            a = new x2f();
        } else if (i >= 26) {
            a = new w2f();
        } else {
            if (i >= 24) {
                if (v2f.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new v2f();
                }
            }
            a = new u2f();
        }
        b = new hp6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, us4 us4Var, Resources resources, int i, String str, int i2, int i3, ur urVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 23;
        if (us4Var instanceof xs4) {
            xs4 xs4Var = (xs4) us4Var;
            String str2 = xs4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new e89(urVar, typeface, b2));
                return typeface;
            }
            byte b4 = 1;
            boolean z = xs4Var.d == 0;
            int i4 = xs4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            x6b x6bVar = new x6b((byte) 7);
            x6bVar.b = urVar;
            ns4 ns4Var = xs4Var.b;
            ns4 ns4Var2 = xs4Var.a;
            if (ns4Var != null) {
                Object[] objArr = {ns4Var2, ns4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr2 = {ns4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b5 = 3;
            xk0 xk0Var = new xk0(handler, (byte) 3);
            v37 v37Var = new v37(x6bVar, xk0Var, (byte) 12);
            if (!z) {
                String a3 = ts4.a(i3, unmodifiableList);
                typeface2 = (Typeface) ts4.a.a(a3);
                if (typeface2 != null) {
                    xk0Var.execute(new zng(x6bVar, typeface2, b5));
                } else {
                    rs4 rs4Var = new rs4(v37Var, b3);
                    synchronized (ts4.c) {
                        wta wtaVar = ts4.d;
                        ArrayList arrayList3 = (ArrayList) wtaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(rs4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(rs4Var);
                            wtaVar.put(a3, arrayList4);
                            qs4 qs4Var = new qs4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = ts4.b;
                            rs4 rs4Var2 = new rs4(a3, b4);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            vz1 vz1Var = new vz1();
                            vz1Var.b = qs4Var;
                            vz1Var.c = rs4Var2;
                            vz1Var.d = handler2;
                            threadPoolExecutor.execute(vz1Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    ji6.l("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                ns4 ns4Var3 = (ns4) unmodifiableList.get(0);
                hp6 hp6Var = ts4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{ns4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = ts4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) ts4.a.a(a4);
                if (typeface2 != null) {
                    xk0Var.execute(new zng(x6bVar, typeface2, b5));
                } else if (i4 == -1) {
                    Object[] objArr3 = {ns4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr3[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    ss4 b6 = ts4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    v37Var.F(b6);
                    a2 = b6.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    ss4 ss4Var = (ss4) ts4.b.submit(new qs4(a4, context, ns4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    v37Var.F(ss4Var);
                                    a2 = ss4Var.a;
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
                        ((xk0) v37Var.c).execute(new bx((x6b) v37Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (vs4) us4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new e89(urVar, a2, b2));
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
