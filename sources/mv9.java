// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import android.view.Display;
import android.view.Surface;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class mv9 {
    public CameraCaptureSession A;
    public long A0;
    public CaptureRequest.Builder B;
    public long B0;
    public CaptureRequest.Builder C;
    public long C0;
    public zv9 D;
    public int D0;
    public volatile yw9 E;
    public long E0;
    public yw9 F;
    public long F0;
    public yw9 G;
    public long G0;
    public zw9 H;
    public long H0;
    public ax9 I;
    public long I0;
    public Range J;
    public long J0;
    public jq K;
    public long K0;
    public long L;
    public long L0;
    public volatile float M;
    public long M0;
    public long N0;
    public boolean O;
    public double O0;
    public boolean P;
    public long P0;
    public int Q;
    public long Q0;
    public int R;
    public long R0;
    public int S;
    public long S0;
    public int T;
    public long T0;
    public volatile boolean U;
    public long U0;
    public boolean V;
    public long V0;
    public boolean W;
    public long W0;
    public volatile boolean X;
    public long X0;
    public volatile boolean Y;
    public long Y0;
    public volatile boolean Z;
    public long Z0;
    public final Context a;
    public boolean a0;
    public long a1;
    public final CameraManager b;
    public boolean b0;
    public long b1;
    public final hw5 c;
    public boolean c0;
    public long c1;
    public final dx9 d;
    public volatile boolean d0;
    public double d1;
    public final short e;
    public boolean e0;
    public long e1;
    public final int f;
    public boolean f0;
    public long f1;
    public final zw9 g;
    public boolean g0;
    public long g1;
    public final ax9 h;
    public byte h0;
    public long h1;
    public final boolean i;
    public jv9 i0;
    public long i1;
    public final qv9 j;
    public jv9 j0;
    public long j1;
    public final dk9 k;
    public boolean k0;
    public long k1;
    public boolean l0;
    public final bm1 l1;
    public HandlerThread m;
    public boolean m0;
    public final bv9 m1;
    public Handler n;
    public boolean n0;
    public final bv9 n1;
    public String o;
    public boolean o0;
    public final bv9 o1;
    public CameraCharacteristics p;
    public boolean p0;
    public final kx5 p1;
    public volatile Size q;
    public CameraDevice q0;
    public final fv9 q1;
    public volatile int r;
    public jv9 r0;
    public final fv9 r1;
    public Surface s;
    public yw9 s0;
    public final gv9 s1;
    public Surface t;
    public final gv9 t1;
    public Surface u;
    public final hv9 u1;
    public vv9 v;
    public volatile boolean v0;
    public pv9 w;
    public lv9 w0;
    public pv9 x;
    public lv9 x0;
    public CameraDevice y;
    public int y0;
    public CameraCaptureSession z;
    public HandlerThread z0;
    public final Rect l = new Rect();
    public float N = 1.0f;
    public final ArrayList t0 = new ArrayList();
    public final ArrayList u0 = new ArrayList();
    public int v1 = 1;

    public mv9(Context context, hw5 hw5Var, dx9 dx9Var, int i, zw9 zw9Var, ax9 ax9Var, boolean z, qv9 qv9Var, dk9 dk9Var) {
        byte b = 1;
        byte b2 = 9;
        bm1 bm1Var = new bm1(this, b2);
        this.l1 = bm1Var;
        this.m1 = new bv9(this, (byte) 7);
        this.n1 = new bv9(this, (byte) 8);
        this.o1 = new bv9(this, b2);
        this.p1 = new kx5(this, (byte) 2);
        byte b3 = 0;
        this.q1 = new fv9(this, b3);
        this.r1 = new fv9(this, b);
        this.s1 = new gv9(this, b3);
        this.t1 = new gv9(this, b);
        this.u1 = new hv9(this);
        this.a = context.getApplicationContext();
        this.b = (CameraManager) context.getSystemService("camera");
        this.c = hw5Var;
        this.d = dx9Var;
        this.e = dx9Var.a;
        this.f = i;
        this.g = zw9Var;
        this.h = ax9Var;
        this.i = z;
        this.j = qv9Var;
        this.k = dk9Var;
        hw5Var.addOnLayoutChangeListener(bm1Var);
    }

    public static Range B(Range[] rangeArr, int i) {
        Range range = null;
        if (rangeArr == null) {
            return null;
        }
        boolean equalsIgnoreCase = "samsung".equalsIgnoreCase(Build.MANUFACTURER);
        int i2 = i / 2;
        Range range2 = null;
        Range range3 = null;
        for (Range range4 : rangeArr) {
            if (range4.contains((Range) Integer.valueOf(i))) {
                if (((Integer) range4.getUpper()).intValue() == i && ((Integer) range4.getLower()).intValue() >= i2 && (range3 == null || ((Integer) range4.getLower()).intValue() < ((Integer) range3.getLower()).intValue())) {
                    range3 = range4;
                }
                if (i <= 30 && ((Integer) range4.getUpper()).intValue() == i && ((Integer) range4.getLower()).intValue() < i2 && (range2 == null || ((Integer) range4.getLower()).intValue() > ((Integer) range2.getLower()).intValue())) {
                    range2 = range4;
                }
                if (range == null || ((Integer) range4.getLower()).intValue() > ((Integer) range.getLower()).intValue() || (((Integer) range4.getLower()).equals(range.getLower()) && ((Integer) range4.getUpper()).intValue() < ((Integer) range.getUpper()).intValue())) {
                    range = range4;
                }
            }
        }
        return (!equalsIgnoreCase || range == null) ? range3 != null ? range3 : range2 != null ? range2 : range : range;
    }

    public static boolean D(CameraCharacteristics cameraCharacteristics) {
        Integer num;
        return (cameraCharacteristics == null || (num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE)) == null || num.intValue() != 1) ? false : true;
    }

    public static float S(CameraCharacteristics cameraCharacteristics) {
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect == null || rect.width() <= 0 || rect.height() <= 0) {
            return 1.3333334f;
        }
        return Math.max(rect.width(), rect.height()) / Math.min(rect.width(), rect.height());
    }

    public static float V(double d, long j, long j2) {
        if (j2 == 0) {
            return 0.0f;
        }
        double d2 = j2;
        double d3 = j / d2;
        return (float) (Math.sqrt(Math.max(0.0d, (d / d2) - (d3 * d3))) / 1000000.0d);
    }

    public static long c(Size size) {
        return size.getWidth() * size.getHeight();
    }

    public static float d(long j, long j2) {
        if (j2 == 0) {
            return 0.0f;
        }
        return (j / j2) / 1000000.0f;
    }

    public static String e(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "UNKNOWN" : "CAMERA_SERVICE" : "CAMERA_DEVICE" : "CAMERA_DISABLED" : "MAX_CAMERAS_IN_USE" : "CAMERA_IN_USE";
    }

    public static jq h(Size[] sizeArr, float f, dx9 dx9Var, zw9 zw9Var) {
        short s;
        jq i;
        zw9 zw9Var2;
        jq i2;
        zw9 zw9Var3 = zw9.c;
        if (zw9Var == zw9Var3) {
            s = dx9Var.a;
        } else {
            s = 720;
            dx9 dx9Var2 = dx9.b;
            zw9 zw9Var4 = zw9.a;
            if (dx9Var == dx9Var2) {
                if (zw9Var == zw9Var4) {
                    s = 960;
                }
            } else if (zw9Var != zw9Var4) {
                s = 540;
            }
        }
        jq i3 = i(sizeArr, f, s, zw9Var);
        if (i3 != null) {
            return i3;
        }
        if (dx9Var == dx9.c && zw9Var == (zw9Var2 = zw9.b) && (i2 = i(sizeArr, f, 480, zw9Var2)) != null) {
            return i2;
        }
        short s2 = dx9Var.a;
        if (zw9Var != zw9Var3 && (i = i(sizeArr, f, s2, zw9Var3)) != null) {
            return i;
        }
        short s3 = dx9Var.a;
        Size size = null;
        for (Size size2 : sizeArr) {
            if (Math.min(size2.getWidth(), size2.getHeight()) <= 1088 && Math.max(size2.getWidth(), size2.getHeight()) <= 1920 && Math.min(size2.getWidth(), size2.getHeight()) >= s3 && (size == null || c(size2) < c(size))) {
                size = size2;
            }
        }
        if (size == null) {
            for (Size size3 : sizeArr) {
                if (Math.min(size3.getWidth(), size3.getHeight()) <= 1088 && Math.max(size3.getWidth(), size3.getHeight()) <= 1920 && (size == null || Math.min(size3.getWidth(), size3.getHeight()) > Math.min(size.getWidth(), size.getHeight()) || (Math.min(size3.getWidth(), size3.getHeight()) == Math.min(size.getWidth(), size.getHeight()) && c(size3) < c(size)))) {
                    size = size3;
                }
            }
            if (size == null) {
                bqb.d("Camera has no output at or below the bandwidth cap");
                return null;
            }
        }
        return new jq((Object) size, (Object) zw9Var3, Math.min(Math.min(size.getWidth(), size.getHeight()), 1088), (byte) 13);
    }

    public static jq i(Size[] sizeArr, float f, int i, zw9 zw9Var) {
        jq jqVar = null;
        float f2 = 0.0f;
        for (Size size : sizeArr) {
            int y = j07.y(i, 15, 100, i);
            int min = Math.min(1920, i << 1);
            int min2 = Math.min(size.getWidth(), size.getHeight());
            int max = Math.max(size.getWidth(), size.getHeight());
            if (min2 >= i && min2 <= y && max <= min) {
                float min3 = (Math.min(1.0f, f / (Math.max(size.getWidth(), size.getHeight()) / Math.min(size.getWidth(), size.getHeight()))) * i) / Math.min(size.getWidth(), size.getHeight());
                if (jqVar == null || min3 > f2 || (min3 == f2 && c(size) < c((Size) jqVar.c))) {
                    jqVar = new jq((Object) size, (Object) zw9Var, i, (byte) 13);
                    f2 = min3;
                }
            }
        }
        return jqVar;
    }

    public static boolean p(int[] iArr, int i) {
        if (iArr != null) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long y(long j) {
        if (j == 0) {
            return -1L;
        }
        return (SystemClock.elapsedRealtimeNanos() - j) / 1000000;
    }

    public final void A(String str, Exception exc) {
        String str2;
        boolean z;
        pv9 pv9Var = this.w;
        if (pv9Var != null) {
            synchronized (pv9Var) {
                z = pv9Var.E;
            }
            if (z) {
                N(new IllegalStateException("Unable to apply 30 fps fallback after recording started: ".concat(str), exc));
                return;
            }
        }
        if (this.c0) {
            if (exc == null) {
                exc = new IllegalStateException("30 fps fallback session failed");
            }
            N(exc);
            return;
        }
        this.c0 = true;
        this.g0 = true;
        l();
        jq jqVar = this.K;
        if (jqVar == null) {
            N(new IllegalStateException("Regular camera fallback is unavailable", exc));
            return;
        }
        this.I = ax9.b;
        CameraCharacteristics cameraCharacteristics = this.p;
        this.J = B(cameraCharacteristics == null ? null : (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES), 30);
        this.q = (Size) jqVar.c;
        this.r = jqVar.b;
        this.H = (zw9) jqVar.d;
        this.i0 = null;
        this.j0 = null;
        w("frame-rate fallback changed stream configuration", exc, 1);
        vv9 vv9Var = this.v;
        if (vv9Var != null) {
            vv9Var.l();
            this.v = null;
        }
        pv9 pv9Var2 = this.w;
        if (pv9Var2 != null) {
            pv9Var2.u();
            this.w = null;
        }
        this.t = null;
        try {
            t();
            O();
            qv9 qv9Var = this.j;
            StringBuilder l = k10.l("60 fps fallback: reason=", str);
            if (exc == null) {
                str2 = "";
            } else {
                str2 = ", error=" + exc;
            }
            l.append(str2);
            l.append(", recording=");
            l.append(this.q);
            l.append(", crop=");
            l.append(this.r);
            l.append(", fpsRange=");
            l.append(this.J);
            qv9Var.b(l.toString());
            Handler handler = this.n;
            if (!this.U || handler == null) {
                return;
            }
            handler.post(new bv9(this, (byte) 2));
        } catch (Exception e) {
            N(e);
        }
    }

    public final void C(CameraDevice cameraDevice, String str, IllegalStateException illegalStateException) {
        String str2;
        int i = 1;
        if (cameraDevice == this.y) {
            l();
            this.y = null;
            m(cameraDevice, 1);
            if (illegalStateException == null) {
                illegalStateException = new IllegalStateException("Active camera ".concat(str));
            }
            M(illegalStateException);
            return;
        }
        if (cameraDevice == this.q0) {
            this.q0 = null;
        }
        if (!this.m0) {
            m(cameraDevice, 1);
            return;
        }
        qv9 qv9Var = this.j;
        StringBuilder l = k10.l("camera dual-active fallback: reason=standby device ", str);
        if (illegalStateException == null) {
            str2 = "";
        } else {
            str2 = ", error=" + illegalStateException;
        }
        l.append(str2);
        qv9Var.b(l.toString());
        boolean z = false;
        this.m0 = false;
        this.k0 = false;
        this.l0 = true;
        this.r0 = null;
        n();
        boolean z2 = this.U && this.y != null && this.z == null && !this.V;
        if (this.V && this.s0 != null) {
            z = true;
        }
        if (z2) {
            i = 3;
        } else if (z) {
            i = 4;
        }
        m(cameraDevice, i);
    }

    public final boolean E(String str, String str2) {
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        for (Set<String> set : this.b.getConcurrentCameraIds()) {
            if (set.contains(str) && set.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean F() {
        CameraCharacteristics cameraCharacteristics;
        return this.F == yw9.b && (cameraCharacteristics = this.p) != null && Boolean.TRUE.equals(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE));
    }

    public final void G(CameraDevice cameraDevice) {
        this.t0.remove(cameraDevice);
        this.u0.remove(cameraDevice);
        if (cameraDevice == this.y) {
            this.y = null;
        }
        if (cameraDevice == this.q0) {
            this.q0 = null;
        }
        qv9 qv9Var = this.j;
        StringBuilder sb = new StringBuilder("camera device closed: id=");
        sb.append(cameraDevice.getId());
        sb.append(", owned=");
        sb.append(this.t0.size());
        sb.append(", closing=");
        sb.append(this.u0.size());
        sb.append(", afterClose=");
        int i = this.v1;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "APPLY_REQUEST" : "CONTINUE_SWITCH" : "RETRY_SESSION" : "REOPEN" : "NONE");
        sb.append(", closeElapsedMs=");
        sb.append(y(this.B0));
        qv9Var.b(sb.toString());
        if (this.u0.isEmpty()) {
            int i2 = this.v1;
            this.v1 = 1;
            if (!this.U || this.Y || i2 == 1) {
                return;
            }
            int F = js8.F(i2);
            if (F == 1) {
                this.V = false;
                H();
                return;
            }
            if (F == 2) {
                if (this.y == null || this.z != null) {
                    return;
                }
                this.j.b("retrying capture session after standby camera closed");
                r();
                return;
            }
            if (F == 3) {
                this.j.b("continuing pending switch after DUAL_ACTIVE fallback");
                q();
            } else if (F == 4) {
                a();
            }
        }
    }

    public final void H() {
        if (this.U && this.w0 == null && this.y == null) {
            if (td.b(this.a, "android.permission.CAMERA") != 0) {
                N(new SecurityException("Camera permission is not granted"));
                return;
            }
            if (td.b(this.a, "android.permission.RECORD_AUDIO") != 0) {
                N(new SecurityException("Audio recording permission is not granted"));
                return;
            }
            try {
                this.C0 = SystemClock.elapsedRealtimeNanos();
                R(this.E);
                long y = y(this.C0);
                if (this.y == null && this.w == null) {
                    K();
                }
                SurfaceTexture surfaceTexture = this.c.getSurfaceTexture();
                if (surfaceTexture != null) {
                    hw5 hw5Var = this.c;
                    int max = Math.max(1, Math.min(720, Math.min(hw5Var.getWidth(), hw5Var.getHeight())));
                    surfaceTexture.setDefaultBufferSize(max, max);
                    if (this.s == null) {
                        this.s = new Surface(surfaceTexture);
                    }
                    boolean z = false;
                    if (this.w == null) {
                        u();
                    } else {
                        vv9 vv9Var = this.v;
                        if (vv9Var != null) {
                            vv9Var.n(this.q, this.r, D(this.p));
                            Surface surface = null;
                            if (!this.m0 && this.p0) {
                                this.p0 = false;
                                vv9 vv9Var2 = this.v;
                                Handler handler = vv9Var2.u;
                                if (vv9Var2.r0 && handler != null) {
                                    handler.post(new ox6((Object) vv9Var2, z, (Object) surface, (byte) 21));
                                }
                            }
                            vv9 vv9Var3 = this.v;
                            Surface surface2 = vv9Var3.w;
                            if (surface2 == null) {
                                throw new IllegalStateException("GL processor is not started");
                            }
                            this.t = surface2;
                            if (this.m0 && (!vv9Var3.f || (surface = vv9Var3.y) == null)) {
                                throw new IllegalStateException("Secondary GL camera surface is unavailable");
                            }
                            this.u = surface;
                        }
                    }
                    J();
                    this.F0 = SystemClock.elapsedRealtimeNanos();
                    this.j.b("camera open requested: id=" + this.o + ", recording=" + this.q + ", crop=" + this.r + ", selectionElapsedMs=" + y + ", dualActive=" + this.m0);
                    I(this.o, false);
                }
            } catch (Exception e) {
                N(e);
            }
        }
    }

    public final void I(String str, boolean z) {
        lv9 lv9Var = new lv9(this, z ? this.r1 : this.q1, z);
        if (z) {
            this.x0 = lv9Var;
        } else {
            this.w0 = lv9Var;
        }
        try {
            this.b.openCamera(str, lv9Var, this.n);
        } catch (CameraAccessException | RuntimeException e) {
            lv9Var.c();
            if (z) {
                if (this.x0 == lv9Var) {
                    this.x0 = null;
                }
            } else if (this.w0 == lv9Var) {
                this.w0 = null;
            }
            throw e;
        }
    }

    public final void J() {
        if (this.m0 && !this.l0 && this.x0 == null && this.q0 == null) {
            yw9 yw9Var = this.G;
            yw9 yw9Var2 = yw9.a;
            jv9 jv9Var = (yw9Var == yw9Var2 ? yw9.b : yw9Var2) == yw9Var2 ? this.i0 : this.j0;
            if (jv9Var != null) {
                try {
                    String str = jv9Var.a;
                    this.r0 = jv9Var;
                    this.A0 = SystemClock.elapsedRealtimeNanos();
                    this.j.b("warm camera open requested: id=" + str + ", facing=" + jv9Var.b);
                    I(str, true);
                } catch (Exception e) {
                    w("standby open request failed", e, 1);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K() {
        boolean z;
        String str;
        if (this.l0) {
            return;
        }
        if (this.k0) {
            this.m0 = true;
            return;
        }
        int i = Build.VERSION.SDK_INT;
        qv9 qv9Var = this.j;
        if (i < 30) {
            this.l0 = true;
            qv9Var.b("camera dual-active capability: supported=false, reason=API<30");
            return;
        }
        if ("samsung".equalsIgnoreCase(Build.MANUFACTURER)) {
            if (i >= 31) {
                str = Build.SOC_MANUFACTURER;
                z = "Samsung".equalsIgnoreCase(str);
            } else {
                String str2 = Build.HARDWARE;
                String lowerCase = str2 == null ? "" : str2.toLowerCase(Locale.US);
                if (lowerCase.contains("exynos") || lowerCase.startsWith("s5e") || lowerCase.startsWith("universal")) {
                    z = true;
                }
            }
            if (!z) {
                this.l0 = true;
                qv9Var.b("camera dual-active capability: supported=false, reason=Samsung Exynos");
                return;
            }
            jv9 g = g();
            ax9 ax9Var = g.g;
            String str3 = g.a;
            yw9 yw9Var = g.b;
            yw9 yw9Var2 = yw9.a;
            if (yw9Var == yw9Var2) {
                yw9Var2 = yw9.b;
            }
            try {
                try {
                    R(yw9Var2);
                    jv9 g2 = g();
                    ax9 ax9Var2 = g2.g;
                    String str4 = g2.a;
                    boolean E = E(str3, str4);
                    this.k0 = E;
                    if (E && (ax9Var != ax9Var2 || ax9Var == ax9.c)) {
                        this.k0 = false;
                        qv9Var.b("camera dual-active capability rejected: incompatible frame rate, first=" + g.d + "/" + g.e + ", second=" + g2.d + "/" + g2.e + ", firstFps=" + ((int) ax9Var.a) + ", secondFps=" + ((int) ax9Var2.a));
                    }
                    boolean z2 = this.k0;
                    if (!z2) {
                        this.l0 = true;
                    }
                    this.m0 = z2;
                    StringBuilder sb = new StringBuilder("camera dual-active capability: supported=");
                    sb.append(this.k0);
                    sb.append(", pair=");
                    sb.append(str3);
                    sb.append("+");
                    sb.append(str4);
                    sb.append(this.k0 ? "" : ", reason=pair not advertised");
                    qv9Var.b(sb.toString());
                } catch (Exception e) {
                    this.l0 = true;
                    qv9Var.b("camera dual-active capability unavailable: " + e);
                }
                return;
            } finally {
                b(g);
            }
        }
        z = false;
        if (!z) {
        }
    }

    public final void L() {
        this.v0 = true;
        this.U = false;
        this.c.setSurfaceTextureListener(null);
        this.c.removeOnLayoutChangeListener(this.l1);
        Handler handler = this.n;
        HandlerThread handlerThread = this.m;
        this.n = null;
        this.m = null;
        if (handler == null || handlerThread == null) {
            return;
        }
        handler.post(new hj9(this, handlerThread, (byte) 24));
    }

    public final void M(IllegalStateException illegalStateException) {
        boolean z;
        pv9 pv9Var = this.w;
        if (pv9Var != null) {
            synchronized (pv9Var) {
                z = pv9Var.E;
            }
            if (z) {
                this.j.a("camera lost while recording", illegalStateException);
                dk9 dk9Var = this.k;
                ((fx9) dk9Var.b).i.post(new vw9(dk9Var, illegalStateException, (byte) 1));
                return;
            }
        }
        N(illegalStateException);
    }

    public final void N(Exception exc) {
        this.j.a("camera error", exc);
        dk9 dk9Var = this.k;
        ((fx9) dk9Var.b).i.post(new vw9(dk9Var, exc, (byte) 0));
    }

    public final void O() {
        this.X0 = 0L;
        this.Y0 = 0L;
        this.Z0 = 0L;
        this.a1 = 0L;
        this.b1 = 0L;
        this.c1 = 0L;
        this.d1 = 0.0d;
        this.e1 = 0L;
        this.f1 = 0L;
        this.g1 = 0L;
        this.h1 = 0L;
        this.i1 = 0L;
        this.j1 = 0L;
        this.k1 = 0L;
    }

    public final void P() {
        this.I0 = 0L;
        this.J0 = 0L;
        this.K0 = 0L;
        this.L0 = 0L;
        this.M0 = 0L;
        this.N0 = 0L;
        this.O0 = 0.0d;
        this.P0 = 0L;
        this.Q0 = 0L;
        this.R0 = 0L;
        this.S0 = 0L;
        this.T0 = 0L;
        this.U0 = 0L;
        this.V0 = 0L;
        this.W0 = 0L;
    }

    public final kv9 Q(String str, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap, Size[] sizeArr, jq jqVar) {
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        qv9 qv9Var = this.j;
        ax9 ax9Var = this.h;
        ax9 ax9Var2 = ax9.b;
        if (ax9Var == ax9Var2 || this.g0) {
            Range B = B(rangeArr, 30);
            StringBuilder p = js8.p("fps selection: id=", str, ", requested=");
            p.append((int) ax9Var.a);
            p.append(", mode=REGULAR, range=");
            p.append(B);
            p.append(this.g0 ? ", reason=session-wide fallback" : "");
            qv9Var.b(p.toString());
            return new kv9((Object) ax9Var2, (Object) B, (Object) jqVar, (byte) 0);
        }
        byte b = ax9Var.a;
        Range B2 = B(rangeArr, b);
        if (B2 != null) {
            ArrayList arrayList = new ArrayList(sizeArr.length);
            int length = sizeArr.length;
            int i = 0;
            while (i < length) {
                int i2 = i;
                Size size = sizeArr[i2];
                int i3 = length;
                long outputMinFrameDuration = streamConfigurationMap.getOutputMinFrameDuration(SurfaceTexture.class, size);
                if (outputMinFrameDuration <= 0 || outputMinFrameDuration <= 1000000000 / b) {
                    arrayList.add(size);
                }
                i = i2 + 1;
                length = i3;
            }
            Size[] sizeArr2 = (Size[]) arrayList.toArray(new Size[0]);
            try {
                jq h = h(sizeArr2, S(cameraCharacteristics), this.d, this.g);
                qv9Var.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", mode=REGULAR, range=" + B2 + ", compatibleSizes=" + Arrays.toString(sizeArr2));
                return new kv9((Object) ax9.c, (Object) B2, (Object) h, (byte) 0);
            } catch (RuntimeException unused) {
                qv9Var.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: no compatible output pair, compatibleSizes=" + Arrays.toString(sizeArr2));
            }
        } else {
            qv9Var.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: advertisedRanges=" + Arrays.toString(rangeArr));
        }
        Range B3 = B(rangeArr, 30);
        qv9Var.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", fallback=30, range=" + B3);
        return new kv9((Object) ax9Var2, (Object) B3, (Object) jqVar, (byte) 0);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(28:44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|(2:(1:91)(1:69)|(7:71|72|73|(4:(1:(1:85)(1:83))|86|87|39)|37|38|39))|92|72|73|(1:75)|(0)|86|87|39) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01e6, code lost:
    
        if ((r31 == r8 && r13.equals(r4.get(r15)) && !r13.equals(((android.hardware.camera2.CameraCharacteristics) r14.c).get(r15))) != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ec, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R(yw9 yw9Var) {
        float floatValue;
        String str;
        jv9 g;
        CameraCharacteristics.Key key;
        int i;
        yw9 yw9Var2;
        int i2;
        int i3;
        String[] strArr;
        String str2;
        ao2 ao2Var;
        ao2 ao2Var2;
        String str3;
        ao2 ao2Var3;
        kv9 Q;
        ao2 ao2Var4;
        qv9 qv9Var;
        StringBuilder sb;
        Boolean bool;
        CameraCharacteristics.Key key2;
        ax9 ax9Var;
        yw9 yw9Var3 = yw9.b;
        yw9 yw9Var4 = yw9.a;
        jv9 jv9Var = yw9Var == yw9Var4 ? this.i0 : this.j0;
        String str4 = ", facing=";
        if (jv9Var != null) {
            b(jv9Var);
            this.j.b("camera outputs restored from cache: id=" + jv9Var.a + ", facing=" + yw9Var + ", recording=" + jv9Var.d + ", fps=" + ((int) jv9Var.g.a));
            return;
        }
        if (!this.f0) {
            this.f0 = true;
            if (this.h == ax9.c) {
                boolean Z = Z(yw9Var4);
                boolean Z2 = Z(yw9Var3);
                this.g0 = (Z && Z2) ? false : true;
                qv9 qv9Var2 = this.j;
                StringBuilder sb2 = new StringBuilder("60 fps session capability: front=");
                sb2.append(Z);
                sb2.append(", back=");
                sb2.append(Z2);
                sb2.append(", selected=");
                sb2.append(this.g0 ? 30 : 60);
                qv9Var2.b(sb2.toString());
            }
        }
        int i4 = yw9Var == yw9Var4 ? 0 : 1;
        String[] cameraIdList = this.b.getCameraIdList();
        int length = cameraIdList.length;
        ao2 ao2Var5 = null;
        ao2 ao2Var6 = null;
        int i5 = 0;
        while (i5 < length) {
            String[] strArr2 = cameraIdList;
            String str5 = strArr2[i5];
            int i6 = length;
            CameraCharacteristics cameraCharacteristics = this.b.getCameraCharacteristics(str5);
            ao2 ao2Var7 = ao2Var5;
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num == null || num.intValue() != i4) {
                i = i4;
                yw9Var2 = yw9Var4;
                i2 = i5;
            } else {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                i2 = i5;
                if (streamConfigurationMap == null) {
                    this.j.b("camera candidate rejected: id=" + str5 + ", reason=no stream map");
                    i = i4;
                    yw9Var2 = yw9Var4;
                } else {
                    int i7 = i4;
                    String str6 = str5;
                    Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
                    if (outputSizes == null || outputSizes.length == 0) {
                        yw9Var2 = yw9Var4;
                        strArr = strArr2;
                        i3 = i6;
                        ao2Var = ao2Var7;
                        i = i7;
                        ao2Var2 = ao2Var6;
                        str2 = str4;
                        this.j.b("camera candidate rejected: id=" + str6 + ", reason=no SurfaceTexture outputs");
                        ao2Var6 = ao2Var2;
                        ao2Var5 = ao2Var;
                        i5 = i2 + 1;
                        str4 = str2;
                        yw9Var4 = yw9Var2;
                        i4 = i;
                        cameraIdList = strArr;
                        length = i3;
                    } else {
                        try {
                            try {
                                jq h = h(outputSizes, S(cameraCharacteristics), this.d, this.g);
                                yw9Var2 = yw9Var4;
                                strArr = strArr2;
                                i3 = i6;
                                ao2Var = ao2Var7;
                                i = i7;
                                ao2Var3 = ao2Var6;
                                str6 = str6;
                                try {
                                    Q = Q(str6, cameraCharacteristics, streamConfigurationMap, outputSizes, h);
                                    try {
                                        ao2Var4 = new ao2(str6, cameraCharacteristics, outputSizes, h, Q, (byte) 11);
                                        qv9Var = this.j;
                                        sb = new StringBuilder();
                                        str3 = "camera candidate rejected: id=";
                                        try {
                                            sb.append("camera candidate accepted: id=");
                                            sb.append(str6);
                                            sb.append(str4);
                                            sb.append(yw9Var);
                                            sb.append(", flashAvailable=");
                                            bool = Boolean.TRUE;
                                            key2 = CameraCharacteristics.FLASH_INFO_AVAILABLE;
                                            str2 = str4;
                                        } catch (RuntimeException e) {
                                            e = e;
                                            str2 = str4;
                                        }
                                    } catch (RuntimeException e2) {
                                        e = e2;
                                        str2 = str4;
                                        str6 = str6;
                                        str3 = "camera candidate rejected: id=";
                                        ao2Var6 = ao2Var3;
                                        this.j.b(str3 + str6 + ", reason=" + e);
                                        ao2Var5 = ao2Var;
                                        i5 = i2 + 1;
                                        str4 = str2;
                                        yw9Var4 = yw9Var2;
                                        i4 = i;
                                        cameraIdList = strArr;
                                        length = i3;
                                    }
                                    try {
                                        sb.append(bool.equals(cameraCharacteristics.get(key2)));
                                        sb.append(", fps=");
                                        sb.append((int) ((ax9) Q.b).a);
                                        sb.append(", recording=");
                                        sb.append((Size) ((jq) Q.d).c);
                                        sb.append(", crop=");
                                        sb.append(((jq) Q.d).b);
                                        qv9Var.b(sb.toString());
                                    } catch (RuntimeException e3) {
                                        e = e3;
                                        ao2Var6 = ao2Var3;
                                        this.j.b(str3 + str6 + ", reason=" + e);
                                        ao2Var5 = ao2Var;
                                        i5 = i2 + 1;
                                        str4 = str2;
                                        yw9Var4 = yw9Var2;
                                        i4 = i;
                                        cameraIdList = strArr;
                                        length = i3;
                                    }
                                } catch (RuntimeException e4) {
                                    e = e4;
                                    str2 = str4;
                                }
                            } catch (RuntimeException e5) {
                                e = e5;
                                yw9Var2 = yw9Var4;
                                strArr = strArr2;
                                i3 = i6;
                                ao2Var = ao2Var7;
                                i = i7;
                                str6 = str6;
                                str2 = str4;
                                str3 = "camera candidate rejected: id=";
                                this.j.b(str3 + str6 + ", reason=" + e);
                                ao2Var5 = ao2Var;
                                i5 = i2 + 1;
                                str4 = str2;
                                yw9Var4 = yw9Var2;
                                i4 = i;
                                cameraIdList = strArr;
                                length = i3;
                            }
                        } catch (RuntimeException e6) {
                            e = e6;
                            yw9Var2 = yw9Var4;
                            strArr = strArr2;
                            i3 = i6;
                            ao2Var = ao2Var7;
                            i = i7;
                        }
                        if (ao2Var3 != null) {
                            if (!(yw9Var == yw9Var3 && bool.equals(cameraCharacteristics.get(key2)) && !bool.equals(((CameraCharacteristics) ao2Var3.c).get(key2)))) {
                                ao2Var6 = ao2Var3;
                                ax9Var = this.h;
                                if (ax9Var != ax9.b || ((ax9) Q.b) == ax9Var) {
                                    if (ao2Var != null) {
                                    }
                                    ao2Var5 = ao2Var4;
                                    i5 = i2 + 1;
                                    str4 = str2;
                                    yw9Var4 = yw9Var2;
                                    i4 = i;
                                    cameraIdList = strArr;
                                    length = i3;
                                }
                                ao2Var5 = ao2Var;
                                i5 = i2 + 1;
                                str4 = str2;
                                yw9Var4 = yw9Var2;
                                i4 = i;
                                cameraIdList = strArr;
                                length = i3;
                            }
                        }
                        ao2Var6 = ao2Var4;
                        ax9Var = this.h;
                        if (ax9Var != ax9.b) {
                        }
                        if (ao2Var != null) {
                        }
                        ao2Var5 = ao2Var4;
                        i5 = i2 + 1;
                        str4 = str2;
                        yw9Var4 = yw9Var2;
                        i4 = i;
                        cameraIdList = strArr;
                        length = i3;
                    }
                }
            }
            strArr = strArr2;
            i3 = i6;
            ao2Var = ao2Var7;
            ao2Var2 = ao2Var6;
            str2 = str4;
            ao2Var6 = ao2Var2;
            ao2Var5 = ao2Var;
            i5 = i2 + 1;
            str4 = str2;
            yw9Var4 = yw9Var2;
            i4 = i;
            cameraIdList = strArr;
            length = i3;
        }
        yw9 yw9Var5 = yw9Var4;
        String str7 = str4;
        ao2 ao2Var8 = ao2Var6;
        if (ao2Var5 == null) {
            ao2Var5 = ao2Var8;
        }
        if (ao2Var5 == null) {
            bqb.d("Requested camera is not available");
            return;
        }
        String str8 = (String) ao2Var5.b;
        CameraCharacteristics cameraCharacteristics2 = (CameraCharacteristics) ao2Var5.c;
        Size[] sizeArr = (Size[]) ao2Var5.d;
        jq jqVar = (jq) ao2Var5.e;
        kv9 kv9Var = (kv9) ao2Var5.f;
        jq jqVar2 = (jq) kv9Var.d;
        this.o = str8;
        this.G = yw9Var;
        this.p = cameraCharacteristics2;
        this.I = (ax9) kv9Var.b;
        this.J = (Range) kv9Var.c;
        this.c0 = false;
        this.K = jqVar;
        O();
        this.q = (Size) jqVar2.c;
        this.r = jqVar2.b;
        this.H = (zw9) jqVar2.d;
        if (Build.VERSION.SDK_INT >= 30) {
            key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
            Range range = (Range) cameraCharacteristics2.get(key);
            if (range != null) {
                floatValue = ((Float) range.getUpper()).floatValue();
            }
            floatValue = 1.0f;
        } else {
            Float f = (Float) cameraCharacteristics2.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
            if (f != null) {
                floatValue = f.floatValue();
            }
            floatValue = 1.0f;
        }
        this.N = Math.max(1.0f, Math.min(4.0f, floatValue));
        Size size = this.q;
        StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) cameraCharacteristics2.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        long j = -1;
        if (streamConfigurationMap2 != null) {
            try {
                j = streamConfigurationMap2.getOutputMinFrameDuration(SurfaceTexture.class, size);
            } catch (RuntimeException unused) {
            }
        }
        qv9 qv9Var3 = this.j;
        StringBuilder sb3 = new StringBuilder("camera outputs selected: output=");
        sb3.append((int) this.e);
        sb3.append("x");
        sb3.append((int) this.e);
        sb3.append(", displayRotation=");
        sb3.append(x());
        sb3.append(", cameraMode=");
        sb3.append(this.H);
        if (this.H != this.g) {
            str = " (fallback from " + this.g + ")";
        } else {
            str = "";
        }
        sb3.append(str);
        sb3.append(", crop=");
        sb3.append(this.r);
        sb3.append(", recording=");
        sb3.append(this.q);
        sb3.append(", sensorAspect=");
        sb3.append(S(cameraCharacteristics2));
        sb3.append(", recordingMinFrameDurationNs=");
        sb3.append(j);
        sb3.append(", fps=");
        sb3.append((int) this.I.a);
        sb3.append(", fpsRange=");
        sb3.append(this.J);
        sb3.append(", timestampSource=");
        sb3.append(D(this.p) ? "REALTIME" : "UNKNOWN");
        sb3.append(this.I != this.h ? op9.l(new StringBuilder(" (fallback from "), this.h.a, ")") : "");
        qv9Var3.b(sb3.toString());
        if (yw9Var == yw9Var5) {
            if (!this.a0) {
                this.a0 = true;
                Integer num2 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                Integer num3 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_ORIENTATION);
                Range[] rangeArr = (Range[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                int[] iArr = (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
                Boolean bool2 = (Boolean) cameraCharacteristics2.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                Rect rect = (Rect) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
                qv9 qv9Var4 = this.j;
                StringBuilder sb4 = new StringBuilder("camera capabilities: id=");
                sb4.append(str8);
                sb4.append(str7);
                sb4.append(yw9Var);
                sb4.append(", hardwareLevel=");
                sb4.append(num2 != null ? "unknown" : num2.intValue() == 2 ? "LEGACY" : num2.intValue() == 0 ? "LIMITED" : num2.intValue() == 1 ? "FULL" : num2.intValue() == 3 ? "LEVEL_3" : (Build.VERSION.SDK_INT < 28 || num2.intValue() != 4) ? String.valueOf(num2) : "EXTERNAL");
                sb4.append(", sensorOrientation=");
                sb4.append(num3);
                sb4.append(", activeArray=");
                sb4.append(rect);
                sb4.append(", flashAvailable=");
                sb4.append(bool2);
                sb4.append(", aeModes=");
                sb4.append(Arrays.toString(iArr));
                sb4.append(", fpsRanges=");
                sb4.append(Arrays.toString(rangeArr));
                sb4.append(", outputSizes=");
                sb4.append(Arrays.toString(sizeArr));
                qv9Var4.b(sb4.toString());
            }
            g = g();
            if (g.b != yw9Var5) {
                this.i0 = g;
                return;
            } else {
                this.j0 = g;
                return;
            }
        }
        if (!this.b0) {
            this.b0 = true;
            Integer num22 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            Integer num32 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_ORIENTATION);
            Range[] rangeArr2 = (Range[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            int[] iArr2 = (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
            Boolean bool22 = (Boolean) cameraCharacteristics2.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
            Rect rect2 = (Rect) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            qv9 qv9Var42 = this.j;
            StringBuilder sb42 = new StringBuilder("camera capabilities: id=");
            sb42.append(str8);
            sb42.append(str7);
            sb42.append(yw9Var);
            sb42.append(", hardwareLevel=");
            sb42.append(num22 != null ? "unknown" : num22.intValue() == 2 ? "LEGACY" : num22.intValue() == 0 ? "LIMITED" : num22.intValue() == 1 ? "FULL" : num22.intValue() == 3 ? "LEVEL_3" : (Build.VERSION.SDK_INT < 28 || num22.intValue() != 4) ? String.valueOf(num22) : "EXTERNAL");
            sb42.append(", sensorOrientation=");
            sb42.append(num32);
            sb42.append(", activeArray=");
            sb42.append(rect2);
            sb42.append(", flashAvailable=");
            sb42.append(bool22);
            sb42.append(", aeModes=");
            sb42.append(Arrays.toString(iArr2));
            sb42.append(", fpsRanges=");
            sb42.append(Arrays.toString(rangeArr2));
            sb42.append(", outputSizes=");
            sb42.append(Arrays.toString(sizeArr));
            qv9Var42.b(sb42.toString());
        }
        g = g();
        if (g.b != yw9Var5) {
        }
    }

    public final void T(boolean z) {
        Handler handler = this.n;
        if (!this.U || handler == null) {
            return;
        }
        handler.post(new lb8((byte) 7, (Object) this, z));
    }

    public final boolean U(float f) {
        this.M = Math.max(0.0f, Math.min(1.0f, f));
        Handler handler = this.n;
        if (!this.U || handler == null) {
            return false;
        }
        handler.removeCallbacks(this.o1);
        handler.post(this.o1);
        return true;
    }

    public final void W() {
        pv9 pv9Var;
        boolean z;
        if (!this.U || this.z == null || (pv9Var = this.w) == null) {
            return;
        }
        synchronized (pv9Var) {
            z = pv9Var.E;
        }
        if (z) {
            return;
        }
        try {
            pv9 pv9Var2 = this.w;
            this.x = pv9Var2;
            Handler handler = this.n;
            if (handler != null) {
                handler.removeCallbacks(this.m1);
                handler.postDelayed(this.m1, 3000L);
            }
            pv9Var2.t(new ev9(this, pv9Var2, (byte) 0), new ev9(this, pv9Var2, (byte) 1));
            this.j.b("first camera frame received; audio startup requested: segmentElapsedMs=" + y(this.E0));
        } catch (RuntimeException e) {
            f();
            N(e);
        }
    }

    public final void X(zv9 zv9Var, long j, yw9 yw9Var) {
        if (this.v0) {
            this.j.b("camera segment start ignored: controller released");
            return;
        }
        if (this.m == null) {
            HandlerThread handlerThread = new HandlerThread("RoundVideoCamera2");
            this.m = handlerThread;
            handlerThread.start();
            this.n = new Handler(this.m.getLooper());
        }
        this.D = zv9Var;
        this.L = j;
        this.E = yw9Var;
        byte b = 1;
        this.U = true;
        this.Y = false;
        this.c0 = false;
        this.d0 = false;
        this.e0 = false;
        this.x = null;
        this.Z = true;
        this.E0 = SystemClock.elapsedRealtimeNanos();
        P();
        O();
        this.j.b("camera segment start: facing=" + yw9Var + ", timelineOffsetUs=" + j + ", textureAvailable=" + this.c.isAvailable());
        this.c.setSurfaceTextureListener(this.p1);
        Handler handler = this.n;
        if (this.U && handler != null && this.c.isAvailable()) {
            handler.post(new bv9(this, b));
        }
    }

    public final boolean Y() {
        Handler handler = this.n;
        byte b = 0;
        if (!this.U || this.Y || handler == null) {
            return false;
        }
        this.Y = true;
        this.Z = false;
        this.j.b("camera segment stop requested");
        handler.post(new bv9(this, b));
        return true;
    }

    public final boolean Z(yw9 yw9Var) {
        mv9 mv9Var;
        StreamConfigurationMap streamConfigurationMap;
        Size[] outputSizes;
        int i = yw9Var == yw9.a ? 0 : 1;
        CameraManager cameraManager = this.b;
        String[] cameraIdList = cameraManager.getCameraIdList();
        int length = cameraIdList.length;
        int i2 = 0;
        while (i2 < length) {
            String str = cameraIdList[i2];
            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num != null && num.intValue() == i && (streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null && (outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class)) != null && outputSizes.length != 0) {
                try {
                    mv9Var = this;
                    try {
                    } catch (RuntimeException unused) {
                        continue;
                    }
                } catch (RuntimeException unused2) {
                }
                if (((ax9) mv9Var.Q(str, cameraCharacteristics, streamConfigurationMap, outputSizes, h(outputSizes, S(cameraCharacteristics), this.d, this.g)).b) == ax9.c) {
                    return true;
                }
                i2++;
                this = mv9Var;
            }
            mv9Var = this;
            i2++;
            this = mv9Var;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        CameraDevice cameraDevice;
        CameraCaptureSession cameraCaptureSession = this.z;
        if (!this.U || cameraCaptureSession == null || (cameraDevice = this.y) == null) {
            return;
        }
        try {
            if (cameraDevice != null) {
                try {
                    if (this.t != null) {
                        CaptureRequest.Builder v = v(cameraDevice, this.t, g(), true, false);
                        this.B = v;
                        CameraCaptureSession cameraCaptureSession2 = this.z;
                        if (cameraCaptureSession2 != null) {
                            cameraCaptureSession2.setRepeatingRequest(v.build(), this.u1, this.n);
                            return;
                        }
                        return;
                    }
                } catch (CameraAccessException e) {
                    e = e;
                    Exception exc = e;
                    if (!this.m0) {
                        z("active repeating request failed", exc, false);
                        return;
                    } else if (this.I == ax9.c) {
                        A("60 fps updated request rejected", exc);
                        return;
                    } else {
                        N(exc);
                        return;
                    }
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    Exception exc2 = e;
                    if (!this.m0) {
                    }
                } catch (IllegalStateException e3) {
                    e = e3;
                    IllegalStateException illegalStateException = e;
                    if (this.m0) {
                        z("active repeating request rejected", illegalStateException, false);
                        return;
                    }
                    if (!this.U || this.Y || cameraCaptureSession != this.z) {
                        this.j.b("stale repeating request rejection ignored: " + illegalStateException.getMessage());
                        return;
                    }
                    this.j.b("repeating request rejected by closed camera; reopening device: " + illegalStateException.getMessage());
                    l();
                    CameraDevice cameraDevice2 = this.y;
                    this.y = null;
                    if (cameraDevice2 == null) {
                        H();
                        return;
                    } else {
                        this.B0 = SystemClock.elapsedRealtimeNanos();
                        m(cameraDevice2, 2);
                        return;
                    }
                }
            }
            throw new IllegalStateException("Camera request surfaces are unavailable");
        } catch (CameraAccessException e4) {
            e = e4;
        } catch (IllegalArgumentException e5) {
            e = e5;
        } catch (IllegalStateException e6) {
            e = e6;
        }
    }

    public final void a0(yw9 yw9Var) {
        if (!this.U || this.V || yw9Var == this.F) {
            return;
        }
        this.V = true;
        this.W = true;
        this.O = false;
        this.P = false;
        this.M = 0.0f;
        dk9 dk9Var = this.k;
        ((fx9) dk9Var.b).i.post(new hj9(dk9Var, yw9Var, (byte) 28));
        this.H0 = SystemClock.elapsedRealtimeNanos();
        this.j.b("camera device switch started: from=" + this.F + ", to=" + yw9Var);
        if (b0(yw9Var)) {
            return;
        }
        if (this.m0) {
            this.s0 = yw9Var;
            this.j.b("camera switch path: waiting for DUAL_ACTIVE standby session");
            return;
        }
        vv9 vv9Var = this.v;
        if (vv9Var != null) {
            yw9 yw9Var2 = this.F;
            Handler handler = vv9Var.u;
            if (vv9Var.r0 && handler != null) {
                handler.post(new nx8((Object) vv9Var, (Object) yw9Var2, (Object) yw9Var, (Object) handler, (byte) 12));
            }
        }
        q();
    }

    public final void b(jv9 jv9Var) {
        this.o = jv9Var.a;
        this.G = jv9Var.b;
        this.p = jv9Var.c;
        this.q = jv9Var.d;
        this.r = jv9Var.e;
        this.H = jv9Var.f;
        this.I = jv9Var.g;
        this.J = jv9Var.h;
        this.K = jv9Var.i;
        this.N = jv9Var.j;
        this.c0 = false;
        O();
    }

    public final boolean b0(yw9 yw9Var) {
        CameraDevice cameraDevice;
        CameraDevice cameraDevice2;
        CameraCaptureSession cameraCaptureSession;
        CameraCaptureSession cameraCaptureSession2;
        jv9 jv9Var;
        mv9 mv9Var;
        Exception exc;
        CaptureRequest.Builder v;
        if (!this.m0 || !this.n0 || !this.o0 || (cameraDevice = this.y) == null || (cameraDevice2 = this.q0) == null || (cameraCaptureSession = this.z) == null || (cameraCaptureSession2 = this.A) == null || (jv9Var = this.r0) == null || jv9Var.b != yw9Var || this.v == null) {
            return false;
        }
        this.y = cameraDevice2;
        this.q0 = cameraDevice;
        this.z = cameraCaptureSession2;
        this.A = cameraCaptureSession;
        CaptureRequest.Builder builder = this.B;
        this.B = this.C;
        this.C = builder;
        Surface surface = this.t;
        this.t = this.u;
        this.u = surface;
        this.r0 = this.F == yw9.a ? this.i0 : this.j0;
        b(jv9Var);
        this.F = yw9Var;
        boolean z = true;
        try {
            try {
                v = v(this.y, this.t, jv9Var, true, false);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                e = e;
                mv9Var = this;
            }
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            mv9Var = this;
        }
        try {
            this.B = v;
            this.z.setRepeatingRequest(v.build(), this.u1, this.n);
            jv9 jv9Var2 = this.r0;
            if (jv9Var2 != null) {
                try {
                    CaptureRequest.Builder v2 = v(this.q0, this.u, jv9Var2, false, false);
                    this.C = v2;
                    this.A.setRepeatingRequest(v2.build(), this.u1, this.n);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e3) {
                    exc = e3;
                    mv9Var = this;
                    mv9Var.z("role switch request failed", exc, false);
                    return true;
                }
            }
            boolean z2 = !this.p0;
            this.p0 = z2;
            long j = this.H0;
            vv9 vv9Var = this.v;
            cv9 cv9Var = new cv9(this, yw9Var, j, (byte) 0);
            Handler handler = vv9Var.u;
            if (vv9Var.r0 && handler != null) {
                handler.post(new ox6((Object) vv9Var, z2, (Object) cv9Var, (byte) 21));
            }
            this.n0 = true;
            this.o0 = true;
            this.W = false;
            this.V = false;
            this.X = false;
            O();
            this.j.b("camera switch path: DUAL_ACTIVE, activeId=" + this.y.getId() + ", standbyId=" + this.q0.getId() + ", input=" + (this.p0 ? 1 : 0) + ", elapsedMs=" + y(this.H0));
            this.c.post(new bv9(this, (byte) 4));
            dk9 dk9Var = this.k;
            ((fx9) dk9Var.b).i.post(new ox6((Object) dk9Var, (Object) new iv9(this.F, this.H, this.I, this.q, this.N, F()), z, (byte) 22));
            return true;
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e4) {
            e = e4;
            mv9Var = this;
            exc = e;
            mv9Var.z("role switch request failed", exc, false);
            return true;
        }
    }

    public final void c0() {
        if (this.Z) {
            this.c.setTransform(new Matrix());
            if (x() != this.D0) {
                bv9 bv9Var = new bv9(this, (byte) 3);
                Handler handler = this.n;
                if (handler != null) {
                    handler.post(bv9Var);
                }
            }
        }
    }

    public final void f() {
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.m1);
        }
        this.x = null;
    }

    public final jv9 g() {
        return new jv9(this.o, this.G, this.p, this.q, this.r, this.H, this.I, this.J, this.K, this.N);
    }

    public final void j(String str, Exception exc) {
        String str2;
        this.l0 = true;
        int i = 0;
        this.k0 = false;
        this.m0 = false;
        this.s0 = null;
        l();
        n();
        this.y = null;
        this.q0 = null;
        this.r0 = null;
        this.w0 = null;
        this.x0 = null;
        qv9 qv9Var = this.j;
        StringBuilder p = js8.p("camera recovery: reason=", str, ", target=");
        p.append(this.E);
        p.append(", devices=");
        p.append(this.t0.size());
        p.append(", switchElapsedMs=");
        p.append(y(this.H0));
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        p.append(str2);
        qv9Var.b(p.toString());
        if (this.t0.isEmpty()) {
            this.V = false;
            if (!this.U || this.Y) {
                return;
            }
            H();
            return;
        }
        this.B0 = SystemClock.elapsedRealtimeNanos();
        ArrayList arrayList = new ArrayList(this.t0);
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m((CameraDevice) obj, 2);
        }
    }

    public final void k() {
        f();
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.n1);
        }
        this.V = false;
        this.v1 = 1;
        this.w0 = null;
        this.x0 = null;
        this.Z = false;
        this.W = false;
        this.X = false;
        this.B = null;
        this.P = false;
        this.s0 = null;
        l();
        n();
        this.y = null;
        this.q0 = null;
        this.r0 = null;
        if (!this.t0.isEmpty()) {
            this.B0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("closing camera devices: count=" + this.t0.size());
            ArrayList arrayList = new ArrayList(this.t0);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                m((CameraDevice) obj, 1);
            }
        }
        vv9 vv9Var = this.v;
        if (vv9Var != null) {
            vv9Var.l();
            this.v = null;
        }
        Surface surface = this.s;
        if (surface != null) {
            surface.release();
            this.s = null;
        }
        this.t = null;
        this.u = null;
        this.m0 = false;
        this.n0 = false;
        this.o0 = false;
        this.p0 = false;
    }

    public final void l() {
        CameraCaptureSession cameraCaptureSession = this.z;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.z = null;
        }
        this.B = null;
    }

    public final void m(CameraDevice cameraDevice, int i) {
        ArrayList arrayList = this.u0;
        if (!arrayList.contains(cameraDevice)) {
            arrayList.add(cameraDevice);
        }
        if (i != 1) {
            this.v1 = i;
        }
        cameraDevice.close();
    }

    public final void n() {
        CameraCaptureSession cameraCaptureSession = this.A;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.A = null;
        }
        this.C = null;
        this.o0 = false;
    }

    public final void o() {
        yw9 yw9Var = this.s0;
        if (yw9Var != null && this.m0 && this.n0 && this.o0) {
            this.s0 = null;
            if (b0(yw9Var)) {
                return;
            }
            this.V = false;
            a0(yw9Var);
        }
    }

    public final void q() {
        this.s0 = null;
        this.j.b("camera switch path: sequential".concat(this.k0 ? ", reason=standby session not ready" : ", reason=concurrent pair unavailable"));
        l();
        CameraDevice cameraDevice = this.y;
        if (cameraDevice != null) {
            this.y = null;
            this.B0 = SystemClock.elapsedRealtimeNanos();
            m(cameraDevice, 2);
        } else {
            if (this.w0 != null) {
                return;
            }
            this.V = false;
            H();
        }
    }

    public final void r() {
        CameraDevice cameraDevice = this.y;
        if (cameraDevice == null || this.s == null || this.t == null) {
            return;
        }
        try {
            this.G0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("capture session requested: recording=" + this.q + ", fpsRange=" + this.J);
            cameraDevice.createCaptureSession(Arrays.asList(this.t), this.t1, this.n);
        } catch (CameraAccessException | IllegalArgumentException e) {
            if (this.I == ax9.c) {
                A("60 fps session creation rejected", e);
            } else {
                N(e);
            }
        }
    }

    public final void s() {
        CameraDevice cameraDevice = this.y;
        CameraDevice cameraDevice2 = this.q0;
        if (!this.m0 || cameraDevice == null || cameraDevice2 == null || this.t == null || this.u == null || this.z != null || this.A != null) {
            return;
        }
        this.n0 = false;
        this.o0 = false;
        try {
            this.G0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("dual capture sessions requested: activeId=" + cameraDevice.getId() + ", standbyId=" + cameraDevice2.getId() + ", input=" + this.q + ", fpsRange=" + this.J);
            cameraDevice.createCaptureSession(Arrays.asList(this.t), this.t1, this.n);
            cameraDevice2.createCaptureSession(Arrays.asList(this.u), this.s1, this.n);
        } catch (CameraAccessException | IllegalArgumentException e) {
            z("session request failed", e, false);
        }
    }

    public final void t() {
        Surface surface;
        Surface surface2;
        zv9 zv9Var = this.D;
        long j = this.L;
        short s = this.e;
        int i = this.f;
        byte b = this.h0;
        if (b <= 0) {
            b = this.I.a;
        }
        qv9 qv9Var = this.j;
        dk9 dk9Var = this.k;
        Objects.requireNonNull(dk9Var);
        dv9 dv9Var = new dv9(dk9Var, (byte) 0);
        dk9 dk9Var2 = this.k;
        Objects.requireNonNull(dk9Var2);
        pv9 pv9Var = new pv9(zv9Var, j, s, i, b, qv9Var, dv9Var, new dv9(dk9Var2, (byte) 1));
        this.w = pv9Var;
        synchronized (pv9Var) {
            if (pv9Var.D) {
                surface = pv9Var.q;
            } else {
                pv9Var.q();
                long nanoTime = System.nanoTime();
                try {
                    pv9Var.b();
                    pv9Var.a();
                    pv9Var.n.start();
                    pv9Var.D = true;
                    pv9Var.f.b("codecs prepared: video=" + pv9Var.n.getName() + ", audio=" + pv9Var.o.getName() + ", elapsedMs=" + ((System.nanoTime() - nanoTime) / 1000000));
                    surface = pv9Var.q;
                } catch (IOException | RuntimeException e) {
                    pv9Var.n();
                    throw e;
                }
            }
        }
        Surface surface3 = surface;
        Size size = this.q;
        Surface surface4 = this.s;
        boolean z = this.m0;
        short s2 = this.e;
        int i2 = this.r;
        boolean D = D(this.p);
        boolean z2 = this.i;
        qv9 qv9Var2 = this.j;
        pv9 pv9Var2 = this.w;
        dk9 dk9Var3 = this.k;
        Objects.requireNonNull(dk9Var3);
        vv9 vv9Var = new vv9(size, surface3, surface4, z, s2, i2, D, z2, qv9Var2, pv9Var2, new dv9(dk9Var3, (byte) 2));
        this.v = vv9Var;
        vv9Var.u0 = new bv9(this, (byte) 5);
        int x = x();
        this.D0 = x;
        vv9 vv9Var2 = this.v;
        vv9Var2.s0 = x;
        Handler handler = vv9Var2.u;
        if (vv9Var2.r0 && handler != null) {
            handler.post(new xh7((Object) vv9Var2, x, (byte) 19));
        }
        vv9 vv9Var3 = this.v;
        if (!vv9Var3.r0) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            HandlerThread handlerThread = new HandlerThread("RoundVideoGlProcessor");
            vv9Var3.t = handlerThread;
            handlerThread.start();
            vv9Var3.q0 = System.nanoTime();
            qv9 qv9Var3 = vv9Var3.i;
            StringBuilder sb = new StringBuilder("GL processor start requested: input=");
            sb.append(vv9Var3.a);
            sb.append(", crop=");
            sb.append(vv9Var3.j);
            sb.append(", output=");
            sb.append((int) vv9Var3.g);
            sb.append("x");
            sb.append((int) vv9Var3.g);
            sb.append(", filter=");
            sb.append(vv9Var3.j == vv9Var3.g ? "NEAREST" : "LINEAR");
            sb.append(", composition=");
            sb.append(vv9Var3.h);
            sb.append(", dualInput=");
            sb.append(vv9Var3.f);
            sb.append(", glPreview=");
            sb.append(vv9Var3.e != null);
            qv9Var3.b(sb.toString());
            Handler handler2 = new Handler(vv9Var3.t.getLooper());
            vv9Var3.u = handler2;
            handler2.post(new hj9(vv9Var3, countDownLatch, (byte) 26));
            try {
                countDownLatch.await();
                if (vv9Var3.x0 != null) {
                    RuntimeException runtimeException = vv9Var3.x0;
                    vv9Var3.x0 = null;
                    vv9Var3.l();
                    throw runtimeException;
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                vv9Var3.l();
                hu3.e("GL initialization was interrupted", e2);
                return;
            }
        }
        this.t = vv9Var3.w;
        if (!this.m0) {
            this.u = null;
            return;
        }
        yw9 yw9Var = this.G;
        yw9 yw9Var2 = yw9.a;
        jv9 jv9Var = (yw9Var == yw9Var2 ? yw9.b : yw9Var2) == yw9Var2 ? this.i0 : this.j0;
        if (jv9Var == null) {
            bqb.d("Secondary camera selection is unavailable");
            return;
        }
        vv9 vv9Var4 = this.v;
        Size size2 = jv9Var.d;
        int i3 = jv9Var.e;
        boolean D2 = D(jv9Var.c);
        Handler handler3 = vv9Var4.u;
        if (vv9Var4.r0 && vv9Var4.f && handler3 != null) {
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
            handler3.post(new tv9(vv9Var4, size2, i3, D2, runtimeExceptionArr, countDownLatch2, (byte) 0));
            try {
                countDownLatch2.await();
                RuntimeException runtimeException2 = runtimeExceptionArr[0];
                if (runtimeException2 != null) {
                    throw runtimeException2;
                }
            } catch (InterruptedException e3) {
                Thread.currentThread().interrupt();
                hu3.e("Secondary input update was interrupted", e3);
                return;
            }
        }
        vv9 vv9Var5 = this.v;
        if (!vv9Var5.f || (surface2 = vv9Var5.y) == null) {
            bqb.d("Secondary GL camera surface is unavailable");
        } else {
            this.u = surface2;
        }
    }

    public final void u() {
        try {
            t();
        } catch (IOException | RuntimeException e) {
            if (!this.m0) {
                throw e;
            }
            this.j.b("camera dual-active fallback: reason=GL pipeline initialization failed, error=" + e);
            vv9 vv9Var = this.v;
            if (vv9Var != null) {
                vv9Var.l();
                this.v = null;
            }
            pv9 pv9Var = this.w;
            if (pv9Var != null) {
                pv9Var.u();
                this.w = null;
            }
            this.t = null;
            this.u = null;
            this.m0 = false;
            this.k0 = false;
            this.l0 = true;
            t();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CaptureRequest.Builder v(CameraDevice cameraDevice, Surface surface, jv9 jv9Var, boolean z, boolean z2) {
        CameraCharacteristics cameraCharacteristics;
        CameraCharacteristics.Key key;
        Range range;
        CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(3);
        createCaptureRequest.addTarget(surface);
        createCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
        createCaptureRequest.set(CaptureRequest.CONTROL_CAPTURE_INTENT, 3);
        CameraCharacteristics cameraCharacteristics2 = jv9Var.c;
        if (p(cameraCharacteristics2 == null ? null : (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES), 3)) {
            createCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 3);
        }
        Range range2 = jv9Var.h;
        if (range2 != null) {
            createCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range2);
            if (z2) {
                this.j.b("capture FPS range selected: " + jv9Var.h + ", cameraId=" + jv9Var.a + ", active=" + z);
            }
        }
        if (z) {
            float A = this.m0 ? 1.0f : bh4.A(this.N, 1.0f, this.M, 1.0f);
            if (Build.VERSION.SDK_INT >= 30) {
                CameraCharacteristics cameraCharacteristics3 = this.p;
                if (cameraCharacteristics3 == null) {
                    range = null;
                } else {
                    key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
                    range = (Range) cameraCharacteristics3.get(key);
                }
                if (range != null) {
                    createCaptureRequest.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(Math.max(((Float) range.getLower()).floatValue(), Math.min(((Float) range.getUpper()).floatValue(), A))));
                    boolean z3 = !this.O && F();
                    cameraCharacteristics = this.p;
                    if (p(cameraCharacteristics != null ? (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES) : null, 1)) {
                        createCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
                    }
                    CaptureRequest.Key key2 = CaptureRequest.FLASH_MODE;
                    createCaptureRequest.set(key2, Integer.valueOf(z3 ? 2 : 0));
                    if (this.P) {
                        this.j.b("torch request configured: requested=" + this.O + ", applied=" + z3 + ", aeMode=" + createCaptureRequest.get(CaptureRequest.CONTROL_AE_MODE) + ", flashMode=" + createCaptureRequest.get(key2) + ", cameraId=" + this.o);
                    }
                }
            }
            CameraCharacteristics cameraCharacteristics4 = this.p;
            Rect rect = cameraCharacteristics4 == null ? null : (Rect) cameraCharacteristics4.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            if (rect != null) {
                int max = Math.max(1, Math.round(rect.width() / A));
                int max2 = Math.max(1, Math.round(rect.height() / A));
                int centerX = rect.centerX() - (max / 2);
                int centerY = rect.centerY() - (max2 / 2);
                this.l.set(centerX, centerY, max + centerX, max2 + centerY);
                createCaptureRequest.set(CaptureRequest.SCALER_CROP_REGION, this.l);
            }
            if (this.O) {
            }
            cameraCharacteristics = this.p;
            if (p(cameraCharacteristics != null ? (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES) : null, 1)) {
            }
            CaptureRequest.Key key22 = CaptureRequest.FLASH_MODE;
            createCaptureRequest.set(key22, Integer.valueOf(z3 ? 2 : 0));
            if (this.P) {
            }
        } else {
            if (p((int[]) jv9Var.c.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES), 1)) {
                createCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
            }
            createCaptureRequest.set(CaptureRequest.FLASH_MODE, 0);
        }
        int i = this.S + 1;
        this.S = i;
        createCaptureRequest.setTag(Integer.valueOf(i));
        if (this.P) {
            this.T = this.S;
        }
        return createCaptureRequest;
    }

    public final void w(String str, Exception exc, int i) {
        String str2;
        this.l0 = true;
        this.k0 = false;
        this.m0 = false;
        StringBuilder l = k10.l("camera dual-active disabled: reason=", str);
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        l.append(str2);
        this.j.b(l.toString());
        n();
        CameraDevice cameraDevice = this.q0;
        this.q0 = null;
        this.r0 = null;
        this.x0 = null;
        if (cameraDevice != null && cameraDevice != this.y) {
            m(cameraDevice, i);
        } else if (i == 5) {
            a();
        }
    }

    public final int x() {
        Display display = this.c.getDisplay();
        if (display == null) {
            return 0;
        }
        int rotation = display.getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return dv7.J2;
        }
        if (rotation != 3) {
            return 0;
        }
        return dv7.s4;
    }

    public final void z(String str, Exception exc, boolean z) {
        String str2;
        if (this.m0) {
            StringBuilder sb = new StringBuilder("camera dual-active fallback: reason=");
            sb.append(str);
            sb.append(", keepActive=");
            sb.append(z);
            if (exc == null) {
                str2 = "";
            } else {
                str2 = ", error=" + exc;
            }
            sb.append(str2);
            this.j.b(sb.toString());
            boolean z2 = false;
            this.m0 = false;
            this.k0 = false;
            this.l0 = true;
            this.n0 = false;
            this.o0 = false;
            if (!z || this.z == null) {
                j("DUAL_ACTIVE ".concat(str), exc);
                return;
            }
            n();
            CameraDevice cameraDevice = this.q0;
            this.q0 = null;
            this.r0 = null;
            if (this.V && this.s0 != null) {
                z2 = true;
            }
            if (cameraDevice != null) {
                m(cameraDevice, z2 ? 4 : 1);
            } else if (z2) {
                q();
            }
        }
    }
}
