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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class sdc {
    public static final p8f a;
    public static final km6 b;

    static {
        d8f.a("TypefaceCompat static init");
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
        b = new km6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, uq4 uq4Var, Resources resources, int i, String str, int i2, int i3, uq uqVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 22;
        if (uq4Var instanceof xq4) {
            xq4 xq4Var = (xq4) uq4Var;
            String str2 = xq4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new s49(uqVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = xq4Var.d == 0;
            int i4 = xq4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            yt8 yt8Var = new yt8((byte) 25);
            yt8Var.b = uqVar;
            nq4 nq4Var = xq4Var.b;
            nq4 nq4Var2 = xq4Var.a;
            if (nq4Var != null) {
                Object[] objArr3 = {nq4Var2, nq4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {nq4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            xj0 xj0Var = new xj0(handler, (byte) 3);
            n17 n17Var = new n17(yt8Var, xj0Var, z, (byte) 12);
            if (objArr2 != true) {
                String a3 = tq4.a(i3, unmodifiableList);
                typeface2 = (Typeface) tq4.a.a(a3);
                if (typeface2 != null) {
                    xj0Var.execute(new dxd(yt8Var, typeface2, b4));
                } else {
                    rq4 rq4Var = new rq4((Object) n17Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (tq4.c) {
                        lra lraVar = tq4.d;
                        ArrayList arrayList3 = (ArrayList) lraVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(rq4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(rq4Var);
                            lraVar.put(a3, arrayList4);
                            qq4 qq4Var = new qq4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = tq4.b;
                            rq4 rq4Var2 = new rq4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            wz1 wz1Var = new wz1();
                            wz1Var.b = qq4Var;
                            wz1Var.c = rq4Var2;
                            wz1Var.d = handler2;
                            threadPoolExecutor.execute(wz1Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    of6.i("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                nq4 nq4Var3 = (nq4) unmodifiableList.get(0);
                km6 km6Var = tq4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{nq4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = tq4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) tq4.a.a(a4);
                if (typeface2 != null) {
                    xj0Var.execute(new dxd(yt8Var, typeface2, b4));
                } else if (i4 == -1) {
                    Object[] objArr5 = {nq4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr5[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    sq4 b5 = tq4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    n17Var.N(b5);
                    a2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    sq4 sq4Var = (sq4) tq4.b.submit(new qq4(a4, context, nq4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    n17Var.N(sq4Var);
                                    a2 = sq4Var.a;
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
                        ((xj0) n17Var.c).execute(new ew((yt8) n17Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (vq4) uq4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new s49(uqVar, a2, b2));
            } else {
                uqVar.e();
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
