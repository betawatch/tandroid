// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.media.MediaExtractor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pk4 implements iz8, pn4, m22, pr5, hta, f15, oj0, d39, jz8, xk0, mab {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public pk4(long[] jArr) {
        this.a = (byte) 24;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new r01[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            d(1, 0, jArr.length);
        }
    }

    public final void A(double d) {
        ej2 ej2Var = (ej2) this.b;
        ej2Var.getClass();
        try {
            oue oueVar = (oue) ej2Var.a;
            Parcel R = oueVar.R();
            R.writeDouble(d);
            oueVar.V(R, 5);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void B(int i) {
        ej2 ej2Var = (ej2) this.b;
        ej2Var.getClass();
        try {
            oue oueVar = (oue) ej2Var.a;
            Parcel R = oueVar.R();
            R.writeInt(i);
            oueVar.V(R, 9);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    @Override // xk0
    public final v96 G(lv6 lv6Var) {
        v96 G = ((ee) this.b).G(lv6Var);
        if (G == null) {
            return null;
        }
        return e4.o(G, new fs4(this, (byte) 2));
    }

    @Override // m22
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o22 o22Var = (o22) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = o22Var.d2.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            lq6 lq6Var = (lq6) selectedPhotos.values().iterator().next();
            String str = lq6Var.h;
            if (str == null) {
                str = lq6Var.I;
            }
            t06 t06Var = (t06) this.c;
            t06Var.a0(t06Var.d0(str, true));
            o22Var.dismiss();
        } catch (Throwable th) {
            fd4.g(th, true);
        }
    }

    @Override // m22
    public final boolean J() {
        return false;
    }

    @Override // xk0
    public final v96 O(byte[] bArr) {
        return e4.o(((ee) this.b).O(bArr), new fs4(this, (byte) 2));
    }

    @Override // m22
    public final boolean O0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // d39
    public final void a(c39 c39Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            c39Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            c39Var.close();
        }
    }

    @Override // oj0
    public final nj0 b(kc3 kc3Var, long j) {
        long j2 = kc3Var.d;
        int min = (int) Math.min(20000L, kc3Var.c - j2);
        n08 n08Var = (n08) this.c;
        n08Var.K(min);
        kc3Var.d(n08Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (n08Var.a() >= 4) {
            if (hl4.b(n08Var.b, n08Var.a) != 442) {
                n08Var.O(1);
            } else {
                n08Var.O(4);
                long c = e09.c(n08Var);
                if (c != -9223372036854775807L) {
                    long b = ((wvb) this.b).b(c);
                    if (b > j) {
                        return j3 == -9223372036854775807L ? new nj0(b, -1, j2) : new nj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    long j4 = b + 100000;
                    int i3 = n08Var.b;
                    if (j4 > j) {
                        return new nj0(-9223372036854775807L, 0, j2 + i3);
                    }
                    i2 = i3;
                    j3 = b;
                }
                int i4 = n08Var.c;
                if (n08Var.a() >= 10) {
                    n08Var.O(9);
                    int A = n08Var.A() & 7;
                    if (n08Var.a() >= A) {
                        n08Var.O(A);
                        if (n08Var.a() >= 4) {
                            if (hl4.b(n08Var.b, n08Var.a) == 443) {
                                n08Var.O(4);
                                int H = n08Var.H();
                                if (n08Var.a() < H) {
                                    n08Var.N(i4);
                                } else {
                                    n08Var.O(H);
                                }
                            }
                            while (true) {
                                if (n08Var.a() < 4) {
                                    break;
                                }
                                int b2 = hl4.b(n08Var.b, n08Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                n08Var.O(4);
                                if (n08Var.a() < 2) {
                                    n08Var.N(i4);
                                    break;
                                }
                                n08Var.N(Math.min(n08Var.c, n08Var.b + n08Var.H()));
                            }
                        } else {
                            n08Var.N(i4);
                        }
                    } else {
                        n08Var.N(i4);
                    }
                } else {
                    n08Var.N(i4);
                }
                i = n08Var.b;
            }
        }
        return j3 != -9223372036854775807L ? new nj0(j3, -2, j2 + i) : nj0.d;
    }

    @Override // oj0
    public final void c() {
        n08 n08Var = (n08) this.c;
        byte[] bArr = ifc.b;
        n08Var.L(bArr.length, bArr);
    }

    @Override // m22
    public final void c1(vr0 vr0Var) {
        vr0Var.run();
    }

    public final void d(int i, int i2, int i3) {
        r01[] r01VarArr = (r01[]) this.b;
        r01 r01Var = new r01();
        r01Var.e = null;
        r01VarArr[i] = r01Var;
        r01Var.c = i2;
        r01Var.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            r01Var.a = j;
            r01Var.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        d(i4, i2, i5);
        int i6 = i4 + 1;
        d(i6, i2 + i5, i3 - i5);
        r01 r01Var2 = r01VarArr[i];
        r01 r01Var3 = r01VarArr[i4];
        r01Var3.getClass();
        r01 r01Var4 = r01VarArr[i6];
        r01Var4.getClass();
        r01Var2.getClass();
        r01Var2.a = Math.max(r01Var3.a, r01Var4.a);
        r01VarArr[i].b = Math.min(r01VarArr[i4].b, r01VarArr[i6].b);
    }

    @Override // f15
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        mn8 mn8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(brb.a7));
            canvas.drawRect(f, f2, f3, f4, paint);
        } else {
            mn8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
            canvas.drawRect(f, f2, f3, f4, mn8Var.f);
        }
    }

    public final void f(r01 r01Var, int i) {
        r01Var.e = Integer.valueOf(i);
        int i2 = r01Var.c;
        long j = i;
        r01Var.a = j;
        r01Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    @Override // mab
    public final String g() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override // pr5
    public final or5 g1(do4 do4Var) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) do4Var.b;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + size);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new fn6(do4Var, (ArrayList) this.b, arrayList);
    }

    @Override // jz8
    public final Object get() {
        switch (this.a) {
            case 0:
                Context context = (Context) ((a54) this.b).b;
                sy2 sy2Var = (sy2) ((a54) this.c).b;
                context.getClass();
                sy2Var.getClass();
                byte b = 1;
                return nk4.a(bnf.d, new ha9(new ty2(b), b), nhe.a(sy2Var), new mk4(context, (byte) 0));
            case 23:
                dee deeVar = new dee();
                iaf iafVar = new iaf((byte) 28);
                Object obj = ((et8) this.b).get();
                jz8 jz8Var = (jz8) this.c;
                return new wu9(deeVar, iafVar, sa0.f, (ax9) obj, jz8Var);
            default:
                return new uda((tea) ((iz8) this.b).get(), (tea) ((iz8) this.c).get());
        }
    }

    public final void h() {
        this.b = null;
        this.c = null;
    }

    @Override // mab
    public final Closeable i(MediaExtractor mediaExtractor) {
        nab nabVar = new nab(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(nabVar);
        return nabVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    @Override // pn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(qn4 qn4Var, fy2 fy2Var) {
        vn4 vn4Var;
        int i;
        Throwable th;
        zu9 zu9Var;
        pk4 pk4Var;
        pn4 pn4Var;
        byte b = this.a;
        icc iccVar = icc.a;
        bz2 bz2Var = bz2.a;
        switch (b) {
            case 1:
                if (fy2Var instanceof vn4) {
                    vn4Var = (vn4) fy2Var;
                    int i2 = vn4Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        vn4Var.b = i2 - TLObject.FLAG_31;
                        Object obj = vn4Var.a;
                        i = vn4Var.b;
                        if (i != 0) {
                            w0f.b(obj);
                            zu9 zu9Var2 = new zu9(qn4Var, vn4Var.getContext());
                            try {
                                c93 c93Var = (c93) this.b;
                                try {
                                    vn4Var.d = this;
                                    vn4Var.e = qn4Var;
                                    vn4Var.f = zu9Var2;
                                    vn4Var.b = 1;
                                    if (c93Var.invoke(zu9Var2, vn4Var) != bz2Var) {
                                        pk4Var = this;
                                        zu9Var = zu9Var2;
                                    }
                                    return bz2Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    zu9Var = zu9Var2;
                                    zu9Var.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    w0f.b(obj);
                                    return iccVar;
                                }
                                okb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            zu9Var = vn4Var.f;
                            qn4Var = vn4Var.e;
                            pk4Var = vn4Var.d;
                            try {
                                w0f.b(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                zu9Var.releaseIntercepted();
                                throw th;
                            }
                        }
                        zu9Var.releaseIntercepted();
                        pn4Var = (pn4) pk4Var.c;
                        vn4Var.d = null;
                        vn4Var.e = null;
                        vn4Var.f = null;
                        vn4Var.b = 2;
                        if (pn4Var.j(qn4Var, vn4Var) != bz2Var) {
                            return iccVar;
                        }
                        return bz2Var;
                    }
                }
                vn4Var = new vn4(this, fy2Var);
                Object obj2 = vn4Var.a;
                i = vn4Var.b;
                if (i != 0) {
                }
                zu9Var.releaseIntercepted();
                pn4Var = (pn4) pk4Var.c;
                vn4Var.d = null;
                vn4Var.e = null;
                vn4Var.f = null;
                vn4Var.b = 2;
                if (pn4Var.j(qn4Var, vn4Var) != bz2Var) {
                }
                return bz2Var;
            default:
                Object j = ((do4) this.b).j(new bo4(new eb9(), qn4Var, (e93) this.c), fy2Var);
                return j == bz2Var ? j : iccVar;
        }
    }

    public final void k(String str, PrintWriter printWriter) {
        sc6 sc6Var = (sc6) this.c;
        if (sc6Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String concat = str.concat("    ");
        int i = 0;
        while (true) {
            gra graVar = sc6Var.b;
            if (i >= graVar.c) {
                return;
            }
            rc6 rc6Var = (rc6) graVar.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(sc6Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(rc6Var.toString());
            printWriter.print(concat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(concat);
            printWriter.print("mLoader=");
            printWriter.println(rc6Var.l);
            wbd wbdVar = rc6Var.l;
            String concat2 = concat.concat("  ");
            wbdVar.getClass();
            printWriter.print(concat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(wbdVar.a);
            if (wbdVar.b || wbdVar.e) {
                printWriter.print(concat2);
                printWriter.print("mStarted=");
                printWriter.print(wbdVar.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(wbdVar.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (wbdVar.c || wbdVar.d) {
                printWriter.print(concat2);
                printWriter.print("mAbandoned=");
                printWriter.print(wbdVar.c);
                printWriter.print(" mReset=");
                printWriter.println(wbdVar.d);
            }
            if (wbdVar.g != null) {
                printWriter.print(concat2);
                printWriter.print("mTask=");
                printWriter.print(wbdVar.g);
                printWriter.print(" waiting=");
                wbdVar.g.getClass();
                printWriter.println(false);
            }
            if (wbdVar.h != null) {
                printWriter.print(concat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(wbdVar.h);
                printWriter.print(" waiting=");
                wbdVar.h.getClass();
                printWriter.println(false);
            }
            if (rc6Var.n != null) {
                printWriter.print(concat);
                printWriter.print("mCallbacks=");
                printWriter.println(rc6Var.n);
                n41 n41Var = rc6Var.n;
                String concat3 = concat.concat("  ");
                n41Var.getClass();
                printWriter.print(concat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(n41Var.b);
            }
            printWriter.print(concat);
            printWriter.print("mData=");
            wbd wbdVar2 = rc6Var.l;
            Object obj = rc6Var.e;
            Object obj2 = obj != vl7.k ? obj : null;
            wbdVar2.getClass();
            StringBuilder sb = new StringBuilder(64);
            if (obj2 == null) {
                sb.append("null");
            } else {
                Class<?> cls = obj2.getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}");
            }
            printWriter.println(sb.toString());
            printWriter.print(concat);
            printWriter.print("mStarted=");
            printWriter.println(rc6Var.c > 0);
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CctBackendFactory l(String str) {
        Bundle bundle;
        PackageManager packageManager;
        Map map = (Map) this.c;
        if (map == null) {
            Context context = (Context) this.b;
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            if (packageManager == null) {
                Log.w("BackendRegistry", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo == null) {
                    Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                    if (bundle != null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap hashMap = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            Object obj = bundle.get(str2);
                            if ((obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String trim = str3.trim();
                                    if (!trim.isEmpty()) {
                                        hashMap.put(trim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = hashMap;
                    }
                    this.c = map;
                }
            }
            bundle = null;
            if (bundle != null) {
            }
            this.c = map;
        }
        String str4 = (String) map.get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    public final File m() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((oj4) this.c).d() + ".json";
                    oj4 oj4Var = (oj4) this.c;
                    oj4Var.a();
                    File file = new File(oj4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    oj4 oj4Var2 = (oj4) this.c;
                    oj4Var2.a();
                    File file2 = new File(oj4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final String n(String str) {
        String str2 = (String) this.c;
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override // hta
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        hta[] htaVarArr = (hta[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            hta htaVar = htaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = htaVar.o(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((vi7) this.c).o(stackTraceElementArr2) : stackTraceElementArr2;
    }

    public final boolean p(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            jb9 jb9Var = (jb9) ((HashMap) this.c).get(l);
            z = (jb9Var == null || jb9Var.isEmpty()) ? false : true;
        }
        return z;
    }

    public final void q(ib0 ib0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", ib0Var.a);
            jSONObject.put("Status", um8.F(ib0Var.b));
            jSONObject.put("AuthToken", ib0Var.c);
            jSONObject.put("RefreshToken", ib0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", ib0Var.f);
            jSONObject.put("ExpiresInSecs", ib0Var.e);
            jSONObject.put("FisError", ib0Var.g);
            oj4 oj4Var = (oj4) this.c;
            oj4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", oj4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (createTempFile.renameTo(m())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final boolean r(r07 r07Var, String str) {
        int i = r07Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, r07Var.a) == 0 : context.checkPermission(str, i, r07Var.c) == 0;
    }

    public final void s(int i) {
        r01[] r01VarArr = (r01[]) this.b;
        r01 r01Var = r01VarArr[i];
        Integer num = (Integer) r01Var.e;
        if (num != null) {
            int i2 = i << 1;
            f(r01VarArr[i2], num.intValue());
            f(r01VarArr[i2 + 1], ((Integer) r01Var.e).intValue());
            r01Var.e = null;
        }
    }

    public final long t(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return u(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MIN_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 > j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((f56) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final long u(int i, int i2, int i3) {
        r01 r01Var = ((r01[]) this.b)[i];
        if (((Integer) r01Var.e) != null) {
            int i4 = r01Var.c;
            int i5 = r01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = r01Var.c;
        int i7 = r01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return r01Var.a;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 0L;
        }
        s(i);
        int i8 = i << 1;
        return Math.max(u(i8, i2, i3), u(i8 + 1, i2, i3));
    }

    public final long v(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return w(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MAX_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 < j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    public final long w(int i, int i2, int i3) {
        r01 r01Var = ((r01[]) this.b)[i];
        if (((Integer) r01Var.e) != null) {
            int i4 = r01Var.c;
            int i5 = r01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = r01Var.c;
        int i7 = r01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return r01Var.b;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 2147483647L;
        }
        s(i);
        int i8 = i << 1;
        return Math.min(w(i8, i2, i3), w(i8 + 1, i2, i3));
    }

    public final ib0 x() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[TLObject.FLAG_14];
        try {
            FileInputStream fileInputStream = new FileInputStream(m());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, TLObject.FLAG_14);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } finally {
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = ib0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = um8.G(5)[optInt];
        if (i2 == 0) {
            w3d.j("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i2 != 0) {
            return new ib0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i2 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        okb.g(ht2.o("Missing required properties:", sb));
        return null;
    }

    public final void y() {
        ej2 ej2Var = (ej2) this.b;
        ej2Var.getClass();
        try {
            oue oueVar = (oue) ej2Var.a;
            oueVar.V(oueVar.R(), 1);
            ((p25) this.c).c.remove(ej2Var);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void z(int i) {
        ej2 ej2Var = (ej2) this.b;
        ej2Var.getClass();
        try {
            oue oueVar = (oue) ej2Var.a;
            Parcel R = oueVar.R();
            R.writeInt(i);
            oueVar.V(R, 11);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    @Override // m22
    public final void f0() {
    }

    @Override // m22
    public final void m0() {
    }

    @Override // m22
    public final void E0(TLRPC.User user) {
    }

    @Override // m22
    public final void v0(Object obj) {
    }

    public /* synthetic */ pk4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ pk4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ pk4(byte b, boolean z) {
        this.a = b;
    }

    public pk4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.c = new HashMap();
                break;
            default:
                this.b = new AtomicInteger();
                this.c = new AtomicInteger();
                break;
        }
    }

    public pk4(hta[] htaVarArr) {
        this.a = (byte) 12;
        this.b = htaVarArr;
        this.c = new vi7((byte) 22);
    }

    public pk4(ExecutorService executorService) {
        this.a = (byte) 22;
        this.c = new qt(0);
        this.b = executorService;
    }

    public pk4(f56 f56Var, ukc ukcVar) {
        this.a = (byte) 7;
        this.b = f56Var;
        this.c = (sc6) new et8(ukcVar, sc6.d).j(sc6.class);
    }

    public pk4(byte[] bArr) {
        this.a = (byte) 9;
        this.b = bArr;
    }

    public pk4(wvb wvbVar) {
        this.a = (byte) 18;
        this.b = wvbVar;
        this.c = new n08();
    }

    public pk4(oj4 oj4Var) {
        this.a = (byte) 16;
        this.c = oj4Var;
    }

    public pk4(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                hze.h(context);
                Resources resources = context.getResources();
                this.b = resources;
                this.c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
                break;
            default:
                this.c = null;
                this.b = context;
                break;
        }
    }

    public pk4(int i) {
        this.a = (byte) 27;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public pk4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 17;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    @Override // m22
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
