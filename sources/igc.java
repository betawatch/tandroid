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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class igc {
    public static final jbf a;
    public static final go6 b;

    static {
        zaf.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new ngc();
        } else if (i >= 28) {
            a = new mgc();
        } else if (i >= 26) {
            a = new lgc();
        } else {
            if (i >= 24) {
                if (kgc.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new kgc();
                }
            }
            a = new jgc();
        }
        b = new go6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, lr4 lr4Var, Resources resources, int i, String str, int i2, int i3, hr hrVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 10;
        if (lr4Var instanceof or4) {
            or4 or4Var = (or4) lr4Var;
            String str2 = or4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new hj9(hrVar, typeface, b2));
                return typeface;
            }
            byte b3 = 1;
            Object[] objArr2 = or4Var.d == 0;
            int i4 = or4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            sm9 sm9Var = new sm9((byte) 18);
            sm9Var.b = hrVar;
            er4 er4Var = or4Var.b;
            er4 er4Var2 = or4Var.a;
            if (er4Var != null) {
                Object[] objArr3 = {er4Var2, er4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr3[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr4 = {er4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr4[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b4 = 3;
            ik0 ik0Var = new ik0(handler, (byte) 3);
            i37 i37Var = new i37(sm9Var, ik0Var, z, (byte) 11);
            if (objArr2 != true) {
                String a3 = kr4.a(i3, unmodifiableList);
                typeface2 = (Typeface) kr4.a.a(a3);
                if (typeface2 != null) {
                    ik0Var.execute(new qzd(sm9Var, typeface2, b4));
                } else {
                    ir4 ir4Var = new ir4((Object) i37Var, (byte) (objArr == true ? 1 : 0));
                    synchronized (kr4.c) {
                        hua huaVar = kr4.d;
                        ArrayList arrayList3 = (ArrayList) huaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(ir4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(ir4Var);
                            huaVar.put(a3, arrayList4);
                            hr4 hr4Var = new hr4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = kr4.b;
                            ir4 ir4Var2 = new ir4(a3, b3);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            f02 f02Var = new f02();
                            f02Var.b = hr4Var;
                            f02Var.c = ir4Var2;
                            f02Var.d = handler2;
                            threadPoolExecutor.execute(f02Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    jh6.j("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                er4 er4Var3 = (er4) unmodifiableList.get(0);
                go6 go6Var = kr4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{er4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = kr4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) kr4.a.a(a4);
                if (typeface2 != null) {
                    ik0Var.execute(new qzd(sm9Var, typeface2, b4));
                } else if (i4 == -1) {
                    Object[] objArr5 = {er4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr5[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    jr4 b5 = kr4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    i37Var.M(b5);
                    a2 = b5.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    jr4 jr4Var = (jr4) kr4.b.submit(new hr4(a4, context, er4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    i37Var.M(jr4Var);
                                    a2 = jr4Var.a;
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
                        ((ik0) i37Var.c).execute(new pw((sm9) i37Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (mr4) lr4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new hj9(hrVar, a2, b2));
            } else {
                hrVar.e();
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
