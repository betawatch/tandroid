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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class orc {
    public static final jpf a;
    public static final tv6 b;

    static {
        bpf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new trc();
        } else if (i >= 28) {
            a = new src();
        } else if (i >= 26) {
            a = new rrc();
        } else {
            if (i >= 24) {
                if (qrc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new qrc();
                }
            }
            a = new prc();
        }
        b = new tv6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, xw4 xw4Var, Resources resources, int i, String str, int i2, int i3, js jsVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 24;
        if (xw4Var instanceof ax4) {
            ax4 ax4Var = (ax4) xw4Var;
            String str2 = ax4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new jg9(jsVar, typeface, b2));
                return typeface;
            }
            byte b4 = 1;
            boolean z = ax4Var.d == 0;
            int i4 = ax4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            ap8 ap8Var = new ap8((byte) 28);
            ap8Var.b = jsVar;
            qw4 qw4Var = ax4Var.b;
            qw4 qw4Var2 = ax4Var.a;
            if (qw4Var != null) {
                Object[] objArr = {qw4Var2, qw4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr2 = {qw4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b5 = 3;
            ul0 ul0Var = new ul0(handler, (byte) 3);
            la7 la7Var = new la7((Object) ap8Var, (Object) ul0Var, (byte) 12);
            if (!z) {
                String a3 = ww4.a(i3, unmodifiableList);
                typeface2 = (Typeface) ww4.a.a(a3);
                if (typeface2 != null) {
                    ul0Var.execute(new dde(ap8Var, typeface2, b5));
                } else {
                    uw4 uw4Var = new uw4(la7Var, b3);
                    synchronized (ww4.c) {
                        f4b f4bVar = ww4.d;
                        ArrayList arrayList3 = (ArrayList) f4bVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(uw4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(uw4Var);
                            f4bVar.put(a3, arrayList4);
                            tw4 tw4Var = new tw4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = ww4.b;
                            uw4 uw4Var2 = new uw4(a3, b4);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            v12 v12Var = new v12();
                            v12Var.b = tw4Var;
                            v12Var.c = uw4Var2;
                            v12Var.d = handler2;
                            threadPoolExecutor.execute(v12Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    to6.k("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                qw4 qw4Var3 = (qw4) unmodifiableList.get(0);
                tv6 tv6Var = ww4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{qw4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = ww4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) ww4.a.a(a4);
                if (typeface2 != null) {
                    ul0Var.execute(new dde(ap8Var, typeface2, b5));
                } else if (i4 == -1) {
                    Object[] objArr3 = {qw4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr3[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    vw4 b6 = ww4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    la7Var.J(b6);
                    a2 = b6.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    vw4 vw4Var = (vw4) ww4.b.submit(new tw4(a4, context, qw4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    la7Var.J(vw4Var);
                                    a2 = vw4Var.a;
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
                        ((ul0) la7Var.c).execute(new rx((ap8) la7Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (yw4) xw4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new jg9(jsVar, a2, b2));
            } else {
                jsVar.f();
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
