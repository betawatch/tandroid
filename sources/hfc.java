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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class hfc {
    public static final jaf a;
    public static final vm6 b;

    static {
        x9f.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new mfc();
        } else if (i >= 28) {
            a = new lfc();
        } else if (i >= 26) {
            a = new kfc();
        } else {
            if (i >= 24) {
                if (jfc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new jfc();
                }
            }
            a = new ifc();
        }
        b = new vm6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, dr4 dr4Var, Resources resources, int i, String str, int i2, int i3, vq vqVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 2;
        if (dr4Var instanceof gr4) {
            gr4 gr4Var = (gr4) dr4Var;
            String str2 = gr4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new hi9(vqVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = gr4Var.d == 0;
            int i4 = gr4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            vp8 vp8Var = new vp8((byte) 26);
            vp8Var.b = vqVar;
            wq4 wq4Var = gr4Var.b;
            wq4 wq4Var2 = gr4Var.a;
            if (wq4Var != null) {
                Object[] objArr3 = {wq4Var2, wq4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {wq4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            yj0 yj0Var = new yj0(handler, (byte) 3);
            y17 y17Var = new y17(vp8Var, yj0Var, z, (byte) 12);
            if (objArr2 != true) {
                String a3 = cr4.a(i3, unmodifiableList);
                typeface2 = (Typeface) cr4.a.a(a3);
                if (typeface2 != null) {
                    yj0Var.execute(new syd(vp8Var, typeface2, b4));
                } else {
                    ar4 ar4Var = new ar4((Object) y17Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (cr4.c) {
                        xsa xsaVar = cr4.d;
                        ArrayList arrayList3 = (ArrayList) xsaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(ar4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(ar4Var);
                            xsaVar.put(a3, arrayList4);
                            zq4 zq4Var = new zq4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = cr4.b;
                            ar4 ar4Var2 = new ar4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            wz1 wz1Var = new wz1();
                            wz1Var.b = zq4Var;
                            wz1Var.c = ar4Var2;
                            wz1Var.d = handler2;
                            threadPoolExecutor.execute(wz1Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    zf6.i("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                wq4 wq4Var3 = (wq4) unmodifiableList.get(0);
                vm6 vm6Var = cr4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{wq4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = cr4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) cr4.a.a(a4);
                if (typeface2 != null) {
                    yj0Var.execute(new syd(vp8Var, typeface2, b4));
                } else if (i4 == -1) {
                    Object[] objArr5 = {wq4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr5[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    br4 b5 = cr4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    y17Var.O(b5);
                    a2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    br4 br4Var = (br4) cr4.b.submit(new zq4(a4, context, wq4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    y17Var.O(br4Var);
                                    a2 = br4Var.a;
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
                        ((yj0) y17Var.c).execute(new fw((vp8) y17Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (er4) dr4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new hi9(vqVar, a2, b2));
            } else {
                vqVar.e();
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
