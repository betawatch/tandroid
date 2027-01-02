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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class pef {
    public static final rei a;
    public static final hk6 b;

    static {
        lei.a("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new uef();
        } else if (i >= 28) {
            a = new tef();
        } else if (i >= 26) {
            a = new sef();
        } else {
            if (i >= 24) {
                if (ref.c == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                } else {
                    a = new ref();
                }
            }
            a = new qef();
        }
        b = new hk6(16);
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1.equals(r5) == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, no4 no4Var, Resources resources, int i, String str, int i2, int i3, wr wrVar) {
        Typeface a2;
        Typeface typeface;
        List unmodifiableList;
        Typeface typeface2;
        byte b2 = 28;
        if (no4Var instanceof qo4) {
            qo4 qo4Var = (qo4) no4Var;
            String str2 = qo4Var.e;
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
                new Handler(Looper.getMainLooper()).post(new u09(wrVar, typeface, b2));
                return typeface;
            }
            byte b4 = 1;
            boolean z = qo4Var.d == 0;
            int i4 = qo4Var.c;
            Handler handler = new Handler(Looper.getMainLooper());
            abb abbVar = new abb((byte) 5);
            abbVar.b = wrVar;
            go4 go4Var = qo4Var.b;
            go4 go4Var2 = qo4Var.a;
            if (go4Var != null) {
                Object[] objArr = {go4Var2, go4Var};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
            } else {
                Object[] objArr2 = {go4Var2};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            byte b5 = 3;
            qk0 qk0Var = new qk0(handler, (byte) 3);
            xy6 xy6Var = new xy6(abbVar, qk0Var, (byte) 12);
            if (!z) {
                String a3 = mo4.a(i3, unmodifiableList);
                typeface2 = (Typeface) mo4.a.a(a3);
                if (typeface2 != null) {
                    qk0Var.execute(new azg(abbVar, typeface2, b5));
                } else {
                    ko4 ko4Var = new ko4(xy6Var, b3);
                    synchronized (mo4.c) {
                        cka ckaVar = mo4.d;
                        ArrayList arrayList3 = (ArrayList) ckaVar.get(a3);
                        if (arrayList3 != null) {
                            arrayList3.add(ko4Var);
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(ko4Var);
                            ckaVar.put(a3, arrayList4);
                            jo4 jo4Var = new jo4(a3, context, unmodifiableList, i3, (byte) 1);
                            ThreadPoolExecutor threadPoolExecutor = mo4.b;
                            ko4 ko4Var2 = new ko4(a3, b4);
                            Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                            gy1 gy1Var = new gy1();
                            gy1Var.b = jo4Var;
                            gy1Var.c = ko4Var2;
                            gy1Var.d = handler2;
                            threadPoolExecutor.execute(gy1Var);
                        }
                    }
                }
            } else {
                if (unmodifiableList.size() > 1) {
                    ld6.l("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                go4 go4Var3 = (go4) unmodifiableList.get(0);
                hk6 hk6Var = mo4.a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj3 = new Object[]{go4Var3}[0];
                Objects.requireNonNull(obj3);
                arrayList5.add(obj3);
                String a4 = mo4.a(i3, DesugarCollections.unmodifiableList(arrayList5));
                typeface2 = (Typeface) mo4.a.a(a4);
                if (typeface2 != null) {
                    qk0Var.execute(new azg(abbVar, typeface2, b5));
                } else if (i4 == -1) {
                    Object[] objArr3 = {go4Var3};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj4 = objArr3[0];
                    Objects.requireNonNull(obj4);
                    arrayList6.add(obj4);
                    lo4 b6 = mo4.b(a4, context, DesugarCollections.unmodifiableList(arrayList6), i3);
                    xy6Var.P(b6);
                    a2 = b6.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    lo4 lo4Var = (lo4) mo4.b.submit(new jo4(a4, context, go4Var3, i3, (byte) 0)).get(i4, TimeUnit.MILLISECONDS);
                                    xy6Var.P(lo4Var);
                                    a2 = lo4Var.a;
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
                        ((qk0) xy6Var.c).execute(new yw((abb) xy6Var.b, -3));
                    }
                }
            }
            a2 = typeface2;
        } else {
            a2 = a.a(context, (oo4) no4Var, resources, i3);
            if (a2 != null) {
                new Handler(Looper.getMainLooper()).post(new u09(wrVar, a2, b2));
            } else {
                wrVar.f();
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
