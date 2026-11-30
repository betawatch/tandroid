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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class qbc {
    public static final j6f a;
    public static final sk6 b;

    static {
        h5f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new vbc();
        } else if (i >= 28) {
            a = new ubc();
        } else if (i >= 26) {
            a = new tbc();
        } else {
            if (i >= 24) {
                if (sbc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new sbc();
                }
            }
            a = new rbc();
        }
        b = new sk6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, ep4 ep4Var, Resources resources, int i, String str, int i2, int i3, iq iqVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 21;
        if (ep4Var instanceof hp4) {
            hp4 hp4Var = (hp4) ep4Var;
            String str2 = hp4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new c39(iqVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = hp4Var.d == 0;
            int i4 = hp4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            es8 es8Var = new es8((byte) 25);
            es8Var.b = iqVar;
            xo4 xo4Var = hp4Var.b;
            xo4 xo4Var2 = hp4Var.a;
            if (xo4Var != null) {
                Object[] objArr3 = {xo4Var2, xo4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {xo4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            zi0 zi0Var = new zi0(handler, (byte) 3);
            vz6 vz6Var = new vz6(es8Var, zi0Var, z, (byte) 12);
            if (objArr2 != true) {
                String a3 = dp4.a(i3, unmodifiableList);
                typeface2 = (Typeface) dp4.a.a(a3);
                if (typeface2 != null) {
                    zi0Var.execute(new avd(es8Var, typeface2, b4));
                } else {
                    bp4 bp4Var = new bp4((Object) vz6Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (dp4.c) {
                        npa npaVar = dp4.d;
                        ArrayList arrayList3 = (ArrayList) npaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(bp4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(bp4Var);
                            npaVar.put(a3, arrayList4);
                            ap4 ap4Var = new ap4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = dp4.b;
                            bp4 bp4Var2 = new bp4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            xy1 xy1Var = new xy1();
                            xy1Var.b = ap4Var;
                            xy1Var.c = bp4Var2;
                            xy1Var.d = handler2;
                            threadPoolExecutor.execute(xy1Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    wd6.i("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                xo4 xo4Var3 = (xo4) unmodifiableList.get(0);
                sk6 sk6Var = dp4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{xo4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = dp4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) dp4.a.a(a4);
                if (typeface2 != null) {
                    zi0Var.execute(new avd(es8Var, typeface2, b4));
                } else if (i4 == -1) {
                    Object[] objArr5 = {xo4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr5[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    cp4 b5 = dp4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    vz6Var.F(b5);
                    a2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    cp4 cp4Var = (cp4) dp4.b.submit(new ap4(a4, context, xo4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    vz6Var.F(cp4Var);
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
                        ((zi0) vz6Var.c).execute(new sv((es8) vz6Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (fp4) ep4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new c39(iqVar, a2, b2));
            } else {
                iqVar.b();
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
