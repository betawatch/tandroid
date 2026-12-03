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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class rdc {
    public static final o8f a;
    public static final jm6 b;

    static {
        c8f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new wdc();
        } else if (i >= 28) {
            a = new vdc();
        } else if (i >= 26) {
            a = new udc();
        } else {
            if (i >= 24) {
                if (tdc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new tdc();
                }
            }
            a = new sdc();
        }
        b = new jm6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, tq4 tq4Var, Resources resources, int i, String str, int i2, int i3, uq uqVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 22;
        if (tq4Var instanceof wq4) {
            wq4 wq4Var = (wq4) tq4Var;
            String str2 = wq4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new r49(uqVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = wq4Var.d == 0;
            int i4 = wq4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            xt8 xt8Var = new xt8((byte) 25);
            xt8Var.b = uqVar;
            mq4 mq4Var = wq4Var.b;
            mq4 mq4Var2 = wq4Var.a;
            if (mq4Var != null) {
                Object[] objArr3 = {mq4Var2, mq4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {mq4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            xj0 xj0Var = new xj0(handler, (byte) 3);
            m17 m17Var = new m17(xt8Var, xj0Var, z, (byte) 12);
            if (objArr2 != true) {
                String a3 = sq4.a(i3, unmodifiableList);
                typeface2 = (Typeface) sq4.a.a(a3);
                if (typeface2 != null) {
                    xj0Var.execute(new cxd(xt8Var, typeface2, b4));
                } else {
                    qq4 qq4Var = new qq4((Object) m17Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (sq4.c) {
                        kra kraVar = sq4.d;
                        ArrayList arrayList3 = (ArrayList) kraVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(qq4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(qq4Var);
                            kraVar.put(a3, arrayList4);
                            pq4 pq4Var = new pq4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = sq4.b;
                            qq4 qq4Var2 = new qq4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            wz1 wz1Var = new wz1();
                            wz1Var.b = pq4Var;
                            wz1Var.c = qq4Var2;
                            wz1Var.d = handler2;
                            threadPoolExecutor.execute(wz1Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    nf6.i("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                mq4 mq4Var3 = (mq4) unmodifiableList.get(0);
                jm6 jm6Var = sq4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{mq4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = sq4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) sq4.a.a(a4);
                if (typeface2 != null) {
                    xj0Var.execute(new cxd(xt8Var, typeface2, b4));
                } else if (i4 == -1) {
                    Object[] objArr5 = {mq4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr5[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    rq4 b5 = sq4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    m17Var.N(b5);
                    a2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    rq4 rq4Var = (rq4) sq4.b.submit(new pq4(a4, context, mq4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    m17Var.N(rq4Var);
                                    a2 = rq4Var.a;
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
                        ((xj0) m17Var.c).execute(new ew((xt8) m17Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (uq4) tq4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new r49(uqVar, a2, b2));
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
