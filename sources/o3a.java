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
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class o3a {
    public CameraCaptureSession A;
    public HandlerThread A0;
    public final k3a A1;
    public CaptureRequest.Builder B;
    public long B0;
    public boolean B1;
    public CaptureRequest.Builder C;
    public long C0;
    public k4a D;
    public long D0;
    public volatile k5a E;
    public int E0;
    public k5a F;
    public long F0;
    public k5a G;
    public long G0;
    public l5a H;
    public long H0;
    public m5a I;
    public long I0;
    public Range J;
    public long J0;
    public lq K;
    public long K0;
    public long L;
    public long L0;
    public volatile float M;
    public long M0;
    public long N0;
    public boolean O;
    public long O0;
    public boolean P;
    public double P0;
    public boolean Q;
    public long Q0;
    public int R;
    public long R0;
    public int S;
    public long S0;
    public int T;
    public long T0;
    public int U;
    public long U0;
    public volatile boolean V;
    public long V0;
    public boolean W;
    public long W0;
    public boolean X;
    public long X0;
    public volatile boolean Y;
    public long Y0;
    public volatile boolean Z;
    public long Z0;
    public final Context a;
    public volatile boolean a0;
    public long a1;
    public final CameraManager b;
    public boolean b0;
    public long b1;
    public final i26 c;
    public boolean c0;
    public long c1;
    public final p5a d;
    public boolean d0;
    public long d1;
    public final short e;
    public volatile boolean e0;
    public double e1;
    public final int f;
    public boolean f0;
    public long f1;
    public final l5a g;
    public boolean g0;
    public long g1;
    public final m5a h;
    public boolean h0;
    public long h1;
    public final boolean i;
    public byte i0;
    public long i1;
    public final r3a j;
    public m3a j0;
    public long j1;
    public final pf9 k;
    public m3a k0;
    public long k1;
    public boolean l0;
    public long l1;
    public HandlerThread m;
    public boolean m0;
    public final xm1 m1;
    public Handler n;
    public boolean n0;
    public final c3a n1;
    public String o;
    public boolean o0;
    public final c3a o1;
    public CameraCharacteristics p;
    public boolean p0;
    public u3a p1;
    public volatile Size q;
    public boolean q0;
    public t3a q1;
    public volatile int r;
    public CameraDevice r0;
    public volatile int r1;
    public Surface s;
    public m3a s0;
    public volatile float[] s1;
    public Surface t;
    public k5a t0;
    public volatile boolean t1;
    public Surface u;
    public final c3a u1;
    public g4a v;
    public final m36 v1;
    public q3a w;
    public volatile boolean w0;
    public final i3a w1;
    public q3a x;
    public n3a x0;
    public final i3a x1;
    public CameraDevice y;
    public n3a y0;
    public final j3a y1;
    public CameraCaptureSession z;
    public int z0;
    public final j3a z1;
    public final Rect l = new Rect();
    public float N = 1.0f;
    public final ArrayList u0 = new ArrayList();
    public final ArrayList v0 = new ArrayList();
    public int C1 = 1;

    public o3a(Context context, i26 i26Var, p5a p5aVar, int i, l5a l5aVar, m5a m5aVar, boolean z, r3a r3aVar, pf9 pf9Var) {
        byte b = 1;
        byte b2 = 9;
        xm1 xm1Var = new xm1(this, b2);
        this.m1 = xm1Var;
        this.n1 = new c3a(this, (byte) 7);
        this.o1 = new c3a(this, (byte) 8);
        this.u1 = new c3a(this, b2);
        this.v1 = new m36(this, (byte) 2);
        byte b3 = 0;
        this.w1 = new i3a(this, b3);
        this.x1 = new i3a(this, b);
        this.y1 = new j3a(this, b3);
        this.z1 = new j3a(this, b);
        this.A1 = new k3a(this);
        this.a = context.getApplicationContext();
        this.b = (CameraManager) context.getSystemService("camera");
        this.c = i26Var;
        this.d = p5aVar;
        this.e = p5aVar.a;
        this.f = i;
        this.g = l5aVar;
        this.h = m5aVar;
        this.i = z;
        this.j = r3aVar;
        this.k = pf9Var;
        i26Var.addOnLayoutChangeListener(xm1Var);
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
                if (((Integer) range4.getUpper()).intValue() == i && ((Integer) range4.getLower()).intValue() >= i2 && ((Integer) range4.getLower()).intValue() < i && (range3 == null || ((Integer) range4.getLower()).intValue() < ((Integer) range3.getLower()).intValue())) {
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
        return Boolean.TRUE.equals(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE));
    }

    public static boolean E(CameraCharacteristics cameraCharacteristics) {
        Integer num;
        return (cameraCharacteristics == null || (num = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE)) == null || num.intValue() != 1) ? false : true;
    }

    public static float U(CameraCharacteristics cameraCharacteristics) {
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect == null || rect.width() <= 0 || rect.height() <= 0) {
            return 1.3333334f;
        }
        return Math.max(rect.width(), rect.height()) / Math.min(rect.width(), rect.height());
    }

    public static float W(double d, long j, long j2) {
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

    public static lq h(Size[] sizeArr, float f, p5a p5aVar, l5a l5aVar) {
        short s;
        lq i;
        l5a l5aVar2;
        lq i2;
        l5a l5aVar3 = l5a.c;
        if (l5aVar == l5aVar3) {
            s = p5aVar.a;
        } else {
            s = 720;
            p5a p5aVar2 = p5a.b;
            l5a l5aVar4 = l5a.a;
            if (p5aVar == p5aVar2) {
                if (l5aVar == l5aVar4) {
                    s = 960;
                }
            } else if (l5aVar != l5aVar4) {
                s = 540;
            }
        }
        lq i3 = i(sizeArr, f, s, l5aVar);
        if (i3 != null) {
            return i3;
        }
        if (p5aVar == p5a.c && l5aVar == (l5aVar2 = l5a.b) && (i2 = i(sizeArr, f, 480, l5aVar2)) != null) {
            return i2;
        }
        short s2 = p5aVar.a;
        if (l5aVar != l5aVar3 && (i = i(sizeArr, f, s2, l5aVar3)) != null) {
            return i;
        }
        short s3 = p5aVar.a;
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
                wzb.b("Camera has no output at or below the bandwidth cap");
                return null;
            }
        }
        return new lq((Object) size, (Object) l5aVar3, Math.min(Math.min(size.getWidth(), size.getHeight()), 1088), (byte) 14);
    }

    public static lq i(Size[] sizeArr, float f, int i, l5a l5aVar) {
        lq lqVar = null;
        float f2 = 0.0f;
        for (Size size : sizeArr) {
            int z = ny6.z(i, 15, 100, i);
            int min = Math.min(1920, i << 1);
            int min2 = Math.min(size.getWidth(), size.getHeight());
            int max = Math.max(size.getWidth(), size.getHeight());
            if (min2 >= i && min2 <= z && max <= min) {
                float min3 = (Math.min(1.0f, f / (Math.max(size.getWidth(), size.getHeight()) / Math.min(size.getWidth(), size.getHeight()))) * i) / Math.min(size.getWidth(), size.getHeight());
                if (lqVar == null || min3 > f2 || (min3 == f2 && c(size) < c((Size) lqVar.c))) {
                    lqVar = new lq((Object) size, (Object) l5aVar, i, (byte) 14);
                    f2 = min3;
                }
            }
        }
        return lqVar;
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
        q3a q3aVar = this.w;
        if (q3aVar != null) {
            synchronized (q3aVar) {
                z = q3aVar.E;
            }
            if (z) {
                P(new IllegalStateException("Unable to apply 30 fps fallback after recording started: ".concat(str), exc));
                return;
            }
        }
        if (this.d0) {
            if (exc == null) {
                exc = new IllegalStateException("30 fps fallback session failed");
            }
            P(exc);
            return;
        }
        this.d0 = true;
        this.h0 = true;
        k();
        lq lqVar = this.K;
        if (lqVar == null) {
            P(new IllegalStateException("Regular camera fallback is unavailable", exc));
            return;
        }
        this.I = m5a.b;
        CameraCharacteristics cameraCharacteristics = this.p;
        this.J = B(cameraCharacteristics == null ? null : (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES), 30);
        this.q = (Size) lqVar.c;
        this.r = lqVar.b;
        this.H = (l5a) lqVar.d;
        this.j0 = null;
        this.k0 = null;
        w("frame-rate fallback changed stream configuration", exc, 1);
        g4a g4aVar = this.v;
        if (g4aVar != null) {
            g4aVar.B();
            this.v = null;
        }
        q3a q3aVar2 = this.w;
        if (q3aVar2 != null) {
            q3aVar2.w();
            this.w = null;
        }
        this.t = null;
        try {
            t();
            Q();
            r3a r3aVar = this.j;
            StringBuilder l = y40.l("60 fps fallback: reason=", str);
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
            r3aVar.b(l.toString());
            Handler handler = this.n;
            if (!this.V || handler == null) {
                return;
            }
            handler.post(new c3a(this, (byte) 2));
        } catch (Exception e) {
            P(e);
        }
    }

    public final void C(CameraDevice cameraDevice, String str, IllegalStateException illegalStateException) {
        String str2;
        int i = 1;
        if (cameraDevice == this.y) {
            k();
            this.y = null;
            l(cameraDevice, 1);
            if (illegalStateException == null) {
                illegalStateException = new IllegalStateException("Active camera ".concat(str));
            }
            O(illegalStateException);
            return;
        }
        if (cameraDevice == this.r0) {
            this.r0 = null;
        }
        if (!this.n0) {
            l(cameraDevice, 1);
            return;
        }
        r3a r3aVar = this.j;
        StringBuilder l = y40.l("camera dual-active fallback: reason=standby device ", str);
        if (illegalStateException == null) {
            str2 = "";
        } else {
            str2 = ", error=" + illegalStateException;
        }
        l.append(str2);
        r3aVar.b(l.toString());
        boolean z = false;
        this.n0 = false;
        this.l0 = false;
        this.m0 = true;
        this.s0 = null;
        n();
        boolean z2 = this.V && this.y != null && this.z == null && !this.W;
        if (this.W && this.t0 != null) {
            z = true;
        }
        if (z2) {
            i = 3;
        } else if (z) {
            i = 4;
        }
        l(cameraDevice, i);
    }

    public final boolean F(String str, String str2) {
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

    public final boolean G() {
        CameraCharacteristics cameraCharacteristics;
        return this.F == k5a.b && (cameraCharacteristics = this.p) != null && D(cameraCharacteristics);
    }

    public final void H(CameraDevice cameraDevice) {
        this.u0.remove(cameraDevice);
        this.v0.remove(cameraDevice);
        if (cameraDevice == this.y) {
            this.y = null;
        }
        if (cameraDevice == this.r0) {
            this.r0 = null;
        }
        r3a r3aVar = this.j;
        StringBuilder sb = new StringBuilder("camera device closed: id=");
        sb.append(cameraDevice.getId());
        sb.append(", owned=");
        sb.append(this.u0.size());
        sb.append(", closing=");
        sb.append(this.v0.size());
        sb.append(", afterClose=");
        int i = this.C1;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "APPLY_REQUEST" : "CONTINUE_SWITCH" : "RETRY_SESSION" : "REOPEN" : "NONE");
        sb.append(", closeElapsedMs=");
        sb.append(y(this.C0));
        r3aVar.b(sb.toString());
        if (this.v0.isEmpty()) {
            int i2 = this.C1;
            this.C1 = 1;
            if (!this.V || this.Z || i2 == 1) {
                return;
            }
            int F = wz8.F(i2);
            if (F == 1) {
                this.W = false;
                I();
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

    public final void I() {
        if (this.V && this.x0 == null && this.y == null) {
            if (ud.b(this.a, "android.permission.CAMERA") != 0) {
                P(new SecurityException("Camera permission is not granted"));
                return;
            }
            if (ud.b(this.a, "android.permission.RECORD_AUDIO") != 0) {
                P(new SecurityException("Audio recording permission is not granted"));
                return;
            }
            try {
                this.D0 = SystemClock.elapsedRealtimeNanos();
                T(this.E);
                long y = y(this.D0);
                if (this.y == null && this.w == null) {
                    L();
                }
                SurfaceTexture surfaceTexture = this.c.getSurfaceTexture();
                if (surfaceTexture != null) {
                    i26 i26Var = this.c;
                    int max = Math.max(1, Math.min(1080, Math.min(i26Var.getWidth(), i26Var.getHeight())));
                    surfaceTexture.setDefaultBufferSize(max, max);
                    if (this.s == null) {
                        this.s = new Surface(surfaceTexture);
                    }
                    boolean z = false;
                    if (this.w == null) {
                        u();
                    } else {
                        g4a g4aVar = this.v;
                        if (g4aVar != null) {
                            g4aVar.I(this.q, this.r, E(this.p));
                            Surface surface = null;
                            if (!this.n0 && this.q0) {
                                this.q0 = false;
                                g4a g4aVar2 = this.v;
                                Handler handler = g4aVar2.E;
                                if (g4aVar2.W0 && handler != null) {
                                    handler.post(new w37((Object) g4aVar2, z, (Object) surface, (byte) 21));
                                }
                            }
                            g4a g4aVar3 = this.v;
                            Surface surface2 = g4aVar3.G;
                            if (surface2 == null) {
                                throw new IllegalStateException("GL processor is not started");
                            }
                            this.t = surface2;
                            if (this.n0 && (!g4aVar3.p || (surface = g4aVar3.I) == null)) {
                                throw new IllegalStateException("Secondary GL camera surface is unavailable");
                            }
                            this.u = surface;
                        }
                    }
                    K();
                    this.G0 = SystemClock.elapsedRealtimeNanos();
                    this.j.b("camera open requested: id=" + this.o + ", recording=" + this.q + ", crop=" + this.r + ", selectionElapsedMs=" + y + ", dualActive=" + this.n0);
                    J(this.o, false);
                }
            } catch (Exception e) {
                P(e);
            }
        }
    }

    public final void J(String str, boolean z) {
        n3a n3aVar = new n3a(this, z ? this.x1 : this.w1, z);
        if (z) {
            this.y0 = n3aVar;
        } else {
            this.x0 = n3aVar;
        }
        try {
            this.b.openCamera(str, n3aVar, this.n);
        } catch (CameraAccessException | RuntimeException e) {
            n3aVar.c();
            if (z) {
                if (this.y0 == n3aVar) {
                    this.y0 = null;
                }
            } else if (this.x0 == n3aVar) {
                this.x0 = null;
            }
            throw e;
        }
    }

    public final void K() {
        if (this.n0 && !this.m0 && this.y0 == null && this.r0 == null) {
            k5a k5aVar = this.G;
            k5a k5aVar2 = k5a.a;
            m3a m3aVar = (k5aVar == k5aVar2 ? k5a.b : k5aVar2) == k5aVar2 ? this.j0 : this.k0;
            if (m3aVar != null) {
                try {
                    String str = m3aVar.a;
                    this.s0 = m3aVar;
                    this.B0 = SystemClock.elapsedRealtimeNanos();
                    this.j.b("warm camera open requested: id=" + str + ", facing=" + m3aVar.b);
                    J(str, true);
                } catch (Exception e) {
                    w("standby open request failed", e, 1);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L() {
        boolean z;
        String str;
        if (this.m0) {
            return;
        }
        if (this.l0) {
            this.n0 = true;
            return;
        }
        int i = Build.VERSION.SDK_INT;
        r3a r3aVar = this.j;
        if (i < 30) {
            this.m0 = true;
            r3aVar.b("camera dual-active capability: supported=false, reason=API<30");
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
                this.m0 = true;
                r3aVar.b("camera dual-active capability: supported=false, reason=Samsung Exynos");
                return;
            }
            m3a g = g();
            m5a m5aVar = g.g;
            String str3 = g.a;
            k5a k5aVar = g.b;
            k5a k5aVar2 = k5a.a;
            if (k5aVar == k5aVar2) {
                k5aVar2 = k5a.b;
            }
            try {
                try {
                    T(k5aVar2);
                    m3a g2 = g();
                    m5a m5aVar2 = g2.g;
                    String str4 = g2.a;
                    boolean F = F(str3, str4);
                    this.l0 = F;
                    if (!F && this.a.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent")) {
                        r3aVar.b("camera dual-active pair not advertised, trying: concurrentSets=" + this.b.getConcurrentCameraIds());
                        this.l0 = true;
                    }
                    if (this.l0 && (m5aVar != m5aVar2 || m5aVar == m5a.c)) {
                        this.l0 = false;
                        r3aVar.b("camera dual-active capability rejected: incompatible frame rate, first=" + g.d + "/" + g.e + ", second=" + g2.d + "/" + g2.e + ", firstFps=" + ((int) m5aVar.a) + ", secondFps=" + ((int) m5aVar2.a));
                    }
                    boolean z2 = this.l0;
                    if (!z2) {
                        this.m0 = true;
                    }
                    this.n0 = z2;
                    StringBuilder sb = new StringBuilder("camera dual-active capability: supported=");
                    sb.append(this.l0);
                    sb.append(", pair=");
                    sb.append(str3);
                    sb.append("+");
                    sb.append(str4);
                    sb.append(this.l0 ? "" : ", reason=pair not advertised");
                    r3aVar.b(sb.toString());
                } catch (Exception e) {
                    this.m0 = true;
                    r3aVar.b("camera dual-active capability unavailable: " + e);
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

    public final void M() {
        this.w0 = true;
        this.V = false;
        this.c.setSurfaceTextureListener(null);
        this.c.removeOnLayoutChangeListener(this.m1);
        Handler handler = this.n;
        HandlerThread handlerThread = this.m;
        this.n = null;
        this.m = null;
        if (handler == null || handlerThread == null) {
            return;
        }
        handler.post(new ay9(this, handlerThread, (byte) 8));
    }

    public final ArrayList N() {
        f();
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.o1);
        }
        this.W = false;
        this.C1 = 1;
        this.x0 = null;
        this.y0 = null;
        this.a0 = false;
        this.X = false;
        this.Y = false;
        this.B = null;
        this.Q = false;
        this.t0 = null;
        k();
        n();
        this.y = null;
        this.r0 = null;
        this.s0 = null;
        ArrayList arrayList = new ArrayList(this.u0);
        g4a g4aVar = this.v;
        if (g4aVar != null) {
            g4aVar.B();
            this.v = null;
        }
        Surface surface = this.s;
        if (surface != null) {
            surface.release();
            this.s = null;
        }
        this.t = null;
        this.u = null;
        this.n0 = false;
        this.o0 = false;
        this.p0 = false;
        this.q0 = false;
        return arrayList;
    }

    public final void O(IllegalStateException illegalStateException) {
        boolean z;
        q3a q3aVar = this.w;
        if (q3aVar != null) {
            synchronized (q3aVar) {
                z = q3aVar.E;
            }
            if (z) {
                this.j.a("camera lost while recording", illegalStateException);
                pf9 pf9Var = this.k;
                ((r5a) pf9Var.b).i.post(new g5a(pf9Var, illegalStateException, (byte) 1));
                return;
            }
        }
        P(illegalStateException);
    }

    public final void P(Exception exc) {
        this.j.a("camera error", exc);
        pf9 pf9Var = this.k;
        ((r5a) pf9Var.b).i.post(new g5a(pf9Var, exc, (byte) 0));
    }

    public final void Q() {
        this.Y0 = 0L;
        this.Z0 = 0L;
        this.a1 = 0L;
        this.b1 = 0L;
        this.c1 = 0L;
        this.d1 = 0L;
        this.e1 = 0.0d;
        this.f1 = 0L;
        this.g1 = 0L;
        this.h1 = 0L;
        this.i1 = 0L;
        this.j1 = 0L;
        this.k1 = 0L;
        this.l1 = 0L;
    }

    public final void R() {
        this.B1 = false;
        this.J0 = 0L;
        this.K0 = 0L;
        this.L0 = 0L;
        this.M0 = 0L;
        this.N0 = 0L;
        this.O0 = 0L;
        this.P0 = 0.0d;
        this.Q0 = 0L;
        this.R0 = 0L;
        this.S0 = 0L;
        this.T0 = 0L;
        this.U0 = 0L;
        this.V0 = 0L;
        this.W0 = 0L;
        this.X0 = 0L;
    }

    public final e29 S(String str, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap, Size[] sizeArr, lq lqVar) {
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        r3a r3aVar = this.j;
        m5a m5aVar = this.h;
        m5a m5aVar2 = m5a.b;
        if (m5aVar == m5aVar2 || this.h0) {
            Range B = B(rangeArr, 30);
            StringBuilder p = wz8.p("fps selection: id=", str, ", requested=");
            p.append((int) m5aVar.a);
            p.append(", mode=REGULAR, range=");
            p.append(B);
            p.append(this.h0 ? ", reason=session-wide fallback" : "");
            r3aVar.b(p.toString());
            return new e29(m5aVar2, B, lqVar, false, (byte) 6);
        }
        byte b = m5aVar.a;
        Range B2 = B(rangeArr, b);
        if (B2 != null) {
            ArrayList arrayList = new ArrayList(sizeArr.length);
            int length = sizeArr.length;
            int i = 0;
            while (i < length) {
                Size size = sizeArr[i];
                int i2 = i;
                long outputMinFrameDuration = streamConfigurationMap.getOutputMinFrameDuration(SurfaceTexture.class, size);
                if (outputMinFrameDuration <= 0 || outputMinFrameDuration <= 1000000000 / b) {
                    arrayList.add(size);
                }
                i = i2 + 1;
            }
            Size[] sizeArr2 = (Size[]) arrayList.toArray(new Size[0]);
            try {
                lq h = h(sizeArr2, U(cameraCharacteristics), this.d, this.g);
                r3aVar.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", mode=REGULAR, range=" + B2 + ", compatibleSizes=" + Arrays.toString(sizeArr2));
                return new e29(m5a.c, B2, h, false, (byte) 6);
            } catch (RuntimeException unused) {
                r3aVar.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: no compatible output pair, compatibleSizes=" + Arrays.toString(sizeArr2));
            }
        } else {
            r3aVar.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: advertisedRanges=" + Arrays.toString(rangeArr));
        }
        Range B3 = B(rangeArr, 30);
        r3aVar.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", fallback=30, range=" + B3);
        return new e29(m5aVar2, B3, lqVar, false, (byte) 6);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:44|45|46|(10:47|48|49|50|51|52|53|54|55|56)|(2:(1:85)(1:63)|(7:65|66|67|(4:(1:(1:79)(1:77))|80|81|39)|37|38|39))|86|66|67|(1:69)|(0)|80|81|39) */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01ca, code lost:
    
        if ((r31 == r8 && D(r4) && !D((android.hardware.camera2.CameraCharacteristics) r14.c)) != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01d0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T(k5a k5aVar) {
        float floatValue;
        String str;
        m3a g;
        CameraCharacteristics.Key key;
        int i;
        k5a k5aVar2;
        int i2;
        int i3;
        String[] strArr;
        pp2 pp2Var;
        pp2 pp2Var2;
        pp2 pp2Var3;
        e29 S;
        pp2 pp2Var4;
        m5a m5aVar;
        k5a k5aVar3 = k5a.b;
        k5a k5aVar4 = k5a.a;
        m3a m3aVar = k5aVar == k5aVar4 ? this.j0 : this.k0;
        if (m3aVar != null) {
            b(m3aVar);
            this.j.b("camera outputs restored from cache: id=" + m3aVar.a + ", facing=" + k5aVar + ", recording=" + m3aVar.d + ", fps=" + ((int) m3aVar.g.a));
            return;
        }
        if (!this.g0) {
            this.g0 = true;
            if (this.h == m5a.c) {
                boolean a0 = a0(k5aVar4);
                boolean a02 = a0(k5aVar3);
                this.h0 = (a0 && a02) ? false : true;
                r3a r3aVar = this.j;
                StringBuilder sb = new StringBuilder("60 fps session capability: front=");
                sb.append(a0);
                sb.append(", back=");
                sb.append(a02);
                sb.append(", selected=");
                sb.append(this.h0 ? 30 : 60);
                r3aVar.b(sb.toString());
            }
        }
        int i4 = k5aVar == k5aVar4 ? 0 : 1;
        String[] cameraIdList = this.b.getCameraIdList();
        int length = cameraIdList.length;
        pp2 pp2Var5 = null;
        pp2 pp2Var6 = null;
        int i5 = 0;
        while (i5 < length) {
            String[] strArr2 = cameraIdList;
            String str2 = strArr2[i5];
            int i6 = length;
            CameraCharacteristics cameraCharacteristics = this.b.getCameraCharacteristics(str2);
            pp2 pp2Var7 = pp2Var5;
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num == null || num.intValue() != i4) {
                i = i4;
                k5aVar2 = k5aVar4;
                i2 = i5;
            } else {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                i2 = i5;
                if (streamConfigurationMap == null) {
                    this.j.b("camera candidate rejected: id=" + str2 + ", reason=no stream map");
                    i = i4;
                    k5aVar2 = k5aVar4;
                } else {
                    int i7 = i4;
                    String str3 = str2;
                    Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
                    if (outputSizes == null || outputSizes.length == 0) {
                        k5aVar2 = k5aVar4;
                        strArr = strArr2;
                        i3 = i6;
                        pp2Var = pp2Var7;
                        i = i7;
                        pp2Var2 = pp2Var6;
                        this.j.b("camera candidate rejected: id=" + str3 + ", reason=no SurfaceTexture outputs");
                        pp2Var6 = pp2Var2;
                        pp2Var5 = pp2Var;
                        i5 = i2 + 1;
                        k5aVar4 = k5aVar2;
                        i4 = i;
                        cameraIdList = strArr;
                        length = i3;
                    } else {
                        try {
                            try {
                                lq h = h(outputSizes, U(cameraCharacteristics), this.d, this.g);
                                k5aVar2 = k5aVar4;
                                strArr = strArr2;
                                i3 = i6;
                                pp2Var = pp2Var7;
                                i = i7;
                                pp2Var3 = pp2Var6;
                                str3 = str3;
                                try {
                                    S = S(str3, cameraCharacteristics, streamConfigurationMap, outputSizes, h);
                                } catch (RuntimeException e) {
                                    e = e;
                                }
                                try {
                                    pp2Var4 = new pp2(str3, cameraCharacteristics, outputSizes, h, S, (byte) 13);
                                    this.j.b("camera candidate accepted: id=" + str3 + ", facing=" + k5aVar + ", flashAvailable=" + D(cameraCharacteristics) + ", fps=" + ((int) ((m5a) S.b).a) + ", recording=" + ((Size) ((lq) S.d).c) + ", crop=" + ((lq) S.d).b);
                                } catch (RuntimeException e2) {
                                    e = e2;
                                    str3 = str3;
                                    pp2Var6 = pp2Var3;
                                    this.j.b("camera candidate rejected: id=" + str3 + ", reason=" + e);
                                    pp2Var5 = pp2Var;
                                    i5 = i2 + 1;
                                    k5aVar4 = k5aVar2;
                                    i4 = i;
                                    cameraIdList = strArr;
                                    length = i3;
                                }
                            } catch (RuntimeException e3) {
                                e = e3;
                                k5aVar2 = k5aVar4;
                                strArr = strArr2;
                                i3 = i6;
                                pp2Var = pp2Var7;
                                i = i7;
                                str3 = str3;
                            }
                        } catch (RuntimeException e4) {
                            e = e4;
                            k5aVar2 = k5aVar4;
                            strArr = strArr2;
                            i3 = i6;
                            pp2Var = pp2Var7;
                            i = i7;
                        }
                        if (pp2Var3 != null) {
                            if (!(k5aVar == k5aVar3 && D(cameraCharacteristics) && !D((CameraCharacteristics) pp2Var3.c))) {
                                pp2Var6 = pp2Var3;
                                m5aVar = this.h;
                                if (m5aVar != m5a.b || ((m5a) S.b) == m5aVar) {
                                    if (pp2Var != null) {
                                    }
                                    pp2Var5 = pp2Var4;
                                    i5 = i2 + 1;
                                    k5aVar4 = k5aVar2;
                                    i4 = i;
                                    cameraIdList = strArr;
                                    length = i3;
                                }
                                pp2Var5 = pp2Var;
                                i5 = i2 + 1;
                                k5aVar4 = k5aVar2;
                                i4 = i;
                                cameraIdList = strArr;
                                length = i3;
                            }
                        }
                        pp2Var6 = pp2Var4;
                        m5aVar = this.h;
                        if (m5aVar != m5a.b) {
                        }
                        if (pp2Var != null) {
                        }
                        pp2Var5 = pp2Var4;
                        i5 = i2 + 1;
                        k5aVar4 = k5aVar2;
                        i4 = i;
                        cameraIdList = strArr;
                        length = i3;
                    }
                }
            }
            strArr = strArr2;
            i3 = i6;
            pp2Var = pp2Var7;
            pp2Var2 = pp2Var6;
            pp2Var6 = pp2Var2;
            pp2Var5 = pp2Var;
            i5 = i2 + 1;
            k5aVar4 = k5aVar2;
            i4 = i;
            cameraIdList = strArr;
            length = i3;
        }
        pp2 pp2Var8 = pp2Var5;
        k5a k5aVar5 = k5aVar4;
        pp2 pp2Var9 = pp2Var8 == null ? pp2Var6 : pp2Var8;
        if (pp2Var9 == null) {
            wzb.b("Requested camera is not available");
            return;
        }
        String str4 = (String) pp2Var9.b;
        CameraCharacteristics cameraCharacteristics2 = (CameraCharacteristics) pp2Var9.c;
        Size[] sizeArr = (Size[]) pp2Var9.d;
        lq lqVar = (lq) pp2Var9.e;
        e29 e29Var = (e29) pp2Var9.f;
        lq lqVar2 = (lq) e29Var.d;
        this.o = str4;
        this.G = k5aVar;
        this.p = cameraCharacteristics2;
        this.I = (m5a) e29Var.b;
        this.J = (Range) e29Var.c;
        this.d0 = false;
        this.K = lqVar;
        Q();
        this.q = (Size) lqVar2.c;
        this.r = lqVar2.b;
        this.H = (l5a) lqVar2.d;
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
        r3a r3aVar2 = this.j;
        StringBuilder sb2 = new StringBuilder("camera outputs selected: output=");
        sb2.append((int) this.e);
        sb2.append("x");
        sb2.append((int) this.e);
        sb2.append(", displayRotation=");
        sb2.append(x());
        sb2.append(", cameraMode=");
        sb2.append(this.H);
        if (this.H != this.g) {
            str = " (fallback from " + this.g + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", crop=");
        sb2.append(this.r);
        sb2.append(", recording=");
        sb2.append(this.q);
        sb2.append(", sensorAspect=");
        sb2.append(U(cameraCharacteristics2));
        sb2.append(", recordingMinFrameDurationNs=");
        sb2.append(j);
        sb2.append(", fps=");
        sb2.append((int) this.I.a);
        sb2.append(", fpsRange=");
        sb2.append(this.J);
        sb2.append(", timestampSource=");
        sb2.append(E(this.p) ? "REALTIME" : "UNKNOWN");
        sb2.append(this.I != this.h ? cyb.h(new StringBuilder(" (fallback from "), this.h.a, ")") : "");
        r3aVar2.b(sb2.toString());
        if (k5aVar == k5aVar5) {
            if (!this.b0) {
                this.b0 = true;
                Integer num2 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                Integer num3 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_ORIENTATION);
                Range[] rangeArr = (Range[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                int[] iArr = (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
                Boolean bool = (Boolean) cameraCharacteristics2.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                Rect rect = (Rect) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
                r3a r3aVar3 = this.j;
                StringBuilder sb3 = new StringBuilder("camera capabilities: id=");
                sb3.append(str4);
                sb3.append(", facing=");
                sb3.append(k5aVar);
                sb3.append(", hardwareLevel=");
                sb3.append(num2 != null ? "unknown" : num2.intValue() == 2 ? "LEGACY" : num2.intValue() == 0 ? "LIMITED" : num2.intValue() == 1 ? "FULL" : num2.intValue() == 3 ? "LEVEL_3" : (Build.VERSION.SDK_INT < 28 || num2.intValue() != 4) ? String.valueOf(num2) : "EXTERNAL");
                sb3.append(", sensorOrientation=");
                sb3.append(num3);
                sb3.append(", activeArray=");
                sb3.append(rect);
                sb3.append(", flashAvailable=");
                sb3.append(bool);
                sb3.append(", aeModes=");
                sb3.append(Arrays.toString(iArr));
                sb3.append(", fpsRanges=");
                sb3.append(Arrays.toString(rangeArr));
                sb3.append(", outputSizes=");
                sb3.append(Arrays.toString(sizeArr));
                r3aVar3.b(sb3.toString());
            }
            g = g();
            if (g.b != k5aVar5) {
                this.j0 = g;
                return;
            } else {
                this.k0 = g;
                return;
            }
        }
        if (!this.c0) {
            this.c0 = true;
            Integer num22 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            Integer num32 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_ORIENTATION);
            Range[] rangeArr2 = (Range[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            int[] iArr2 = (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
            Boolean bool2 = (Boolean) cameraCharacteristics2.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
            Rect rect2 = (Rect) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            r3a r3aVar32 = this.j;
            StringBuilder sb32 = new StringBuilder("camera capabilities: id=");
            sb32.append(str4);
            sb32.append(", facing=");
            sb32.append(k5aVar);
            sb32.append(", hardwareLevel=");
            sb32.append(num22 != null ? "unknown" : num22.intValue() == 2 ? "LEGACY" : num22.intValue() == 0 ? "LIMITED" : num22.intValue() == 1 ? "FULL" : num22.intValue() == 3 ? "LEVEL_3" : (Build.VERSION.SDK_INT < 28 || num22.intValue() != 4) ? String.valueOf(num22) : "EXTERNAL");
            sb32.append(", sensorOrientation=");
            sb32.append(num32);
            sb32.append(", activeArray=");
            sb32.append(rect2);
            sb32.append(", flashAvailable=");
            sb32.append(bool2);
            sb32.append(", aeModes=");
            sb32.append(Arrays.toString(iArr2));
            sb32.append(", fpsRanges=");
            sb32.append(Arrays.toString(rangeArr2));
            sb32.append(", outputSizes=");
            sb32.append(Arrays.toString(sizeArr));
            r3aVar32.b(sb32.toString());
        }
        g = g();
        if (g.b != k5aVar5) {
        }
    }

    public final boolean V(float f) {
        this.M = Math.max(0.0f, Math.min(1.0f, f));
        Handler handler = this.n;
        if (!this.V || handler == null) {
            return false;
        }
        handler.removeCallbacks(this.u1);
        handler.post(this.u1);
        return true;
    }

    public final void X() {
        q3a q3aVar;
        boolean z;
        if (!this.V || this.z == null || (q3aVar = this.w) == null) {
            return;
        }
        synchronized (q3aVar) {
            z = q3aVar.E;
        }
        if (z) {
            return;
        }
        try {
            q3a q3aVar2 = this.w;
            this.x = q3aVar2;
            Handler handler = this.n;
            if (handler != null) {
                handler.removeCallbacks(this.n1);
                handler.postDelayed(this.n1, 3000L);
            }
            q3aVar2.v(new h3a(this, q3aVar2, (byte) 0), new h3a(this, q3aVar2, (byte) 1));
            this.j.b("first camera frame received; audio startup requested: segmentElapsedMs=" + y(this.F0));
        } catch (RuntimeException e) {
            f();
            P(e);
        }
    }

    public final void Y(k4a k4aVar, long j, k5a k5aVar) {
        if (this.w0) {
            this.j.b("camera segment start ignored: controller released");
            return;
        }
        if (this.m == null) {
            HandlerThread handlerThread = new HandlerThread("RoundVideoCamera2");
            this.m = handlerThread;
            handlerThread.start();
            this.n = new Handler(this.m.getLooper());
        }
        this.D = k4aVar;
        this.L = j;
        this.E = k5aVar;
        byte b = 1;
        this.V = true;
        this.Z = false;
        this.d0 = false;
        this.e0 = false;
        this.f0 = false;
        this.x = null;
        this.a0 = true;
        this.F0 = SystemClock.elapsedRealtimeNanos();
        R();
        Q();
        this.j.b("camera segment start: facing=" + k5aVar + ", timelineOffsetUs=" + j + ", textureAvailable=" + this.c.isAvailable());
        this.c.setSurfaceTextureListener(this.v1);
        Handler handler = this.n;
        if (this.V && handler != null && this.c.isAvailable()) {
            handler.post(new c3a(this, b));
        }
    }

    public final boolean Z() {
        Handler handler = this.n;
        byte b = 0;
        if (!this.V || this.Z || handler == null) {
            return false;
        }
        this.Z = true;
        this.a0 = false;
        this.j.b("camera segment stop requested");
        handler.post(new c3a(this, b));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        CameraDevice cameraDevice;
        CameraCaptureSession cameraCaptureSession = this.z;
        if (!this.V || cameraCaptureSession == null || (cameraDevice = this.y) == null) {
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
                            cameraCaptureSession2.setRepeatingRequest(v.build(), this.A1, this.n);
                            return;
                        }
                        return;
                    }
                } catch (CameraAccessException e) {
                    e = e;
                    Exception exc = e;
                    if (!this.n0) {
                        z("active repeating request failed", exc, false);
                        return;
                    } else if (this.I == m5a.c) {
                        A("60 fps updated request rejected", exc);
                        return;
                    } else {
                        P(exc);
                        return;
                    }
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    Exception exc2 = e;
                    if (!this.n0) {
                    }
                } catch (IllegalStateException e3) {
                    e = e3;
                    IllegalStateException illegalStateException = e;
                    if (this.n0) {
                        z("active repeating request rejected", illegalStateException, false);
                        return;
                    }
                    if (!this.V || this.Z || cameraCaptureSession != this.z) {
                        this.j.b("stale repeating request rejection ignored: " + illegalStateException.getMessage());
                        return;
                    }
                    this.j.b("repeating request rejected by closed camera; reopening device: " + illegalStateException.getMessage());
                    k();
                    CameraDevice cameraDevice2 = this.y;
                    this.y = null;
                    if (cameraDevice2 == null) {
                        I();
                        return;
                    } else {
                        this.C0 = SystemClock.elapsedRealtimeNanos();
                        l(cameraDevice2, 2);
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

    public final boolean a0(k5a k5aVar) {
        o3a o3aVar;
        StreamConfigurationMap streamConfigurationMap;
        Size[] outputSizes;
        int i = k5aVar == k5a.a ? 0 : 1;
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
                    o3aVar = this;
                    try {
                    } catch (RuntimeException unused) {
                        continue;
                    }
                } catch (RuntimeException unused2) {
                }
                if (((m5a) o3aVar.S(str, cameraCharacteristics, streamConfigurationMap, outputSizes, h(outputSizes, U(cameraCharacteristics), this.d, this.g)).b) == m5a.c) {
                    return true;
                }
                i2++;
                this = o3aVar;
            }
            o3aVar = this;
            i2++;
            this = o3aVar;
        }
        return false;
    }

    public final void b(m3a m3aVar) {
        this.o = m3aVar.a;
        this.G = m3aVar.b;
        this.p = m3aVar.c;
        this.q = m3aVar.d;
        this.r = m3aVar.e;
        this.H = m3aVar.f;
        this.I = m3aVar.g;
        this.J = m3aVar.h;
        this.K = m3aVar.i;
        this.N = m3aVar.j;
        this.d0 = false;
        Q();
    }

    public final void b0(k5a k5aVar) {
        if (!this.V || this.W || k5aVar == this.F) {
            return;
        }
        this.W = true;
        this.X = true;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.M = 0.0f;
        pf9 pf9Var = this.k;
        ((r5a) pf9Var.b).i.post(new ay9(pf9Var, k5aVar, (byte) 12));
        this.I0 = SystemClock.elapsedRealtimeNanos();
        this.j.b("camera device switch started: from=" + this.F + ", to=" + k5aVar);
        if (c0(k5aVar)) {
            return;
        }
        if (this.n0) {
            this.t0 = k5aVar;
            this.j.b("camera switch path: waiting for DUAL_ACTIVE standby session");
            return;
        }
        g4a g4aVar = this.v;
        if (g4aVar != null) {
            k5a k5aVar2 = this.F;
            Handler handler = g4aVar.E;
            if (g4aVar.W0 && handler != null) {
                handler.post(new y49((Object) g4aVar, (Object) k5aVar2, (Object) k5aVar, (Object) handler, (byte) 14));
            }
        }
        q();
    }

    public final boolean c0(k5a k5aVar) {
        CameraDevice cameraDevice;
        CameraDevice cameraDevice2;
        CameraCaptureSession cameraCaptureSession;
        CameraCaptureSession cameraCaptureSession2;
        m3a m3aVar;
        o3a o3aVar;
        Exception exc;
        CaptureRequest.Builder v;
        if (!this.n0 || !this.o0 || !this.p0 || (cameraDevice = this.y) == null || (cameraDevice2 = this.r0) == null || (cameraCaptureSession = this.z) == null || (cameraCaptureSession2 = this.A) == null || (m3aVar = this.s0) == null || m3aVar.b != k5aVar || this.v == null) {
            return false;
        }
        this.y = cameraDevice2;
        this.r0 = cameraDevice;
        this.z = cameraCaptureSession2;
        this.A = cameraCaptureSession;
        CaptureRequest.Builder builder = this.B;
        this.B = this.C;
        this.C = builder;
        Surface surface = this.t;
        this.t = this.u;
        this.u = surface;
        this.s0 = this.F == k5a.a ? this.j0 : this.k0;
        b(m3aVar);
        this.F = k5aVar;
        boolean z = true;
        try {
            try {
                v = v(this.y, this.t, m3aVar, true, false);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                e = e;
                o3aVar = this;
            }
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            o3aVar = this;
        }
        try {
            this.B = v;
            this.z.setRepeatingRequest(v.build(), this.A1, this.n);
            m3a m3aVar2 = this.s0;
            if (m3aVar2 != null) {
                try {
                    CaptureRequest.Builder v2 = v(this.r0, this.u, m3aVar2, false, false);
                    this.C = v2;
                    this.A.setRepeatingRequest(v2.build(), this.A1, this.n);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e3) {
                    exc = e3;
                    o3aVar = this;
                    o3aVar.z("role switch request failed", exc, false);
                    return true;
                }
            }
            boolean z2 = !this.q0;
            this.q0 = z2;
            long j = this.I0;
            g4a g4aVar = this.v;
            e3a e3aVar = new e3a(this, k5aVar, j, (byte) 0);
            Handler handler = g4aVar.E;
            if (g4aVar.W0 && handler != null) {
                handler.post(new w37((Object) g4aVar, z2, (Object) e3aVar, (byte) 21));
            }
            this.o0 = true;
            this.p0 = true;
            this.X = false;
            this.W = false;
            this.Y = false;
            Q();
            this.j.b("camera switch path: DUAL_ACTIVE, activeId=" + this.y.getId() + ", standbyId=" + this.r0.getId() + ", input=" + (this.q0 ? 1 : 0) + ", elapsedMs=" + y(this.I0));
            this.c.post(new c3a(this, (byte) 4));
            pf9 pf9Var = this.k;
            ((r5a) pf9Var.b).i.post(new w37((Object) pf9Var, (Object) new l3a(this.F, this.H, this.I, this.q, this.N, G()), z, (byte) 22));
            return true;
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e4) {
            e = e4;
            o3aVar = this;
            exc = e;
            o3aVar.z("role switch request failed", exc, false);
            return true;
        }
    }

    public final void d0() {
        if (this.a0) {
            this.c.setTransform(new Matrix());
            if (x() != this.E0) {
                c3a c3aVar = new c3a(this, (byte) 3);
                Handler handler = this.n;
                if (handler != null) {
                    handler.post(c3aVar);
                }
            }
        }
    }

    public final void f() {
        Handler handler = this.n;
        if (handler != null) {
            handler.removeCallbacks(this.n1);
        }
        this.x = null;
    }

    public final m3a g() {
        return new m3a(this.o, this.G, this.p, this.q, this.r, this.H, this.I, this.J, this.K, this.N);
    }

    public final void j(String str, Exception exc) {
        String str2;
        this.m0 = true;
        int i = 0;
        this.l0 = false;
        this.n0 = false;
        this.t0 = null;
        k();
        n();
        this.y = null;
        this.r0 = null;
        this.s0 = null;
        this.x0 = null;
        this.y0 = null;
        r3a r3aVar = this.j;
        StringBuilder p = wz8.p("camera recovery: reason=", str, ", target=");
        p.append(this.E);
        p.append(", devices=");
        p.append(this.u0.size());
        p.append(", switchElapsedMs=");
        p.append(y(this.I0));
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        p.append(str2);
        r3aVar.b(p.toString());
        if (this.u0.isEmpty()) {
            this.W = false;
            if (!this.V || this.Z) {
                return;
            }
            I();
            return;
        }
        this.C0 = SystemClock.elapsedRealtimeNanos();
        ArrayList arrayList = new ArrayList(this.u0);
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l((CameraDevice) obj, 2);
        }
    }

    public final void k() {
        CameraCaptureSession cameraCaptureSession = this.z;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.z = null;
        }
        this.B = null;
    }

    public final void l(CameraDevice cameraDevice, int i) {
        ArrayList arrayList = this.v0;
        if (!arrayList.contains(cameraDevice)) {
            arrayList.add(cameraDevice);
        }
        if (i != 1) {
            this.C1 = i;
        }
        cameraDevice.close();
    }

    public final void m(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        this.C0 = SystemClock.elapsedRealtimeNanos();
        this.j.b("closing camera devices: count=" + arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l((CameraDevice) obj, 1);
        }
    }

    public final void n() {
        CameraCaptureSession cameraCaptureSession = this.A;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.A = null;
        }
        this.C = null;
        this.p0 = false;
    }

    public final void o() {
        k5a k5aVar = this.t0;
        if (k5aVar != null && this.n0 && this.o0 && this.p0) {
            this.t0 = null;
            if (c0(k5aVar)) {
                return;
            }
            this.W = false;
            b0(k5aVar);
        }
    }

    public final void q() {
        this.t0 = null;
        this.j.b("camera switch path: sequential".concat(this.l0 ? ", reason=standby session not ready" : ", reason=concurrent pair unavailable"));
        k();
        CameraDevice cameraDevice = this.y;
        if (cameraDevice != null) {
            this.y = null;
            this.C0 = SystemClock.elapsedRealtimeNanos();
            l(cameraDevice, 2);
        } else {
            if (this.x0 != null) {
                return;
            }
            this.W = false;
            I();
        }
    }

    public final void r() {
        CameraDevice cameraDevice = this.y;
        if (cameraDevice == null || this.s == null || this.t == null) {
            return;
        }
        try {
            this.H0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("capture session requested: recording=" + this.q + ", fpsRange=" + this.J);
            cameraDevice.createCaptureSession(Arrays.asList(this.t), this.z1, this.n);
        } catch (CameraAccessException | IllegalArgumentException e) {
            if (this.I == m5a.c) {
                A("60 fps session creation rejected", e);
            } else {
                P(e);
            }
        }
    }

    public final void s() {
        CameraDevice cameraDevice = this.y;
        CameraDevice cameraDevice2 = this.r0;
        if (!this.n0 || cameraDevice == null || cameraDevice2 == null || this.t == null || this.u == null || this.z != null || this.A != null) {
            return;
        }
        this.o0 = false;
        this.p0 = false;
        try {
            this.H0 = SystemClock.elapsedRealtimeNanos();
            this.j.b("dual capture sessions requested: activeId=" + cameraDevice.getId() + ", standbyId=" + cameraDevice2.getId() + ", input=" + this.q + ", fpsRange=" + this.J);
            cameraDevice.createCaptureSession(Arrays.asList(this.t), this.z1, this.n);
            cameraDevice2.createCaptureSession(Arrays.asList(this.u), this.y1, this.n);
        } catch (CameraAccessException | IllegalArgumentException e) {
            z("session request failed", e, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0246  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t() {
        int i;
        short s;
        int x;
        g4a g4aVar;
        Handler handler;
        g4a g4aVar2;
        Surface surface;
        t3a t3aVar;
        int i2;
        MediaCodec mediaCodec;
        boolean z;
        byte b = this.i0;
        if (b <= 0) {
            b = this.I.a;
        }
        byte b2 = b;
        MediaCodec mediaCodec2 = null;
        byte b3 = 1;
        byte b4 = 0;
        if (this.r1 == 0) {
            if (this.n0 && this.p1 != null) {
                i2 = Math.round(((this.e * 848.0f) / 480.0f) / 16.0f) << 4;
                synchronized (q3a.class) {
                    long j = (i2 << 32) | b2;
                    if (j == q3a.e0) {
                        z = q3a.f0;
                    } else {
                        try {
                            mediaCodec = MediaCodec.createEncoderByType("video/avc");
                        } catch (IOException | RuntimeException unused) {
                            mediaCodec = null;
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodec.getCodecInfo().getCapabilitiesForType("video/avc").getVideoCapabilities();
                            boolean z2 = videoCapabilities.isSizeSupported(i2, i2) && videoCapabilities.areSizeAndRateSupported(i2, i2, (double) b2);
                            q3a.f0 = z2;
                            q3a.e0 = j;
                            mediaCodec.release();
                            z = z2;
                        } catch (IOException | RuntimeException unused2) {
                            if (mediaCodec != null) {
                                mediaCodec.release();
                            }
                            z = false;
                            if (!z) {
                            }
                            this.r1 = i2;
                            k4a k4aVar = this.D;
                            long j2 = this.L;
                            int i3 = this.r1;
                            i = this.r1;
                            s = this.e;
                            int i4 = this.f;
                            byte b5 = 2;
                            if (i > s) {
                            }
                            int i5 = i4;
                            r3a r3aVar = this.j;
                            pf9 pf9Var = this.k;
                            Objects.requireNonNull(pf9Var);
                            f3a f3aVar = new f3a(pf9Var, b4);
                            pf9 pf9Var2 = this.k;
                            Objects.requireNonNull(pf9Var2);
                            q3a q3aVar = new q3a(k4aVar, j2, i3, i5, b2, r3aVar, f3aVar, new f3a(pf9Var2, b3));
                            this.w = q3aVar;
                            Surface l = q3aVar.l();
                            Size size = this.q;
                            Surface surface2 = this.s;
                            boolean z3 = this.n0;
                            short s2 = this.e;
                            int i6 = this.r;
                            boolean E = E(this.p);
                            boolean z4 = this.i;
                            r3a r3aVar2 = this.j;
                            q3a q3aVar2 = this.w;
                            pf9 pf9Var3 = this.k;
                            Objects.requireNonNull(pf9Var3);
                            g4a g4aVar3 = new g4a(size, l, surface2, z3, s2, i6, E, z4, r3aVar2, q3aVar2, new f3a(pf9Var3, b5));
                            this.v = g4aVar3;
                            g4aVar3.Z0 = new c3a(this, (byte) 5);
                            x = x();
                            this.E0 = x;
                            g4aVar = this.v;
                            g4aVar.X0 = x;
                            handler = g4aVar.E;
                            if (g4aVar.W0) {
                                handler.post(new do7((Object) g4aVar, x, (byte) 19));
                            }
                            if (this.p1 != null) {
                                q3a q3aVar3 = this.w;
                                t3aVar.g();
                                g4a g4aVar4 = this.v;
                                int i7 = this.r1;
                                u3a u3aVar = this.p1;
                                t3a t3aVar2 = this.q1;
                                Objects.requireNonNull(q3aVar3);
                                g3a g3aVar = new g3a(q3aVar3, (byte) 0);
                                g4aVar4.R = i7;
                                g4aVar4.Q = i7;
                                g4aVar4.e1 = u3aVar;
                                g4aVar4.f1 = t3aVar2;
                                g4aVar4.g1 = g3aVar;
                            }
                            this.v.j0 = this.s1;
                            this.v.Y1 = this.t1;
                            long j3 = this.L;
                            g4a g4aVar5 = this.v;
                            int M = cm.M(56.0f);
                            o22 o22Var = new o22((Object) this, j3, (byte) 12);
                            g4aVar5.b = M;
                            g4aVar5.a = o22Var;
                            g4a g4aVar6 = this.v;
                            if (this.L != 0) {
                            }
                            g4aVar6.getClass();
                            g4aVar6.e0 = r2 ? -1L : 0L;
                            g4aVar2 = this.v;
                            if (!g4aVar2.W0) {
                            }
                            this.t = g4aVar2.G;
                            if (this.n0) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            mediaCodec2 = mediaCodec;
                            if (mediaCodec2 != null) {
                                mediaCodec2.release();
                            }
                            throw th;
                        }
                    }
                }
                if (!z) {
                    this.j.b("packed frame unsupported by the encoder: side=" + i2);
                }
                this.r1 = i2;
            }
            i2 = this.e;
            this.r1 = i2;
        }
        k4a k4aVar2 = this.D;
        long j22 = this.L;
        int i32 = this.r1;
        i = this.r1;
        s = this.e;
        int i42 = this.f;
        byte b52 = 2;
        if (i > s) {
            i42 = (i42 * 3) / 2;
        }
        int i52 = i42;
        r3a r3aVar3 = this.j;
        pf9 pf9Var4 = this.k;
        Objects.requireNonNull(pf9Var4);
        f3a f3aVar2 = new f3a(pf9Var4, b4);
        pf9 pf9Var22 = this.k;
        Objects.requireNonNull(pf9Var22);
        q3a q3aVar4 = new q3a(k4aVar2, j22, i32, i52, b2, r3aVar3, f3aVar2, new f3a(pf9Var22, b3));
        this.w = q3aVar4;
        Surface l2 = q3aVar4.l();
        Size size2 = this.q;
        Surface surface22 = this.s;
        boolean z32 = this.n0;
        short s22 = this.e;
        int i62 = this.r;
        boolean E2 = E(this.p);
        boolean z42 = this.i;
        r3a r3aVar22 = this.j;
        q3a q3aVar22 = this.w;
        pf9 pf9Var32 = this.k;
        Objects.requireNonNull(pf9Var32);
        g4a g4aVar32 = new g4a(size2, l2, surface22, z32, s22, i62, E2, z42, r3aVar22, q3aVar22, new f3a(pf9Var32, b52));
        this.v = g4aVar32;
        g4aVar32.Z0 = new c3a(this, (byte) 5);
        x = x();
        this.E0 = x;
        g4aVar = this.v;
        g4aVar.X0 = x;
        handler = g4aVar.E;
        if (g4aVar.W0 && handler != null) {
            handler.post(new do7((Object) g4aVar, x, (byte) 19));
        }
        if (this.p1 != null && (t3aVar = this.q1) != null) {
            q3a q3aVar32 = this.w;
            t3aVar.g();
            g4a g4aVar42 = this.v;
            int i72 = this.r1;
            u3a u3aVar2 = this.p1;
            t3a t3aVar22 = this.q1;
            Objects.requireNonNull(q3aVar32);
            g3a g3aVar2 = new g3a(q3aVar32, (byte) 0);
            g4aVar42.R = i72;
            g4aVar42.Q = i72;
            g4aVar42.e1 = u3aVar2;
            g4aVar42.f1 = t3aVar22;
            g4aVar42.g1 = g3aVar2;
        }
        this.v.j0 = this.s1;
        this.v.Y1 = this.t1;
        long j32 = this.L;
        g4a g4aVar52 = this.v;
        int M2 = cm.M(56.0f);
        o22 o22Var2 = new o22((Object) this, j32, (byte) 12);
        g4aVar52.b = M2;
        g4aVar52.a = o22Var2;
        g4a g4aVar62 = this.v;
        boolean z5 = this.L != 0;
        g4aVar62.getClass();
        g4aVar62.e0 = z5 ? -1L : 0L;
        g4aVar2 = this.v;
        if (!g4aVar2.W0) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            HandlerThread handlerThread = new HandlerThread("RoundVideoGlProcessor");
            g4aVar2.D = handlerThread;
            handlerThread.start();
            g4aVar2.V0 = System.nanoTime();
            r3a r3aVar4 = g4aVar2.s;
            StringBuilder sb = new StringBuilder("GL processor start requested: input=");
            sb.append(g4aVar2.k);
            sb.append(", crop=");
            sb.append(g4aVar2.t);
            sb.append(", output=");
            sb.append((int) g4aVar2.q);
            sb.append("x");
            sb.append((int) g4aVar2.q);
            sb.append(", filter=");
            sb.append(g4aVar2.t == g4aVar2.q ? "NEAREST" : "LINEAR");
            sb.append(", composition=");
            sb.append(g4aVar2.r);
            sb.append(", dualInput=");
            sb.append(g4aVar2.p);
            sb.append(", glPreview=");
            sb.append(g4aVar2.o != null);
            r3aVar4.b(sb.toString());
            Handler handler2 = new Handler(g4aVar2.D.getLooper());
            g4aVar2.E = handler2;
            handler2.post(new ay9(g4aVar2, countDownLatch, (byte) 10));
            try {
                countDownLatch.await();
                if (g4aVar2.c1 != null) {
                    RuntimeException runtimeException = g4aVar2.c1;
                    g4aVar2.c1 = null;
                    g4aVar2.B();
                    throw runtimeException;
                }
                g4aVar2.E.post(new c4a(g4aVar2, b4));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                g4aVar2.B();
                au3.f("GL initialization was interrupted", e);
                return;
            }
        }
        this.t = g4aVar2.G;
        if (this.n0) {
            this.u = null;
            return;
        }
        k5a k5aVar = this.G;
        k5a k5aVar2 = k5a.a;
        m3a m3aVar = (k5aVar == k5aVar2 ? k5a.b : k5aVar2) == k5aVar2 ? this.j0 : this.k0;
        if (m3aVar == null) {
            wzb.b("Secondary camera selection is unavailable");
            return;
        }
        g4a g4aVar7 = this.v;
        Size size3 = m3aVar.d;
        int i8 = m3aVar.e;
        boolean E3 = E(m3aVar.c);
        Handler handler3 = g4aVar7.E;
        if (g4aVar7.W0 && g4aVar7.p && handler3 != null) {
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
            handler3.post(new e4a(g4aVar7, size3, i8, E3, runtimeExceptionArr, countDownLatch2, (byte) 0));
            try {
                countDownLatch2.await();
                RuntimeException runtimeException2 = runtimeExceptionArr[0];
                if (runtimeException2 != null) {
                    throw runtimeException2;
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                au3.f("Secondary input update was interrupted", e2);
                return;
            }
        }
        g4a g4aVar8 = this.v;
        if (!g4aVar8.p || (surface = g4aVar8.I) == null) {
            wzb.b("Secondary GL camera surface is unavailable");
        } else {
            this.u = surface;
        }
    }

    public final void u() {
        try {
            t();
        } catch (IOException | RuntimeException e) {
            if (!this.n0) {
                throw e;
            }
            this.j.b("camera dual-active fallback: reason=GL pipeline initialization failed, error=" + e);
            g4a g4aVar = this.v;
            if (g4aVar != null) {
                g4aVar.B();
                this.v = null;
            }
            q3a q3aVar = this.w;
            if (q3aVar != null) {
                q3aVar.w();
                this.w = null;
            }
            this.t = null;
            this.u = null;
            this.n0 = false;
            this.l0 = false;
            this.m0 = true;
            if (this.L == 0) {
                this.r1 = 0;
            }
            t();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CaptureRequest.Builder v(CameraDevice cameraDevice, Surface surface, m3a m3aVar, boolean z, boolean z2) {
        m3a m3aVar2;
        CameraCharacteristics cameraCharacteristics;
        CameraCharacteristics.Key key;
        Range range;
        CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(3);
        createCaptureRequest.addTarget(surface);
        createCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
        createCaptureRequest.set(CaptureRequest.CONTROL_CAPTURE_INTENT, 3);
        CameraCharacteristics cameraCharacteristics2 = m3aVar.c;
        if (p(cameraCharacteristics2 == null ? null : (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES), 3)) {
            createCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 3);
        }
        Range range2 = m3aVar.h;
        if (range2 != null) {
            createCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range2);
            if (z2) {
                this.j.b("capture FPS range selected: " + m3aVar.h + ", cameraId=" + m3aVar.a + ", active=" + z);
            }
        }
        if (z) {
            float z3 = this.n0 ? 1.0f : nk4.z(this.N, 1.0f, this.M, 1.0f);
            if (Build.VERSION.SDK_INT >= 30) {
                CameraCharacteristics cameraCharacteristics3 = this.p;
                if (cameraCharacteristics3 == null) {
                    range = null;
                } else {
                    key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
                    range = (Range) cameraCharacteristics3.get(key);
                }
                if (range != null) {
                    createCaptureRequest.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(Math.max(((Float) range.getLower()).floatValue(), Math.min(((Float) range.getUpper()).floatValue(), z3))));
                    boolean z4 = !this.O && G();
                    cameraCharacteristics = this.p;
                    if (p(cameraCharacteristics != null ? (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES) : null, 1)) {
                        createCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
                    }
                    CaptureRequest.Key key2 = CaptureRequest.FLASH_MODE;
                    createCaptureRequest.set(key2, Integer.valueOf(z4 ? 2 : 0));
                    if (this.Q) {
                        this.j.b("torch request configured: requested=" + this.O + ", applied=" + z4 + ", aeMode=" + createCaptureRequest.get(CaptureRequest.CONTROL_AE_MODE) + ", flashMode=" + createCaptureRequest.get(key2) + ", cameraId=" + this.o);
                    }
                }
            }
            CameraCharacteristics cameraCharacteristics4 = this.p;
            Rect rect = cameraCharacteristics4 == null ? null : (Rect) cameraCharacteristics4.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            if (rect != null) {
                int f = le9.f(rect.width(), z3, 1);
                int f2 = le9.f(rect.height(), z3, 1);
                int centerX = rect.centerX() - (f / 2);
                int centerY = rect.centerY() - (f2 / 2);
                this.l.set(centerX, centerY, f + centerX, f2 + centerY);
                createCaptureRequest.set(CaptureRequest.SCALER_CROP_REGION, this.l);
            }
            if (this.O) {
            }
            cameraCharacteristics = this.p;
            if (p(cameraCharacteristics != null ? (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES) : null, 1)) {
            }
            CaptureRequest.Key key22 = CaptureRequest.FLASH_MODE;
            createCaptureRequest.set(key22, Integer.valueOf(z4 ? 2 : 0));
            if (this.Q) {
            }
        } else {
            if (p((int[]) m3aVar.c.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES), 1)) {
                createCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
            }
            CaptureRequest.Key key3 = CaptureRequest.FLASH_MODE;
            if (this.P && m3aVar == (m3aVar2 = this.s0) && m3aVar2 != null && m3aVar2.b == k5a.b && D(m3aVar2.c)) {
                r9 = 2;
            }
            createCaptureRequest.set(key3, Integer.valueOf(r9));
        }
        int i = this.T + 1;
        this.T = i;
        createCaptureRequest.setTag(Integer.valueOf(i));
        if (this.Q) {
            this.U = this.T;
        }
        return createCaptureRequest;
    }

    public final void w(String str, Exception exc, int i) {
        String str2;
        this.m0 = true;
        this.l0 = false;
        this.n0 = false;
        StringBuilder l = y40.l("camera dual-active disabled: reason=", str);
        if (exc == null) {
            str2 = "";
        } else {
            str2 = ", error=" + exc;
        }
        l.append(str2);
        this.j.b(l.toString());
        n();
        CameraDevice cameraDevice = this.r0;
        this.r0 = null;
        this.s0 = null;
        this.y0 = null;
        if (cameraDevice != null && cameraDevice != this.y) {
            l(cameraDevice, i);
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
            return v18.J2;
        }
        if (rotation != 3) {
            return 0;
        }
        return v18.s4;
    }

    public final void z(String str, Exception exc, boolean z) {
        String str2;
        if (this.n0) {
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
            this.n0 = false;
            this.l0 = false;
            this.m0 = true;
            this.o0 = false;
            this.p0 = false;
            if (!z || this.z == null) {
                j("DUAL_ACTIVE ".concat(str), exc);
                return;
            }
            n();
            CameraDevice cameraDevice = this.r0;
            this.r0 = null;
            this.s0 = null;
            if (this.W && this.t0 != null) {
                z2 = true;
            }
            if (cameraDevice != null) {
                l(cameraDevice, z2 ? 4 : 1);
            } else if (z2) {
                q();
            }
        }
    }
}
