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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class jac {
    public static final o4f a;
    public static final oj6 b;

    static {
        o3f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new oac();
        } else if (i >= 28) {
            a = new nac();
        } else if (i >= 26) {
            a = new mac();
        } else {
            if (i >= 24) {
                if (lac.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new lac();
                }
            }
            a = new kac();
        }
        b = new oj6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, zo4 zo4Var, Resources resources, int i, String str, int i2, int i3, iq iqVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 20;
        if (zo4Var instanceof cp4) {
            cp4 cp4Var = (cp4) zo4Var;
            String str2 = cp4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new v19(iqVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = cp4Var.d == 0;
            int i4 = cp4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            gh9 gh9Var = new gh9((byte) 18);
            gh9Var.b = iqVar;
            so4 so4Var = cp4Var.b;
            so4 so4Var2 = cp4Var.a;
            if (so4Var != null) {
                Object[] objArr3 = {so4Var2, so4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {so4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            zi0 zi0Var = new zi0(handler, (byte) 3);
            uy6 uy6Var = new uy6(gh9Var, zi0Var, z, (byte) 12);
            if (objArr2 != true) {
                String a3 = yo4.a(i3, unmodifiableList);
                typeface2 = (Typeface) yo4.a.a(a3);
                if (typeface2 != null) {
                    zi0Var.execute(new ftd(gh9Var, typeface2, b4));
                } else {
                    wo4 wo4Var = new wo4((Object) uy6Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (yo4.c) {
                        goa goaVar = yo4.d;
                        ArrayList arrayList3 = (ArrayList) goaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(wo4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(wo4Var);
                            goaVar.put(a3, arrayList4);
                            vo4 vo4Var = new vo4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = yo4.b;
                            wo4 wo4Var2 = new wo4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            xy1 xy1Var = new xy1();
                            xy1Var.b = vo4Var;
                            xy1Var.c = wo4Var2;
                            xy1Var.d = handler2;
                            threadPoolExecutor.execute(xy1Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    kr5.i("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                so4 so4Var3 = (so4) unmodifiableList.get(0);
                oj6 oj6Var = yo4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{so4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = yo4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) yo4.a.a(a4);
                if (typeface2 != null) {
                    zi0Var.execute(new ftd(gh9Var, typeface2, b4));
                } else if (i4 == -1) {
                    Object[] objArr5 = {so4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr5[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    xo4 b5 = yo4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    uy6Var.F(b5);
                    a2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    xo4 xo4Var = (xo4) yo4.b.submit(new vo4(a4, context, so4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    uy6Var.F(xo4Var);
                                    a2 = xo4Var.a;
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
                        ((zi0) uy6Var.c).execute(new sv((gh9) uy6Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (ap4) zo4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new v19(iqVar, a2, b2));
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
