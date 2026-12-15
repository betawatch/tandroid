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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class aic {
    public static final kdf a;
    public static final gp6 b;

    static {
        adf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new fic();
        } else if (i >= 28) {
            a = new eic();
        } else if (i >= 26) {
            a = new dic();
        } else {
            if (i >= 24) {
                if (cic.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new cic();
                }
            }
            a = new bic();
        }
        b = new gp6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        if (r2.equals(r7) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, zr4 zr4Var, Resources resources, int i, String str, int i2, int i3, ir irVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        byte b2 = 11;
        if (zr4Var instanceof cs4) {
            cs4 cs4Var = (cs4) zr4Var;
            String str2 = cs4Var.e;
            Typeface typeface2 = null;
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
                new Handler(Looper.getMainLooper()).post(new gk9(irVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = cs4Var.d == 0;
            int i4 = cs4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            c09 c09Var = new c09((byte) 21);
            c09Var.b = irVar;
            sr4 sr4Var = cs4Var.b;
            sr4 sr4Var2 = cs4Var.a;
            if (sr4Var != null) {
                Object[] objArr3 = {sr4Var2, sr4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {sr4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            jk0 jk0Var = new jk0(handler, (byte) 3);
            x37 x37Var = new x37(c09Var, jk0Var, z, b2);
            if (objArr2 != true) {
                String a3 = yr4.a(i3, unmodifiableList);
                Typeface typeface3 = (Typeface) yr4.a.a(a3);
                if (typeface3 != null) {
                    jk0Var.execute(new p1e(c09Var, typeface3, b4));
                    typeface2 = typeface3;
                } else {
                    wr4 wr4Var = new wr4((Object) x37Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (yr4.c) {
                        ova ovaVar = yr4.d;
                        ArrayList arrayList3 = (ArrayList) ovaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(wr4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(wr4Var);
                            ovaVar.put(a3, arrayList4);
                            vr4 vr4Var = new vr4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = yr4.b;
                            wr4 wr4Var2 = new wr4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            b02 b02Var = new b02();
                            b02Var.b = vr4Var;
                            b02Var.c = wr4Var2;
                            b02Var.d = handler2;
                            threadPoolExecutor.execute(b02Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    ji6.j("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                sr4 sr4Var3 = (sr4) unmodifiableList.get(0);
                gp6 gp6Var = yr4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{sr4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = yr4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                Typeface typeface4 = (Typeface) yr4.a.a(a4);
                if (typeface4 != null) {
                    jk0Var.execute(new p1e(c09Var, typeface4, b4));
                    typeface2 = typeface4;
                } else if (i4 == -1) {
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = new Object[]{sr4Var3}[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    xr4 b5 = yr4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    x37Var.M(b5);
                    typeface2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    xr4 xr4Var = (xr4) yr4.b.submit(new vr4(a4, context, sr4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    x37Var.M(xr4Var);
                                    typeface2 = xr4Var.a;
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
                        ((jk0) x37Var.c).execute(new pw((c09) x37Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (as4) zr4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new gk9(irVar, a2, b2));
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
