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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class phc {
    public static final wcf a;
    public static final bp6 b;

    static {
        mcf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new uhc();
        } else if (i >= 28) {
            a = new thc();
        } else if (i >= 26) {
            a = new shc();
        } else {
            if (i >= 24) {
                if (rhc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new rhc();
                }
            }
            a = new qhc();
        }
        b = new bp6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, wr4 wr4Var, Resources resources, int i, String str, int i2, int i3, ir irVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 10;
        if (wr4Var instanceof zr4) {
            zr4 zr4Var = (zr4) wr4Var;
            String str2 = zr4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new ak9(irVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = zr4Var.d == 0;
            int i4 = zr4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            uz8 uz8Var = new uz8((byte) 21);
            uz8Var.b = irVar;
            pr4 pr4Var = zr4Var.b;
            pr4 pr4Var2 = zr4Var.a;
            if (pr4Var != null) {
                Object[] objArr3 = {pr4Var2, pr4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {pr4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            jk0 jk0Var = new jk0(handler, (byte) 3);
            r37 r37Var = new r37(uz8Var, jk0Var, z, (byte) 11);
            if (objArr2 != true) {
                String a3 = vr4.a(i3, unmodifiableList);
                typeface2 = (Typeface) vr4.a.a(a3);
                if (typeface2 != null) {
                    jk0Var.execute(new b1e(uz8Var, typeface2, b4));
                } else {
                    tr4 tr4Var = new tr4((Object) r37Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (vr4.c) {
                        iva ivaVar = vr4.d;
                        ArrayList arrayList3 = (ArrayList) ivaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(tr4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(tr4Var);
                            ivaVar.put(a3, arrayList4);
                            sr4 sr4Var = new sr4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = vr4.b;
                            tr4 tr4Var2 = new tr4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            b02 b02Var = new b02();
                            b02Var.b = sr4Var;
                            b02Var.c = tr4Var2;
                            b02Var.d = handler2;
                            threadPoolExecutor.execute(b02Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    ei6.j("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                pr4 pr4Var3 = (pr4) unmodifiableList.get(0);
                bp6 bp6Var = vr4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{pr4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = vr4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) vr4.a.a(a4);
                if (typeface2 != null) {
                    jk0Var.execute(new b1e(uz8Var, typeface2, b4));
                } else if (i4 == -1) {
                    Object[] objArr5 = {pr4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr5[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    ur4 b5 = vr4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    r37Var.M(b5);
                    a2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    ur4 ur4Var = (ur4) vr4.b.submit(new sr4(a4, context, pr4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    r37Var.M(ur4Var);
                                    a2 = ur4Var.a;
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
                        ((jk0) r37Var.c).execute(new pw((uz8) r37Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (xr4) wr4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new ak9(irVar, a2, b2));
            } else {
                irVar.e();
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
