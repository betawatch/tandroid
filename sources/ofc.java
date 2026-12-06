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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ofc {
    public static final paf a;
    public static final an6 b;

    static {
        caf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new tfc();
        } else if (i >= 28) {
            a = new sfc();
        } else if (i >= 26) {
            a = new rfc();
        } else {
            if (i >= 24) {
                if (qfc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new qfc();
                }
            }
            a = new pfc();
        }
        b = new an6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, fr4 fr4Var, Resources resources, int i, String str, int i2, int i3, ar arVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 2;
        if (fr4Var instanceof ir4) {
            ir4 ir4Var = (ir4) fr4Var;
            String str2 = ir4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new si9(arVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = ir4Var.d == 0;
            int i4 = ir4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            cp8 cp8Var = new cp8((byte) 25);
            cp8Var.b = arVar;
            yq4 yq4Var = ir4Var.b;
            yq4 yq4Var2 = ir4Var.a;
            if (yq4Var != null) {
                Object[] objArr3 = {yq4Var2, yq4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {yq4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            dk0 dk0Var = new dk0(handler, (byte) 3);
            e27 e27Var = new e27(cp8Var, dk0Var, z, (byte) 11);
            if (objArr2 != true) {
                String a3 = er4.a(i3, unmodifiableList);
                typeface2 = (Typeface) er4.a.a(a3);
                if (typeface2 != null) {
                    dk0Var.execute(new xyd(cp8Var, typeface2, b4));
                } else {
                    cr4 cr4Var = new cr4((Object) e27Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (er4.c) {
                        kta ktaVar = er4.d;
                        ArrayList arrayList3 = (ArrayList) ktaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(cr4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(cr4Var);
                            ktaVar.put(a3, arrayList4);
                            br4 br4Var = new br4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = er4.b;
                            cr4 cr4Var2 = new cr4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            b02 b02Var = new b02();
                            b02Var.b = br4Var;
                            b02Var.c = cr4Var2;
                            b02Var.d = handler2;
                            threadPoolExecutor.execute(b02Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    eg6.i("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                yq4 yq4Var3 = (yq4) unmodifiableList.get(0);
                an6 an6Var = er4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{yq4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = er4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) er4.a.a(a4);
                if (typeface2 != null) {
                    dk0Var.execute(new xyd(cp8Var, typeface2, b4));
                } else if (i4 == -1) {
                    Object[] objArr5 = {yq4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr5[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    dr4 b5 = er4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    e27Var.M(b5);
                    a2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    dr4 dr4Var = (dr4) er4.b.submit(new br4(a4, context, yq4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    e27Var.M(dr4Var);
                                    a2 = dr4Var.a;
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
                        ((dk0) e27Var.c).execute(new kw((cp8) e27Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (gr4) fr4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new si9(arVar, a2, b2));
            } else {
                arVar.e();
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
