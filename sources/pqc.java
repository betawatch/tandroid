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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class pqc {
    public static final eof a;
    public static final mu6 b;

    static {
        vnf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new uqc();
        } else if (i >= 28) {
            a = new tqc();
        } else if (i >= 26) {
            a = new sqc();
        } else {
            if (i >= 24) {
                if (rqc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new rqc();
                }
            }
            a = new qqc();
        }
        b = new mu6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, vv4 vv4Var, Resources resources, int i, String str, int i2, int i3, jr jrVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 24;
        if (vv4Var instanceof yv4) {
            yv4 yv4Var = (yv4) vv4Var;
            String str2 = yv4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new of9(jrVar, typeface, b2));
                return typeface;
            }
            byte b4 = 1;
            boolean z = yv4Var.d == 0;
            int i4 = yv4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            pf9 pf9Var = new pf9();
            pf9Var.b = jrVar;
            ov4 ov4Var = yv4Var.b;
            ov4 ov4Var2 = yv4Var.a;
            if (ov4Var != null) {
                Object[] objArr = {ov4Var2, ov4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr2 = {ov4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b5 = 3;
            uk0 uk0Var = new uk0(handler, (byte) 3);
            yk2 yk2Var = new yk2((Object) pf9Var, (Object) uk0Var, (byte) 13);
            if (!z) {
                String a3 = uv4.a(i3, unmodifiableList);
                typeface2 = (Typeface) uv4.a.a(a3);
                if (typeface2 != null) {
                    uk0Var.execute(new vbe(pf9Var, typeface2, b5));
                } else {
                    sv4 sv4Var = new sv4(yk2Var, b3);
                    synchronized (uv4.c) {
                        j3b j3bVar = uv4.d;
                        ArrayList arrayList3 = (ArrayList) j3bVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(sv4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(sv4Var);
                            j3bVar.put(a3, arrayList4);
                            rv4 rv4Var = new rv4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = uv4.b;
                            sv4 sv4Var2 = new sv4(a3, b4);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            z02 z02Var = new z02();
                            z02Var.b = rv4Var;
                            z02Var.c = sv4Var2;
                            z02Var.d = handler2;
                            threadPoolExecutor.execute(z02Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    nn6.k("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                ov4 ov4Var3 = (ov4) unmodifiableList.get(0);
                mu6 mu6Var = uv4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{ov4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = uv4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) uv4.a.a(a4);
                if (typeface2 != null) {
                    uk0Var.execute(new vbe(pf9Var, typeface2, b5));
                } else if (i4 == -1) {
                    Object[] objArr3 = {ov4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr3[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    tv4 b6 = uv4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    yk2Var.Y(b6);
                    a2 = b6.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    tv4 tv4Var = (tv4) uv4.b.submit(new rv4(a4, context, ov4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    yk2Var.Y(tv4Var);
                                    a2 = tv4Var.a;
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
                        ((uk0) yk2Var.c).execute(new rw((pf9) yk2Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (wv4) vv4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new of9(jrVar, a2, b2));
            } else {
                jrVar.f();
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
