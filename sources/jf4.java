// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.session.MediaController;
import android.net.Uri;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.text.Editable;
import android.util.Log;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jf4 implements d78, er4, p22, ec6, oya, f55, u65, mk0, d99 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public jf4(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                this.b = new v37((byte) 24);
                break;
            case 23:
                break;
            case 29:
                this.c = new HashMap();
                break;
            default:
                this.c = new HashMap();
                break;
        }
    }

    public final void A(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.A(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                wte.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void B(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.B(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                wte.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void C(zt4 zt4Var, Bundle bundle, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.C(zt4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                wte.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // oya
    public final StackTraceElement[] D(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        oya[] oyaVarArr = (oya[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            oya oyaVar = oyaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = oyaVar.D(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((k1i) this.c).D(stackTraceElementArr2) : stackTraceElementArr2;
    }

    public final void E(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.E(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                wte.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void F(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.F(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                wte.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void G(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.G(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                wte.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void H(String str, PrintWriter printWriter) {
        oh6 oh6Var = (oh6) this.c;
        if (oh6Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String concat = str.concat("    ");
        int i = 0;
        while (true) {
            mwa mwaVar = oh6Var.b;
            if (i >= mwaVar.c) {
                return;
            }
            nh6 nh6Var = (nh6) mwaVar.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(oh6Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(nh6Var.toString());
            printWriter.print(concat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(concat);
            printWriter.print("mLoader=");
            printWriter.println(nh6Var.l);
            h6g h6gVar = nh6Var.l;
            String concat2 = concat.concat("  ");
            h6gVar.getClass();
            printWriter.print(concat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(h6gVar.a);
            if (h6gVar.b || h6gVar.e) {
                printWriter.print(concat2);
                printWriter.print("mStarted=");
                printWriter.print(h6gVar.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(h6gVar.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (h6gVar.c || h6gVar.d) {
                printWriter.print(concat2);
                printWriter.print("mAbandoned=");
                printWriter.print(h6gVar.c);
                printWriter.print(" mReset=");
                printWriter.println(h6gVar.d);
            }
            if (h6gVar.g != null) {
                printWriter.print(concat2);
                printWriter.print("mTask=");
                printWriter.print(h6gVar.g);
                printWriter.print(" waiting=");
                h6gVar.g.getClass();
                printWriter.println(false);
            }
            if (h6gVar.h != null) {
                printWriter.print(concat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(h6gVar.h);
                printWriter.print(" waiting=");
                h6gVar.h.getClass();
                printWriter.println(false);
            }
            if (nh6Var.n != null) {
                printWriter.print(concat);
                printWriter.print("mCallbacks=");
                printWriter.println(nh6Var.n);
                e51 e51Var = nh6Var.n;
                String concat3 = concat.concat("  ");
                e51Var.getClass();
                printWriter.print(concat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(e51Var.b);
            }
            printWriter.print(concat);
            printWriter.print("mData=");
            h6g h6gVar2 = nh6Var.l;
            Object obj = nh6Var.e;
            Object obj2 = obj != hq7.k ? obj : null;
            h6gVar2.getClass();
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
            printWriter.println(nh6Var.c > 0);
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CctBackendFactory I(String str) {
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

    public final File J() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((dn4) this.c).d() + ".json";
                    dn4 dn4Var = (dn4) this.c;
                    dn4Var.a();
                    File file = new File(dn4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    dn4 dn4Var2 = (dn4) this.c;
                    dn4Var2.a();
                    File file2 = new File(dn4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final synchronized Map K() {
        Map map;
        map = (Map) this.b;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.c));
            this.b = map;
        }
        return map;
    }

    @Override // p22
    public final boolean K1() {
        System.currentTimeMillis();
        return true;
    }

    public final kv6 L() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        return i >= 29 ? new mv6(transportControls) : i >= 24 ? new lv6(transportControls) : new kv6(transportControls);
    }

    public final boolean M(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            wg9 wg9Var = (wg9) ((HashMap) this.c).get(l);
            z = (wg9Var == null || wg9Var.isEmpty()) ? false : true;
        }
        return z;
    }

    public final void N(kc0 kc0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", kc0Var.a);
            jSONObject.put("Status", vs8.F(kc0Var.b));
            jSONObject.put("AuthToken", kc0Var.c);
            jSONObject.put("RefreshToken", kc0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", kc0Var.f);
            jSONObject.put("ExpiresInSecs", kc0Var.e);
            jSONObject.put("FisError", kc0Var.g);
            dn4 dn4Var = (dn4) this.c;
            dn4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", dn4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (createTempFile.renameTo(J())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final void O(boolean z) {
        f87 f87Var = (f87) this.c;
        x77 x77Var = f87Var.f;
        if (f87Var.getNeededLayoutManager() != f87Var.getCurrentLayoutManager() && f87Var.a()) {
            if (x77Var.Q0 > 0) {
                f87Var.S = true;
                f87Var.o(false);
                return;
            }
            f87Var.b.setLayoutManager(f87Var.getNeededLayoutManager());
        }
        if (z && !f87Var.a()) {
            z = false;
        }
        f87Var.o((!z || x77Var.K() > 0) ? z : false);
    }

    public final void P(boolean z) {
        ((f87) this.c).l(z);
    }

    public final void Q(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        u98 u98Var = ((g98) this.c).a;
        if (equals) {
            u98Var.Z1(true, str2, (su7) this.b, this, u98Var.F1);
        } else {
            u98Var.Y1(true, false);
        }
    }

    public final void R() {
        f87 f87Var = (f87) this.c;
        av6 av6Var = f87Var.O;
        if (f87Var.b.getLayoutManager() == f87Var.d || !f87Var.N) {
            return;
        }
        nm.r(av6Var);
        nm.i3(av6Var, ((e) this.b).getFragmentBeginToShow() ? 0L : 100L);
    }

    public final kc0 S() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[TLObject.FLAG_14];
        try {
            FileInputStream fileInputStream = new FileInputStream(J());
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
        int i = kc0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = vs8.G(5)[optInt];
        if (i2 == 0) {
            i1g.h("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i2 != 0) {
            return new kc0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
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
        vce.b(du2.o("Missing required properties:", sb));
        return null;
    }

    public final void T(d17 d17Var) {
        if (d17Var == null) {
            ji6.l("callback must not be null");
            return;
        }
        if (!((Set) this.c).add(d17Var)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        Handler handler = new Handler();
        d17Var.f(handler);
        a aVar = (a) this.b;
        aVar.a.registerCallback(d17Var.a, handler);
        synchronized (aVar.b) {
            if (aVar.e.a() != null) {
                fv6 fv6Var = new fv6(d17Var);
                aVar.d.put(d17Var, fv6Var);
                d17Var.c = fv6Var;
                try {
                    aVar.e.a().F(fv6Var);
                    d17Var.e(13, null, null);
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            } else {
                d17Var.c = null;
                aVar.c.add(d17Var);
            }
        }
    }

    public final void U(int i) {
        try {
            e8h e8hVar = (e8h) this.b;
            Parcel R = e8hVar.R();
            R.writeInt(i);
            e8hVar.V(R, 16);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final void V(d17 d17Var) {
        if (d17Var == null) {
            ji6.l("callback must not be null");
        } else {
            if (!((Set) this.c).remove(d17Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(d17Var);
            } finally {
                d17Var.f(null);
            }
        }
    }

    @Override // mk0
    public final lk0 a(sd3 sd3Var, long j) {
        long j2 = sd3Var.d;
        int min = (int) Math.min(20000L, sd3Var.c - j2);
        z68 z68Var = (z68) this.c;
        z68Var.K(min);
        sd3Var.i(z68Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (z68Var.a() >= 4) {
            if (vo4.b(z68Var.b, z68Var.a) != 442) {
                z68Var.O(1);
            } else {
                z68Var.O(4);
                long c = e69.c(z68Var);
                if (c != -9223372036854775807L) {
                    long b = ((aoe) this.b).b(c);
                    if (b > j) {
                        return j3 == -9223372036854775807L ? new lk0(b, -1, j2) : new lk0(-9223372036854775807L, 0, j2 + i2);
                    }
                    long j4 = b + 100000;
                    int i3 = z68Var.b;
                    if (j4 > j) {
                        return new lk0(-9223372036854775807L, 0, j2 + i3);
                    }
                    i2 = i3;
                    j3 = b;
                }
                int i4 = z68Var.c;
                if (z68Var.a() >= 10) {
                    z68Var.O(9);
                    int A = z68Var.A() & 7;
                    if (z68Var.a() >= A) {
                        z68Var.O(A);
                        if (z68Var.a() >= 4) {
                            if (vo4.b(z68Var.b, z68Var.a) == 443) {
                                z68Var.O(4);
                                int H = z68Var.H();
                                if (z68Var.a() < H) {
                                    z68Var.N(i4);
                                } else {
                                    z68Var.O(H);
                                }
                            }
                            while (true) {
                                if (z68Var.a() < 4) {
                                    break;
                                }
                                int b2 = vo4.b(z68Var.b, z68Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                z68Var.O(4);
                                if (z68Var.a() < 2) {
                                    z68Var.N(i4);
                                    break;
                                }
                                z68Var.N(Math.min(z68Var.c, z68Var.b + z68Var.H()));
                            }
                        } else {
                            z68Var.N(i4);
                        }
                    } else {
                        z68Var.N(i4);
                    }
                } else {
                    z68Var.N(i4);
                }
                i = z68Var.b;
            }
        }
        return j3 != -9223372036854775807L ? new lk0(j3, -2, j2 + i) : lk0.d;
    }

    @Override // p22
    public final boolean a0() {
        return false;
    }

    @Override // d99
    public final void b(c99 c99Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            c99Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            c99Var.close();
        }
    }

    @Override // f55
    public final EGLContext d(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            return eGLContext;
        }
        EGLContext d = ((v37) this.b).d(eGLDisplay, i, iArr);
        this.c = d;
        return d;
    }

    @Override // ec6
    public final void e() {
        ((xq6) ((m82) this.c).e).s0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a1, code lost:
    
        if (r11 != r3) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0090  */
    @Override // er4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fr4 fr4Var, uy2 uy2Var) {
        lr4 lr4Var;
        int i;
        Throwable th;
        rr4 rr4Var;
        int i2;
        or4 or4Var;
        byte b = this.a;
        j4f j4fVar = j4f.a;
        Object obj = qz2.a;
        switch (b) {
            case 3:
                if (uy2Var instanceof lr4) {
                    lr4Var = (lr4) uy2Var;
                    int i3 = lr4Var.b;
                    if ((i3 & TLObject.FLAG_31) != 0) {
                        lr4Var.b = i3 - TLObject.FLAG_31;
                        Object obj2 = lr4Var.a;
                        i = lr4Var.b;
                        if (i != 0) {
                            gwh.b(obj2);
                            er4 er4Var = (er4) this.b;
                            lr4Var.d = this;
                            lr4Var.e = fr4Var;
                            lr4Var.b = 1;
                            obj2 = rlh.a(er4Var, fr4Var, lr4Var);
                            break;
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    gwh.b(obj2);
                                    return j4fVar;
                                }
                                vce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            fr4Var = lr4Var.e;
                            this = lr4Var.d;
                            gwh.b(obj2);
                        }
                        th = (Throwable) obj2;
                        if (th != null) {
                            return j4fVar;
                        }
                        hra hraVar = (hra) this.c;
                        lr4Var.d = null;
                        lr4Var.e = null;
                        lr4Var.b = 2;
                        if (hraVar.a(fr4Var, th, lr4Var) != obj) {
                            return j4fVar;
                        }
                        return obj;
                    }
                }
                lr4Var = new lr4(this, uy2Var);
                Object obj22 = lr4Var.a;
                i = lr4Var.b;
                if (i != 0) {
                }
                th = (Throwable) obj22;
                if (th != null) {
                }
            default:
                if (uy2Var instanceof rr4) {
                    rr4Var = (rr4) uy2Var;
                    int i4 = rr4Var.b;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        rr4Var.b = i4 - TLObject.FLAG_31;
                        Object obj3 = rr4Var.a;
                        i2 = rr4Var.b;
                        if (i2 != 0) {
                            gwh.b(obj3);
                            dy3 dy3Var = (dy3) this.b;
                            or4 or4Var2 = new or4((v93) this.c, fr4Var);
                            try {
                                rr4Var.d = or4Var2;
                                rr4Var.b = 1;
                                return dy3Var.f(or4Var2, rr4Var) == obj ? obj : j4fVar;
                            } catch (i1 e) {
                                e = e;
                                or4Var = or4Var2;
                            }
                        } else {
                            if (i2 != 1) {
                                vce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            or4Var = rr4Var.d;
                            try {
                                gwh.b(obj3);
                                return j4fVar;
                            } catch (i1 e2) {
                                e = e2;
                            }
                        }
                        if (e.a != or4Var) {
                            return j4fVar;
                        }
                        throw e;
                    }
                }
                rr4Var = new rr4(this, uy2Var);
                Object obj32 = rr4Var.a;
                i2 = rr4Var.b;
                if (i2 != 0) {
                }
                if (e.a != or4Var) {
                }
        }
    }

    @Override // f55
    public final EGLSurface h(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((v37) this.b).h(eGLDisplay, obj, i, z);
    }

    @Override // ec6
    public final void i() {
        xq6 xq6Var = (xq6) ((m82) this.c).e;
        xq6Var.p0 = new b06(((fc6) this.b).getContext(), xq6Var.e, xq6Var.d, xq6Var.o0, xq6Var, xq6Var.n, true, xq6Var.h);
        xq6Var.p0.show();
    }

    @Override // f55
    public final m55 j(int i, int i2, int i3) {
        return ((v37) this.b).j(i, i2, i3);
    }

    @Override // p22
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override // u65
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        ot8 ot8Var = premiumPreviewFragment.q0;
        if (premiumPreviewFragment.l0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(aje.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
        } else {
            ot8Var.d(0, (-premiumPreviewFragment.h0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.f0, 0, premiumPreviewFragment.h0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.h0.getMeasuredHeight());
            canvas.drawRect(f, f2, f3, f4, ot8Var.f);
        }
    }

    @Override // f55
    public final EGLSurface o(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return ncg.i(eGLContext, eGLDisplay);
    }

    @Override // mk0
    public final void p() {
        z68 z68Var = (z68) this.c;
        byte[] bArr = t7f.b;
        z68Var.L(bArr.length, bArr);
    }

    @Override // d78
    public final Object q(Uri uri, l93 l93Var) {
        cl4 cl4Var = (cl4) ((d78) this.b).q(uri, l93Var);
        List list = (List) this.c;
        return (list == null || list.isEmpty()) ? cl4Var : (cl4) cl4Var.a(list);
    }

    public final void r(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(ss6.q(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    @Override // p22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        v22 v22Var = (v22) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = v22Var.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            uu6 uu6Var = (uu6) selectedPhotos.values().iterator().next();
            String str = uu6Var.h;
            if (str == null) {
                str = uu6Var.I;
            }
            t56 t56Var = (t56) this.c;
            t56Var.U(t56Var.X(str, true));
            v22Var.dismiss();
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override // f55
    public final void s(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            ncg.k(eGLContext, eGLDisplay);
        }
    }

    public final void t(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.t(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                wte.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 11:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((da6) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            case 20:
                StringBuilder sb2 = new StringBuilder(100);
                sb2.append(this.c.getClass().getSimpleName());
                sb2.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb2.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb2.append(", ");
                    }
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public final void u(zt4 zt4Var, boolean z) {
        bv4 bv4Var = (bv4) this.b;
        Context context = bv4Var.w.b;
        zt4 zt4Var2 = bv4Var.y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.u(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                wte.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void v(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.v(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                wte.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void w(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.w(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                wte.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void x(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.x(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                wte.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void y(zt4 zt4Var, boolean z) {
        zt4 zt4Var2 = ((bv4) this.b).y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.y(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                wte.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void z(zt4 zt4Var, boolean z) {
        bv4 bv4Var = (bv4) this.b;
        Context context = bv4Var.w.b;
        zt4 zt4Var2 = bv4Var.y;
        if (zt4Var2 != null) {
            zt4Var2.p().o.z(zt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                wte.g();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // p22
    public final void B0() {
    }

    @Override // ec6
    public final void c() {
    }

    @Override // ec6
    public final void m() {
    }

    @Override // p22
    public final void p0() {
    }

    @Override // p22
    public final void K0(Object obj) {
    }

    @Override // p22
    public final void W(qzc qzcVar) {
    }

    public /* synthetic */ jf4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ jf4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ jf4(Object obj) {
        this.a = (byte) 20;
        this.c = obj;
        this.b = new ArrayList();
    }

    public jf4(e8h e8hVar) {
        this.a = (byte) 6;
        dvh.h(e8hVar);
        this.b = e8hVar;
    }

    public jf4(bv4 bv4Var) {
        this.a = (byte) 5;
        this.b = bv4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public jf4(oya[] oyaVarArr) {
        this.a = (byte) 17;
        this.b = oyaVarArr;
        this.c = new k1i((byte) 23);
    }

    public jf4(da6 da6Var, qef qefVar) {
        this.a = (byte) 11;
        this.b = da6Var;
        this.c = (oh6) new ph8(qefVar, oh6.d).K1(oh6.class);
    }

    public jf4(aoe aoeVar) {
        this.a = (byte) 26;
        this.b = aoeVar;
        this.c = new z68();
    }

    public jf4(n48 n48Var) {
        this.a = (byte) 21;
        this.b = n48Var;
    }

    public /* synthetic */ jf4(Object obj, byte b) {
        this.a = b;
        this.c = null;
        this.b = obj;
    }

    public jf4(dn4 dn4Var) {
        this.a = (byte) 24;
        this.c = dn4Var;
    }

    public jf4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 7;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public jf4(int i, int i2) {
        this.a = (byte) 7;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public jf4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 13;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new iv6(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        ji6.l("sessionToken must not be null");
        throw null;
    }

    public jf4(int i, int i2, int i3) {
        this.a = (byte) 7;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public jf4(oh9 oh9Var, int[] iArr) {
        this.a = (byte) 19;
        this.b = dv5.q(oh9Var);
        this.c = iArr;
    }

    public jf4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 25;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    @Override // p22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
