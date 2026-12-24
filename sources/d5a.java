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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class d5a {
    public CameraCaptureSession A;
    public HandlerThread A0;
    public final z4a A1;
    public CaptureRequest.Builder B;
    public long B0;
    public boolean B1;
    public CaptureRequest.Builder C;
    public long C0;
    public z5a D;
    public long D0;
    public volatile y6a E;
    public int E0;
    public y6a F;
    public long F0;
    public y6a G;
    public long G0;
    public z6a H;
    public long H0;
    public a7a I;
    public long I0;
    public Range J;
    public long J0;
    public lr K;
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
    public final p36 c;
    public boolean c0;
    public long c1;
    public final d7a d;
    public boolean d0;
    public long d1;
    public final short e;
    public volatile boolean e0;
    public double e1;
    public final int f;
    public boolean f0;
    public long f1;
    public final z6a g;
    public boolean g0;
    public long g1;
    public final a7a h;
    public boolean h0;
    public long h1;
    public final boolean i;
    public byte i0;
    public long i1;
    public final g5a j;
    public b5a j0;
    public long j1;
    public final zp8 k;
    public b5a k0;
    public long k1;
    public boolean l0;
    public long l1;
    public HandlerThread m;
    public boolean m0;
    public final vn1 m1;
    public Handler n;
    public boolean n0;
    public final r4a n1;
    public String o;
    public boolean o0;
    public final r4a o1;
    public CameraCharacteristics p;
    public boolean p0;
    public j5a p1;
    public volatile Size q;
    public boolean q0;
    public i5a q1;
    public volatile int r;
    public CameraDevice r0;
    public volatile int r1;
    public Surface s;
    public b5a s0;
    public volatile float[] s1;
    public Surface t;
    public y6a t0;
    public volatile boolean t1;
    public Surface u;
    public final r4a u1;
    public v5a v;
    public final t46 v1;
    public f5a w;
    public volatile boolean w0;
    public final x4a w1;
    public f5a x;
    public c5a x0;
    public final x4a x1;
    public CameraDevice y;
    public c5a y0;
    public final y4a y1;
    public CameraCaptureSession z;
    public int z0;
    public final y4a z1;
    public final Rect l = new Rect();
    public float N = 1.0f;
    public final ArrayList u0 = new ArrayList();
    public final ArrayList v0 = new ArrayList();
    public int C1 = 1;

    public d5a(Context context, p36 p36Var, d7a d7aVar, int i, z6a z6aVar, a7a a7aVar, boolean z, g5a g5aVar, zp8 zp8Var) {
        byte b = 1;
        byte b2 = 9;
        vn1 vn1Var = new vn1(this, b2);
        this.m1 = vn1Var;
        this.n1 = new r4a(this, (byte) 7);
        this.o1 = new r4a(this, (byte) 8);
        this.u1 = new r4a(this, b2);
        this.v1 = new t46(this, (byte) 2);
        byte b3 = 0;
        this.w1 = new x4a(this, b3);
        this.x1 = new x4a(this, b);
        this.y1 = new y4a(this, b3);
        this.z1 = new y4a(this, b);
        this.A1 = new z4a(this);
        this.a = context.getApplicationContext();
        this.b = (CameraManager) context.getSystemService("camera");
        this.c = p36Var;
        this.d = d7aVar;
        this.e = d7aVar.a;
        this.f = i;
        this.g = z6aVar;
        this.h = a7aVar;
        this.i = z;
        this.j = g5aVar;
        this.k = zp8Var;
        p36Var.addOnLayoutChangeListener(vn1Var);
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

    public static lr h(Size[] sizeArr, float f, d7a d7aVar, z6a z6aVar) {
        short s;
        lr i;
        z6a z6aVar2;
        lr i2;
        z6a z6aVar3 = z6a.c;
        if (z6aVar == z6aVar3) {
            s = d7aVar.a;
        } else {
            s = 720;
            d7a d7aVar2 = d7a.b;
            z6a z6aVar4 = z6a.a;
            if (d7aVar == d7aVar2) {
                if (z6aVar == z6aVar4) {
                    s = 960;
                }
            } else if (z6aVar != z6aVar4) {
                s = 540;
            }
        }
        lr i3 = i(sizeArr, f, s, z6aVar);
        if (i3 != null) {
            return i3;
        }
        if (d7aVar == d7a.c && z6aVar == (z6aVar2 = z6a.b) && (i2 = i(sizeArr, f, 480, z6aVar2)) != null) {
            return i2;
        }
        short s2 = d7aVar.a;
        if (z6aVar != z6aVar3 && (i = i(sizeArr, f, s2, z6aVar3)) != null) {
            return i;
        }
        short s3 = d7aVar.a;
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
                w5c.h("Camera has no output at or below the bandwidth cap");
                return null;
            }
        }
        return new lr((Object) size, (Object) z6aVar3, Math.min(Math.min(size.getWidth(), size.getHeight()), 1088), (byte) 14);
    }

    public static lr i(Size[] sizeArr, float f, int i, z6a z6aVar) {
        lr lrVar = null;
        float f2 = 0.0f;
        for (Size size : sizeArr) {
            int z = yz6.z(i, 15, 100, i);
            int min = Math.min(1920, i << 1);
            int min2 = Math.min(size.getWidth(), size.getHeight());
            int max = Math.max(size.getWidth(), size.getHeight());
            if (min2 >= i && min2 <= z && max <= min) {
                float min3 = (Math.min(1.0f, f / (Math.max(size.getWidth(), size.getHeight()) / Math.min(size.getWidth(), size.getHeight()))) * i) / Math.min(size.getWidth(), size.getHeight());
                if (lrVar == null || min3 > f2 || (min3 == f2 && c(size) < c((Size) lrVar.c))) {
                    lrVar = new lr((Object) size, (Object) z6aVar, i, (byte) 14);
                    f2 = min3;
                }
            }
        }
        return lrVar;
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
        f5a f5aVar = this.w;
        if (f5aVar != null) {
            synchronized (f5aVar) {
                z = f5aVar.F;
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
        lr lrVar = this.K;
        if (lrVar == null) {
            P(new IllegalStateException("Regular camera fallback is unavailable", exc));
            return;
        }
        this.I = a7a.b;
        CameraCharacteristics cameraCharacteristics = this.p;
        this.J = B(cameraCharacteristics == null ? null : (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES), 30);
        this.q = (Size) lrVar.c;
        this.r = lrVar.b;
        this.H = (z6a) lrVar.d;
        this.j0 = null;
        this.k0 = null;
        w("frame-rate fallback changed stream configuration", exc, 1);
        v5a v5aVar = this.v;
        if (v5aVar != null) {
            v5aVar.C();
            this.v = null;
        }
        f5a f5aVar2 = this.w;
        if (f5aVar2 != null) {
            f5aVar2.w();
            this.w = null;
        }
        this.t = null;
        try {
            t();
            Q();
            g5a g5aVar = this.j;
            StringBuilder l = y50.l("60 fps fallback: reason=", str);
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
            g5aVar.b(l.toString());
            Handler handler = this.n;
            if (!this.V || handler == null) {
                return;
            }
            handler.post(new r4a(this, (byte) 2));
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
        g5a g5aVar = this.j;
        StringBuilder l = y50.l("camera dual-active fallback: reason=standby device ", str);
        if (illegalStateException == null) {
            str2 = "";
        } else {
            str2 = ", error=" + illegalStateException;
        }
        l.append(str2);
        g5aVar.b(l.toString());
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
        return this.F == y6a.b && (cameraCharacteristics = this.p) != null && D(cameraCharacteristics);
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
        g5a g5aVar = this.j;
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
        g5aVar.b(sb.toString());
        if (this.v0.isEmpty()) {
            int i2 = this.C1;
            this.C1 = 1;
            if (!this.V || this.Z || i2 == 1) {
                return;
            }
            int F = j19.F(i2);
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
            if (ue.b(this.a, "android.permission.CAMERA") != 0) {
                P(new SecurityException("Camera permission is not granted"));
                return;
            }
            if (ue.b(this.a, "android.permission.RECORD_AUDIO") != 0) {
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
                    p36 p36Var = this.c;
                    int max = Math.max(1, Math.min(1080, Math.min(p36Var.getWidth(), p36Var.getHeight())));
                    surfaceTexture.setDefaultBufferSize(max, max);
                    if (this.s == null) {
                        this.s = new Surface(surfaceTexture);
                    }
                    boolean z = false;
                    if (this.w == null) {
                        u();
                    } else {
                        v5a v5aVar = this.v;
                        if (v5aVar != null) {
                            v5aVar.J(this.q, this.r, E(this.p));
                            Surface surface = null;
                            if (!this.n0 && this.q0) {
                                this.q0 = false;
                                v5a v5aVar2 = this.v;
                                Handler handler = v5aVar2.E;
                                if (v5aVar2.W0 && handler != null) {
                                    handler.post(new f57((Object) v5aVar2, z, (Object) surface, (byte) 21));
                                }
                            }
                            v5a v5aVar3 = this.v;
                            Surface surface2 = v5aVar3.G;
                            if (surface2 == null) {
                                throw new IllegalStateException("GL processor is not started");
                            }
                            this.t = surface2;
                            if (this.n0 && (!v5aVar3.p || (surface = v5aVar3.I) == null)) {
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
        c5a c5aVar = new c5a(this, z ? this.x1 : this.w1, z);
        if (z) {
            this.y0 = c5aVar;
        } else {
            this.x0 = c5aVar;
        }
        try {
            this.b.openCamera(str, c5aVar, this.n);
        } catch (CameraAccessException | RuntimeException e) {
            c5aVar.c();
            if (z) {
                if (this.y0 == c5aVar) {
                    this.y0 = null;
                }
            } else if (this.x0 == c5aVar) {
                this.x0 = null;
            }
            throw e;
        }
    }

    public final void K() {
        if (this.n0 && !this.m0 && this.y0 == null && this.r0 == null) {
            y6a y6aVar = this.G;
            y6a y6aVar2 = y6a.a;
            b5a b5aVar = (y6aVar == y6aVar2 ? y6a.b : y6aVar2) == y6aVar2 ? this.j0 : this.k0;
            if (b5aVar != null) {
                try {
                    String str = b5aVar.a;
                    this.s0 = b5aVar;
                    this.B0 = SystemClock.elapsedRealtimeNanos();
                    this.j.b("warm camera open requested: id=" + str + ", facing=" + b5aVar.b);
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
        g5a g5aVar = this.j;
        if (i < 30) {
            this.m0 = true;
            g5aVar.b("camera dual-active capability: supported=false, reason=API<30");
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
                g5aVar.b("camera dual-active capability: supported=false, reason=Samsung Exynos");
                return;
            }
            b5a g = g();
            a7a a7aVar = g.g;
            String str3 = g.a;
            y6a y6aVar = g.b;
            y6a y6aVar2 = y6a.a;
            if (y6aVar == y6aVar2) {
                y6aVar2 = y6a.b;
            }
            try {
                try {
                    T(y6aVar2);
                    b5a g2 = g();
                    a7a a7aVar2 = g2.g;
                    String str4 = g2.a;
                    boolean F = F(str3, str4);
                    this.l0 = F;
                    if (!F && this.a.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent")) {
                        g5aVar.b("camera dual-active pair not advertised, trying: concurrentSets=" + this.b.getConcurrentCameraIds());
                        this.l0 = true;
                    }
                    if (this.l0 && (a7aVar != a7aVar2 || a7aVar == a7a.c)) {
                        this.l0 = false;
                        g5aVar.b("camera dual-active capability rejected: incompatible frame rate, first=" + g.d + "/" + g.e + ", second=" + g2.d + "/" + g2.e + ", firstFps=" + ((int) a7aVar.a) + ", secondFps=" + ((int) a7aVar2.a));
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
                    g5aVar.b(sb.toString());
                } catch (Exception e) {
                    this.m0 = true;
                    g5aVar.b("camera dual-active capability unavailable: " + e);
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
        handler.post(new hw9(this, handlerThread, (byte) 12));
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
        v5a v5aVar = this.v;
        if (v5aVar != null) {
            v5aVar.C();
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
        f5a f5aVar = this.w;
        if (f5aVar != null) {
            synchronized (f5aVar) {
                z = f5aVar.F;
            }
            if (z) {
                this.j.a("camera lost while recording", illegalStateException);
                zp8 zp8Var = this.k;
                ((f7a) zp8Var.b).i.post(new u6a(zp8Var, illegalStateException, (byte) 1));
                return;
            }
        }
        P(illegalStateException);
    }

    public final void P(Exception exc) {
        this.j.a("camera error", exc);
        zp8 zp8Var = this.k;
        ((f7a) zp8Var.b).i.post(new u6a(zp8Var, exc, (byte) 0));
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

    public final xh8 S(String str, CameraCharacteristics cameraCharacteristics, StreamConfigurationMap streamConfigurationMap, Size[] sizeArr, lr lrVar) {
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        g5a g5aVar = this.j;
        a7a a7aVar = this.h;
        a7a a7aVar2 = a7a.b;
        if (a7aVar == a7aVar2 || this.h0) {
            Range B = B(rangeArr, 30);
            StringBuilder p = j19.p("fps selection: id=", str, ", requested=");
            p.append((int) a7aVar.a);
            p.append(", mode=REGULAR, range=");
            p.append(B);
            p.append(this.h0 ? ", reason=session-wide fallback" : "");
            g5aVar.b(p.toString());
            return new xh8(a7aVar2, B, lrVar, false, (byte) 7);
        }
        byte b = a7aVar.a;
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
                lr h = h(sizeArr2, U(cameraCharacteristics), this.d, this.g);
                g5aVar.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", mode=REGULAR, range=" + B2 + ", compatibleSizes=" + Arrays.toString(sizeArr2));
                return new xh8(a7a.c, B2, h, false, (byte) 7);
            } catch (RuntimeException unused) {
                g5aVar.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: no compatible output pair, compatibleSizes=" + Arrays.toString(sizeArr2));
            }
        } else {
            g5aVar.b("fps selection: id=" + str + ", regular " + ((int) b) + " fps rejected: advertisedRanges=" + Arrays.toString(rangeArr));
        }
        Range B3 = B(rangeArr, 30);
        g5aVar.b("fps selection: id=" + str + ", requested=" + ((int) b) + ", fallback=30, range=" + B3);
        return new xh8(a7aVar2, B3, lrVar, false, (byte) 7);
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
    public final void T(y6a y6aVar) {
        float floatValue;
        String str;
        b5a g;
        CameraCharacteristics.Key key;
        int i;
        y6a y6aVar2;
        int i2;
        int i3;
        String[] strArr;
        rq2 rq2Var;
        rq2 rq2Var2;
        rq2 rq2Var3;
        xh8 S;
        rq2 rq2Var4;
        a7a a7aVar;
        y6a y6aVar3 = y6a.b;
        y6a y6aVar4 = y6a.a;
        b5a b5aVar = y6aVar == y6aVar4 ? this.j0 : this.k0;
        if (b5aVar != null) {
            b(b5aVar);
            this.j.b("camera outputs restored from cache: id=" + b5aVar.a + ", facing=" + y6aVar + ", recording=" + b5aVar.d + ", fps=" + ((int) b5aVar.g.a));
            return;
        }
        if (!this.g0) {
            this.g0 = true;
            if (this.h == a7a.c) {
                boolean a0 = a0(y6aVar4);
                boolean a02 = a0(y6aVar3);
                this.h0 = (a0 && a02) ? false : true;
                g5a g5aVar = this.j;
                StringBuilder sb = new StringBuilder("60 fps session capability: front=");
                sb.append(a0);
                sb.append(", back=");
                sb.append(a02);
                sb.append(", selected=");
                sb.append(this.h0 ? 30 : 60);
                g5aVar.b(sb.toString());
            }
        }
        int i4 = y6aVar == y6aVar4 ? 0 : 1;
        String[] cameraIdList = this.b.getCameraIdList();
        int length = cameraIdList.length;
        rq2 rq2Var5 = null;
        rq2 rq2Var6 = null;
        int i5 = 0;
        while (i5 < length) {
            String[] strArr2 = cameraIdList;
            String str2 = strArr2[i5];
            int i6 = length;
            CameraCharacteristics cameraCharacteristics = this.b.getCameraCharacteristics(str2);
            rq2 rq2Var7 = rq2Var5;
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num == null || num.intValue() != i4) {
                i = i4;
                y6aVar2 = y6aVar4;
                i2 = i5;
            } else {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                i2 = i5;
                if (streamConfigurationMap == null) {
                    this.j.b("camera candidate rejected: id=" + str2 + ", reason=no stream map");
                    i = i4;
                    y6aVar2 = y6aVar4;
                } else {
                    int i7 = i4;
                    String str3 = str2;
                    Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
                    if (outputSizes == null || outputSizes.length == 0) {
                        y6aVar2 = y6aVar4;
                        strArr = strArr2;
                        i3 = i6;
                        rq2Var = rq2Var7;
                        i = i7;
                        rq2Var2 = rq2Var6;
                        this.j.b("camera candidate rejected: id=" + str3 + ", reason=no SurfaceTexture outputs");
                        rq2Var6 = rq2Var2;
                        rq2Var5 = rq2Var;
                        i5 = i2 + 1;
                        y6aVar4 = y6aVar2;
                        i4 = i;
                        cameraIdList = strArr;
                        length = i3;
                    } else {
                        try {
                            try {
                                lr h = h(outputSizes, U(cameraCharacteristics), this.d, this.g);
                                y6aVar2 = y6aVar4;
                                strArr = strArr2;
                                i3 = i6;
                                rq2Var = rq2Var7;
                                i = i7;
                                rq2Var3 = rq2Var6;
                                str3 = str3;
                                try {
                                    S = S(str3, cameraCharacteristics, streamConfigurationMap, outputSizes, h);
                                } catch (RuntimeException e) {
                                    e = e;
                                }
                                try {
                                    rq2Var4 = new rq2(str3, cameraCharacteristics, outputSizes, h, S, (byte) 13);
                                    this.j.b("camera candidate accepted: id=" + str3 + ", facing=" + y6aVar + ", flashAvailable=" + D(cameraCharacteristics) + ", fps=" + ((int) ((a7a) S.b).a) + ", recording=" + ((Size) ((lr) S.d).c) + ", crop=" + ((lr) S.d).b);
                                } catch (RuntimeException e2) {
                                    e = e2;
                                    str3 = str3;
                                    rq2Var6 = rq2Var3;
                                    this.j.b("camera candidate rejected: id=" + str3 + ", reason=" + e);
                                    rq2Var5 = rq2Var;
                                    i5 = i2 + 1;
                                    y6aVar4 = y6aVar2;
                                    i4 = i;
                                    cameraIdList = strArr;
                                    length = i3;
                                }
                            } catch (RuntimeException e3) {
                                e = e3;
                                y6aVar2 = y6aVar4;
                                strArr = strArr2;
                                i3 = i6;
                                rq2Var = rq2Var7;
                                i = i7;
                                str3 = str3;
                            }
                        } catch (RuntimeException e4) {
                            e = e4;
                            y6aVar2 = y6aVar4;
                            strArr = strArr2;
                            i3 = i6;
                            rq2Var = rq2Var7;
                            i = i7;
                        }
                        if (rq2Var3 != null) {
                            if (!(y6aVar == y6aVar3 && D(cameraCharacteristics) && !D((CameraCharacteristics) rq2Var3.c))) {
                                rq2Var6 = rq2Var3;
                                a7aVar = this.h;
                                if (a7aVar != a7a.b || ((a7a) S.b) == a7aVar) {
                                    if (rq2Var != null) {
                                    }
                                    rq2Var5 = rq2Var4;
                                    i5 = i2 + 1;
                                    y6aVar4 = y6aVar2;
                                    i4 = i;
                                    cameraIdList = strArr;
                                    length = i3;
                                }
                                rq2Var5 = rq2Var;
                                i5 = i2 + 1;
                                y6aVar4 = y6aVar2;
                                i4 = i;
                                cameraIdList = strArr;
                                length = i3;
                            }
                        }
                        rq2Var6 = rq2Var4;
                        a7aVar = this.h;
                        if (a7aVar != a7a.b) {
                        }
                        if (rq2Var != null) {
                        }
                        rq2Var5 = rq2Var4;
                        i5 = i2 + 1;
                        y6aVar4 = y6aVar2;
                        i4 = i;
                        cameraIdList = strArr;
                        length = i3;
                    }
                }
            }
            strArr = strArr2;
            i3 = i6;
            rq2Var = rq2Var7;
            rq2Var2 = rq2Var6;
            rq2Var6 = rq2Var2;
            rq2Var5 = rq2Var;
            i5 = i2 + 1;
            y6aVar4 = y6aVar2;
            i4 = i;
            cameraIdList = strArr;
            length = i3;
        }
        rq2 rq2Var8 = rq2Var5;
        y6a y6aVar5 = y6aVar4;
        rq2 rq2Var9 = rq2Var8 == null ? rq2Var6 : rq2Var8;
        if (rq2Var9 == null) {
            w5c.h("Requested camera is not available");
            return;
        }
        String str4 = (String) rq2Var9.b;
        CameraCharacteristics cameraCharacteristics2 = (CameraCharacteristics) rq2Var9.c;
        Size[] sizeArr = (Size[]) rq2Var9.d;
        lr lrVar = (lr) rq2Var9.e;
        xh8 xh8Var = (xh8) rq2Var9.f;
        lr lrVar2 = (lr) xh8Var.d;
        this.o = str4;
        this.G = y6aVar;
        this.p = cameraCharacteristics2;
        this.I = (a7a) xh8Var.b;
        this.J = (Range) xh8Var.c;
        this.d0 = false;
        this.K = lrVar;
        Q();
        this.q = (Size) lrVar2.c;
        this.r = lrVar2.b;
        this.H = (z6a) lrVar2.d;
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
        g5a g5aVar2 = this.j;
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
        sb2.append(this.I != this.h ? xyb.i(new StringBuilder(" (fallback from "), this.h.a, ")") : "");
        g5aVar2.b(sb2.toString());
        if (y6aVar == y6aVar5) {
            if (!this.b0) {
                this.b0 = true;
                Integer num2 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                Integer num3 = (Integer) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_ORIENTATION);
                Range[] rangeArr = (Range[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                int[] iArr = (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
                Boolean bool = (Boolean) cameraCharacteristics2.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                Rect rect = (Rect) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
                g5a g5aVar3 = this.j;
                StringBuilder sb3 = new StringBuilder("camera capabilities: id=");
                sb3.append(str4);
                sb3.append(", facing=");
                sb3.append(y6aVar);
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
                g5aVar3.b(sb3.toString());
            }
            g = g();
            if (g.b != y6aVar5) {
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
            g5a g5aVar32 = this.j;
            StringBuilder sb32 = new StringBuilder("camera capabilities: id=");
            sb32.append(str4);
            sb32.append(", facing=");
            sb32.append(y6aVar);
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
            g5aVar32.b(sb32.toString());
        }
        g = g();
        if (g.b != y6aVar5) {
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
        f5a f5aVar;
        boolean z;
        if (!this.V || this.z == null || (f5aVar = this.w) == null) {
            return;
        }
        synchronized (f5aVar) {
            z = f5aVar.F;
        }
        if (z) {
            return;
        }
        try {
            f5a f5aVar2 = this.w;
            this.x = f5aVar2;
            Handler handler = this.n;
            if (handler != null) {
                handler.removeCallbacks(this.n1);
                handler.postDelayed(this.n1, 3000L);
            }
            f5aVar2.v(new w4a(this, f5aVar2, (byte) 0), new w4a(this, f5aVar2, (byte) 1));
            this.j.b("first camera frame received; audio startup requested: segmentElapsedMs=" + y(this.F0));
        } catch (RuntimeException e) {
            f();
            P(e);
        }
    }

    public final void Y(z5a z5aVar, long j, y6a y6aVar) {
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
        this.D = z5aVar;
        this.L = j;
        this.E = y6aVar;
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
        this.j.b("camera segment start: facing=" + y6aVar + ", timelineOffsetUs=" + j + ", textureAvailable=" + this.c.isAvailable());
        this.c.setSurfaceTextureListener(this.v1);
        Handler handler = this.n;
        if (this.V && handler != null && this.c.isAvailable()) {
            handler.post(new r4a(this, b));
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
        handler.post(new r4a(this, b));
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
                    } else if (this.I == a7a.c) {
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

    public final boolean a0(y6a y6aVar) {
        d5a d5aVar;
        StreamConfigurationMap streamConfigurationMap;
        Size[] outputSizes;
        int i = y6aVar == y6a.a ? 0 : 1;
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
                    d5aVar = this;
                    try {
                    } catch (RuntimeException unused) {
                        continue;
                    }
                } catch (RuntimeException unused2) {
                }
                if (((a7a) d5aVar.S(str, cameraCharacteristics, streamConfigurationMap, outputSizes, h(outputSizes, U(cameraCharacteristics), this.d, this.g)).b) == a7a.c) {
                    return true;
                }
                i2++;
                this = d5aVar;
            }
            d5aVar = this;
            i2++;
            this = d5aVar;
        }
        return false;
    }

    public final void b(b5a b5aVar) {
        this.o = b5aVar.a;
        this.G = b5aVar.b;
        this.p = b5aVar.c;
        this.q = b5aVar.d;
        this.r = b5aVar.e;
        this.H = b5aVar.f;
        this.I = b5aVar.g;
        this.J = b5aVar.h;
        this.K = b5aVar.i;
        this.N = b5aVar.j;
        this.d0 = false;
        Q();
    }

    public final void b0(y6a y6aVar) {
        if (!this.V || this.W || y6aVar == this.F) {
            return;
        }
        this.W = true;
        this.X = true;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.M = 0.0f;
        zp8 zp8Var = this.k;
        ((f7a) zp8Var.b).i.post(new hw9(zp8Var, y6aVar, (byte) 16));
        this.I0 = SystemClock.elapsedRealtimeNanos();
        this.j.b("camera device switch started: from=" + this.F + ", to=" + y6aVar);
        if (c0(y6aVar)) {
            return;
        }
        if (this.n0) {
            this.t0 = y6aVar;
            this.j.b("camera switch path: waiting for DUAL_ACTIVE standby session");
            return;
        }
        v5a v5aVar = this.v;
        if (v5aVar != null) {
            y6a y6aVar2 = this.F;
            Handler handler = v5aVar.E;
            if (v5aVar.W0 && handler != null) {
                handler.post(new q69((Object) v5aVar, (Object) y6aVar2, (Object) y6aVar, (Object) handler, (byte) 12));
            }
        }
        q();
    }

    public final boolean c0(y6a y6aVar) {
        CameraDevice cameraDevice;
        CameraDevice cameraDevice2;
        CameraCaptureSession cameraCaptureSession;
        CameraCaptureSession cameraCaptureSession2;
        b5a b5aVar;
        d5a d5aVar;
        Exception exc;
        CaptureRequest.Builder v;
        if (!this.n0 || !this.o0 || !this.p0 || (cameraDevice = this.y) == null || (cameraDevice2 = this.r0) == null || (cameraCaptureSession = this.z) == null || (cameraCaptureSession2 = this.A) == null || (b5aVar = this.s0) == null || b5aVar.b != y6aVar || this.v == null) {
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
        this.s0 = this.F == y6a.a ? this.j0 : this.k0;
        b(b5aVar);
        this.F = y6aVar;
        boolean z = true;
        try {
            try {
                v = v(this.y, this.t, b5aVar, true, false);
            } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                e = e;
                d5aVar = this;
            }
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            d5aVar = this;
        }
        try {
            this.B = v;
            this.z.setRepeatingRequest(v.build(), this.A1, this.n);
            b5a b5aVar2 = this.s0;
            if (b5aVar2 != null) {
                try {
                    CaptureRequest.Builder v2 = v(this.r0, this.u, b5aVar2, false, false);
                    this.C = v2;
                    this.A.setRepeatingRequest(v2.build(), this.A1, this.n);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e3) {
                    exc = e3;
                    d5aVar = this;
                    d5aVar.z("role switch request failed", exc, false);
                    return true;
                }
            }
            boolean z2 = !this.q0;
            this.q0 = z2;
            long j = this.I0;
            v5a v5aVar = this.v;
            t4a t4aVar = new t4a(this, y6aVar, j, (byte) 0);
            Handler handler = v5aVar.E;
            if (v5aVar.W0 && handler != null) {
                handler.post(new f57((Object) v5aVar, z2, (Object) t4aVar, (byte) 21));
            }
            this.o0 = true;
            this.p0 = true;
            this.X = false;
            this.W = false;
            this.Y = false;
            Q();
            this.j.b("camera switch path: DUAL_ACTIVE, activeId=" + this.y.getId() + ", standbyId=" + this.r0.getId() + ", input=" + (this.q0 ? 1 : 0) + ", elapsedMs=" + y(this.I0));
            this.c.post(new r4a(this, (byte) 4));
            zp8 zp8Var = this.k;
            ((f7a) zp8Var.b).i.post(new f57((Object) zp8Var, (Object) new a5a(this.F, this.H, this.I, this.q, this.N, G()), z, (byte) 22));
            return true;
        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e4) {
            e = e4;
            d5aVar = this;
            exc = e;
            d5aVar.z("role switch request failed", exc, false);
            return true;
        }
    }

    public final void d0() {
        if (this.a0) {
            this.c.setTransform(new Matrix());
            if (x() != this.E0) {
                r4a r4aVar = new r4a(this, (byte) 3);
                Handler handler = this.n;
                if (handler != null) {
                    handler.post(r4aVar);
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

    public final b5a g() {
        return new b5a(this.o, this.G, this.p, this.q, this.r, this.H, this.I, this.J, this.K, this.N);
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
        g5a g5aVar = this.j;
        StringBuilder p = j19.p("camera recovery: reason=", str, ", target=");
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
        g5aVar.b(p.toString());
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
        y6a y6aVar = this.t0;
        if (y6aVar != null && this.n0 && this.o0 && this.p0) {
            this.t0 = null;
            if (c0(y6aVar)) {
                return;
            }
            this.W = false;
            b0(y6aVar);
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
            if (this.I == a7a.c) {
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

    /* JADX WARN: Removed duplicated region for block: B:131:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t() {
        int i;
        short s;
        int x;
        v5a v5aVar;
        Handler handler;
        v5a v5aVar2;
        Surface surface;
        i5a i5aVar;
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
                short s2 = this.e;
                float f = s2 / 480.0f;
                i2 = (((Math.round(f * 224.0f) + (Math.round(16.0f * f) + s2)) + 15) / 16) << 4;
                short s3 = this.e;
                synchronized (f5a.class) {
                    long j = (s3 << 48) | (i2 << 32) | b2;
                    if (j == f5a.f0) {
                        z = f5a.g0;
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
                            z = videoCapabilities.isSizeSupported(s3, i2) && videoCapabilities.areSizeAndRateSupported(s3, i2, (double) b2);
                            f5a.g0 = z;
                            f5a.f0 = j;
                            mediaCodec.release();
                        } catch (IOException | RuntimeException unused2) {
                            if (mediaCodec != null) {
                                mediaCodec.release();
                            }
                            z = false;
                            if (!z) {
                            }
                            this.r1 = i2;
                            z5a z5aVar = this.D;
                            long j2 = this.L;
                            short s4 = this.e;
                            int i3 = this.r1;
                            i = this.r1;
                            s = this.e;
                            int i4 = this.f;
                            byte b5 = 2;
                            if (i > s) {
                            }
                            int i5 = i4;
                            g5a g5aVar = this.j;
                            zp8 zp8Var = this.k;
                            Objects.requireNonNull(zp8Var);
                            u4a u4aVar = new u4a(zp8Var, b4);
                            zp8 zp8Var2 = this.k;
                            Objects.requireNonNull(zp8Var2);
                            f5a f5aVar = new f5a(z5aVar, j2, s4, i3, i5, b2, g5aVar, u4aVar, new u4a(zp8Var2, b3));
                            this.w = f5aVar;
                            Surface l = f5aVar.l();
                            Size size = this.q;
                            Surface surface2 = this.s;
                            boolean z2 = this.n0;
                            short s5 = this.e;
                            int i6 = this.r;
                            boolean E = E(this.p);
                            boolean z3 = this.i;
                            g5a g5aVar2 = this.j;
                            f5a f5aVar2 = this.w;
                            zp8 zp8Var3 = this.k;
                            Objects.requireNonNull(zp8Var3);
                            v5a v5aVar3 = new v5a(size, l, surface2, z2, s5, i6, E, z3, g5aVar2, f5aVar2, new u4a(zp8Var3, b5));
                            this.v = v5aVar3;
                            v5aVar3.Z0 = new r4a(this, (byte) 5);
                            x = x();
                            this.E0 = x;
                            v5aVar = this.v;
                            v5aVar.X0 = x;
                            handler = v5aVar.E;
                            if (v5aVar.W0) {
                                handler.post(new ds7((Object) v5aVar, x, (byte) 19));
                            }
                            if (this.p1 != null) {
                                f5a f5aVar3 = this.w;
                                i5aVar.g();
                                v5a v5aVar4 = this.v;
                                int i7 = this.r1;
                                j5a j5aVar = this.p1;
                                i5a i5aVar2 = this.q1;
                                Objects.requireNonNull(f5aVar3);
                                v4a v4aVar = new v4a(f5aVar3, (byte) 0);
                                short s6 = v5aVar4.q;
                                v5aVar4.Q = s6;
                                v5aVar4.R = i7;
                                v5aVar4.h1 = i7 <= s6;
                                v5aVar4.e1 = j5aVar;
                                v5aVar4.f1 = i5aVar2;
                                v5aVar4.g1 = v4aVar;
                            }
                            this.v.j0 = this.s1;
                            this.v.Z1 = this.t1;
                            long j3 = this.L;
                            v5a v5aVar5 = this.v;
                            int M = cn.M(56.0f);
                            l32 l32Var = new l32((Object) this, j3, (byte) 12);
                            v5aVar5.b = M;
                            v5aVar5.a = l32Var;
                            v5a v5aVar6 = this.v;
                            if (this.L != 0) {
                            }
                            v5aVar6.getClass();
                            v5aVar6.e0 = r2 ? -1L : 0L;
                            v5aVar2 = this.v;
                            if (!v5aVar2.W0) {
                            }
                            this.t = v5aVar2.G;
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
                    this.j.b("packed frame unsupported by the encoder: " + ((int) this.e) + "x" + i2);
                }
                this.r1 = i2;
            }
            i2 = this.e;
            this.r1 = i2;
        }
        z5a z5aVar2 = this.D;
        long j22 = this.L;
        short s42 = this.e;
        int i32 = this.r1;
        i = this.r1;
        s = this.e;
        int i42 = this.f;
        byte b52 = 2;
        if (i > s) {
            i42 = (i42 * 3) / 2;
        }
        int i52 = i42;
        g5a g5aVar3 = this.j;
        zp8 zp8Var4 = this.k;
        Objects.requireNonNull(zp8Var4);
        u4a u4aVar2 = new u4a(zp8Var4, b4);
        zp8 zp8Var22 = this.k;
        Objects.requireNonNull(zp8Var22);
        f5a f5aVar4 = new f5a(z5aVar2, j22, s42, i32, i52, b2, g5aVar3, u4aVar2, new u4a(zp8Var22, b3));
        this.w = f5aVar4;
        Surface l2 = f5aVar4.l();
        Size size2 = this.q;
        Surface surface22 = this.s;
        boolean z22 = this.n0;
        short s52 = this.e;
        int i62 = this.r;
        boolean E2 = E(this.p);
        boolean z32 = this.i;
        g5a g5aVar22 = this.j;
        f5a f5aVar22 = this.w;
        zp8 zp8Var32 = this.k;
        Objects.requireNonNull(zp8Var32);
        v5a v5aVar32 = new v5a(size2, l2, surface22, z22, s52, i62, E2, z32, g5aVar22, f5aVar22, new u4a(zp8Var32, b52));
        this.v = v5aVar32;
        v5aVar32.Z0 = new r4a(this, (byte) 5);
        x = x();
        this.E0 = x;
        v5aVar = this.v;
        v5aVar.X0 = x;
        handler = v5aVar.E;
        if (v5aVar.W0 && handler != null) {
            handler.post(new ds7((Object) v5aVar, x, (byte) 19));
        }
        if (this.p1 != null && (i5aVar = this.q1) != null) {
            f5a f5aVar32 = this.w;
            i5aVar.g();
            v5a v5aVar42 = this.v;
            int i72 = this.r1;
            j5a j5aVar2 = this.p1;
            i5a i5aVar22 = this.q1;
            Objects.requireNonNull(f5aVar32);
            v4a v4aVar2 = new v4a(f5aVar32, (byte) 0);
            short s62 = v5aVar42.q;
            v5aVar42.Q = s62;
            v5aVar42.R = i72;
            v5aVar42.h1 = i72 <= s62;
            v5aVar42.e1 = j5aVar2;
            v5aVar42.f1 = i5aVar22;
            v5aVar42.g1 = v4aVar2;
        }
        this.v.j0 = this.s1;
        this.v.Z1 = this.t1;
        long j32 = this.L;
        v5a v5aVar52 = this.v;
        int M2 = cn.M(56.0f);
        l32 l32Var2 = new l32((Object) this, j32, (byte) 12);
        v5aVar52.b = M2;
        v5aVar52.a = l32Var2;
        v5a v5aVar62 = this.v;
        boolean z4 = this.L != 0;
        v5aVar62.getClass();
        v5aVar62.e0 = z4 ? -1L : 0L;
        v5aVar2 = this.v;
        if (!v5aVar2.W0) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            HandlerThread handlerThread = new HandlerThread("RoundVideoGlProcessor");
            v5aVar2.D = handlerThread;
            handlerThread.start();
            v5aVar2.V0 = System.nanoTime();
            g5a g5aVar4 = v5aVar2.s;
            StringBuilder sb = new StringBuilder("GL processor start requested: input=");
            sb.append(v5aVar2.k);
            sb.append(", crop=");
            sb.append(v5aVar2.t);
            sb.append(", output=");
            sb.append((int) v5aVar2.q);
            sb.append("x");
            sb.append((int) v5aVar2.q);
            sb.append(", filter=");
            sb.append(v5aVar2.t == v5aVar2.q ? "NEAREST" : "LINEAR");
            sb.append(", composition=");
            sb.append(v5aVar2.r);
            sb.append(", dualInput=");
            sb.append(v5aVar2.p);
            sb.append(", glPreview=");
            sb.append(v5aVar2.o != null);
            g5aVar4.b(sb.toString());
            Handler handler2 = new Handler(v5aVar2.D.getLooper());
            v5aVar2.E = handler2;
            handler2.post(new hw9(v5aVar2, countDownLatch, (byte) 14));
            try {
                countDownLatch.await();
                if (v5aVar2.c1 != null) {
                    RuntimeException runtimeException = v5aVar2.c1;
                    v5aVar2.c1 = null;
                    v5aVar2.C();
                    throw runtimeException;
                }
                v5aVar2.E.post(new r5a(v5aVar2, b4));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                v5aVar2.C();
                hv3.f("GL initialization was interrupted", e);
                return;
            }
        }
        this.t = v5aVar2.G;
        if (this.n0) {
            this.u = null;
            return;
        }
        y6a y6aVar = this.G;
        y6a y6aVar2 = y6a.a;
        b5a b5aVar = (y6aVar == y6aVar2 ? y6a.b : y6aVar2) == y6aVar2 ? this.j0 : this.k0;
        if (b5aVar == null) {
            w5c.h("Secondary camera selection is unavailable");
            return;
        }
        v5a v5aVar7 = this.v;
        Size size3 = b5aVar.d;
        int i8 = b5aVar.e;
        boolean E3 = E(b5aVar.c);
        Handler handler3 = v5aVar7.E;
        if (v5aVar7.W0 && v5aVar7.p && handler3 != null) {
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
            handler3.post(new t5a(v5aVar7, size3, i8, E3, runtimeExceptionArr, countDownLatch2, (byte) 0));
            try {
                countDownLatch2.await();
                RuntimeException runtimeException2 = runtimeExceptionArr[0];
                if (runtimeException2 != null) {
                    throw runtimeException2;
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                hv3.f("Secondary input update was interrupted", e2);
                return;
            }
        }
        v5a v5aVar8 = this.v;
        if (!v5aVar8.p || (surface = v5aVar8.I) == null) {
            w5c.h("Secondary GL camera surface is unavailable");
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
            v5a v5aVar = this.v;
            if (v5aVar != null) {
                v5aVar.C();
                this.v = null;
            }
            f5a f5aVar = this.w;
            if (f5aVar != null) {
                f5aVar.w();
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
    public final CaptureRequest.Builder v(CameraDevice cameraDevice, Surface surface, b5a b5aVar, boolean z, boolean z2) {
        b5a b5aVar2;
        CameraCharacteristics cameraCharacteristics;
        CameraCharacteristics.Key key;
        Range range;
        CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(3);
        createCaptureRequest.addTarget(surface);
        createCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
        createCaptureRequest.set(CaptureRequest.CONTROL_CAPTURE_INTENT, 3);
        CameraCharacteristics cameraCharacteristics2 = b5aVar.c;
        if (p(cameraCharacteristics2 == null ? null : (int[]) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES), 3)) {
            createCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 3);
        }
        Range range2 = b5aVar.h;
        if (range2 != null) {
            createCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range2);
            if (z2) {
                this.j.b("capture FPS range selected: " + b5aVar.h + ", cameraId=" + b5aVar.a + ", active=" + z);
            }
        }
        if (z) {
            float z3 = this.n0 ? 1.0f : rl4.z(this.N, 1.0f, this.M, 1.0f);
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
                int e = dg9.e(rect.width(), z3, 1);
                int e2 = dg9.e(rect.height(), z3, 1);
                int centerX = rect.centerX() - (e / 2);
                int centerY = rect.centerY() - (e2 / 2);
                this.l.set(centerX, centerY, e + centerX, e2 + centerY);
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
            if (p((int[]) b5aVar.c.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES), 1)) {
                createCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
            }
            CaptureRequest.Key key3 = CaptureRequest.FLASH_MODE;
            if (this.P && b5aVar == (b5aVar2 = this.s0) && b5aVar2 != null && b5aVar2.b == y6a.b && D(b5aVar2.c)) {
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
        StringBuilder l = y50.l("camera dual-active disabled: reason=", str);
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
            return j38.J2;
        }
        if (rotation != 3) {
            return 0;
        }
        return j38.s4;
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
