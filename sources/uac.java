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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class uac {
    public static final a5f a;
    public static final jk6 b;

    static {
        a4f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new zac();
        } else if (i >= 28) {
            a = new yac();
        } else if (i >= 26) {
            a = new xac();
        } else {
            if (i >= 24) {
                if (wac.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new wac();
                }
            }
            a = new vac();
        }
        b = new jk6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, ep4 ep4Var, Resources resources, int i, String str, int i2, int i3, ir irVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 18;
        if (ep4Var instanceof hp4) {
            hp4 hp4Var = (hp4) ep4Var;
            String str2 = hp4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new d29(irVar, typeface, b2));
                return typeface;
            }
            byte b4 = 1;
            boolean z = hp4Var.d == 0;
            int i4 = hp4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            dr8 dr8Var = new dr8((byte) 25);
            dr8Var.b = irVar;
            xo4 xo4Var = hp4Var.b;
            xo4 xo4Var2 = hp4Var.a;
            if (xo4Var != null) {
                Object[] objArr = {xo4Var2, xo4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr2 = {xo4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b5 = 3;
            zj0 zj0Var = new zj0(handler, (byte) 3);
            si2 si2Var = new si2((Object) dr8Var, (Object) zj0Var, (byte) 14);
            if (!z) {
                String a3 = dp4.a(i3, unmodifiableList);
                typeface2 = (Typeface) dp4.a.a(a3);
                if (typeface2 != null) {
                    zj0Var.execute(new ttd(dr8Var, typeface2, b5));
                } else {
                    bp4 bp4Var = new bp4(si2Var, b3);
                    synchronized (dp4.c) {
                        poa poaVar = dp4.d;
                        ArrayList arrayList3 = (ArrayList) poaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(bp4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(bp4Var);
                            poaVar.put(a3, arrayList4);
                            ap4 ap4Var = new ap4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = dp4.b;
                            bp4 bp4Var2 = new bp4(a3, b4);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            uz1 uz1Var = new uz1();
                            uz1Var.b = ap4Var;
                            uz1Var.c = bp4Var2;
                            uz1Var.d = handler2;
                            threadPoolExecutor.execute(uz1Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    no5.i("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                xo4 xo4Var3 = (xo4) unmodifiableList.get(0);
                jk6 jk6Var = dp4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{xo4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = dp4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) dp4.a.a(a4);
                if (typeface2 != null) {
                    zj0Var.execute(new ttd(dr8Var, typeface2, b5));
                } else if (i4 == -1) {
                    Object[] objArr3 = {xo4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr3[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    cp4 b6 = dp4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    si2Var.O(b6);
                    a2 = b6.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    cp4 cp4Var = (cp4) dp4.b.submit(new ap4(a4, context, xo4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    si2Var.O(cp4Var);
                                    a2 = cp4Var.a;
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
                        ((zj0) si2Var.c).execute(new sw((dr8) si2Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (fp4) ep4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new d29(irVar, a2, b2));
            } else {
                irVar.b();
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
