// default package

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
import android.view.TextureView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.telegram.messenger.voip.VoIPService;
import org.webrtc.EglRenderer;
import org.webrtc.ThreadUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ot5 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ot5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [iue] */
    /* JADX WARN: Type inference failed for: r7v0, types: [iue] */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Object[] objArr = 0;
        final byte b = 1;
        switch (this.a) {
            case 0:
                qt5 qt5Var = (qt5) this.b;
                if (qt5Var.M == null && surfaceTexture != null) {
                    qt5Var.M = new pt5(qt5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    qt5Var.M.postRunnable(new c55(this, (byte) 26));
                    pt5 pt5Var = qt5Var.M;
                    pt5Var.postRunnable(pt5Var.x);
                    break;
                }
                break;
            case 1:
                zg8 zg8Var = (zg8) this.b;
                EglRenderer eglRenderer = zg8Var.a;
                if (!zg8Var.c && zg8Var.b != surfaceTexture) {
                    zg8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    break;
                }
                break;
            case 2:
                cn9 cn9Var = (cn9) this.b;
                cn9Var.j.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = cn9Var.n;
                if (cn9Var.V && handler != null && cn9Var.c.isAvailable()) {
                    handler.post(new qm9(cn9Var, b));
                    break;
                }
                break;
            case 3:
                vq9 vq9Var = (vq9) this.b;
                vq9Var.u0 = new Surface(surfaceTexture);
                vq9Var.v();
                break;
            case 4:
                vna vnaVar = (vna) this.b;
                if (vnaVar.f == null) {
                    una unaVar = new una(vnaVar, surfaceTexture, i, i2, new tna(vnaVar, (byte) 1));
                    vnaVar.f = unaVar;
                    unaVar.start();
                    break;
                }
                break;
            case 5:
                ((hue) this.b).c.a(surfaceTexture, true);
                break;
            case 6:
                final nue nueVar = (nue) this.b;
                ArrayList arrayList = nueVar.c;
                lue lueVar = nueVar.a;
                if (lueVar != null) {
                    lueVar.g();
                    nueVar.a = null;
                }
                final Object[] objArr2 = objArr == true ? 1 : 0;
                lue lueVar2 = new lue(surfaceTexture, new Runnable() { // from class: iue
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr2;
                        nue nueVar2 = nueVar;
                        switch (b2) {
                            case 0:
                                nueVar2.invalidate();
                                break;
                            default:
                                Boolean bool = nue.f;
                                Runnable runnable = nueVar2.d;
                                if (runnable != null) {
                                    nueVar2.e = true;
                                    nueVar2.d = null;
                                    nue.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, new Runnable() { // from class: iue
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        nue nueVar2 = nueVar;
                        switch (b2) {
                            case 0:
                                nueVar2.invalidate();
                                break;
                            default:
                                Boolean bool = nue.f;
                                Runnable runnable = nueVar2.d;
                                if (runnable != null) {
                                    nueVar2.e = true;
                                    nueVar2.d = null;
                                    nue.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, i, i2);
                nueVar.a = lueVar2;
                lueVar2.a = s24.l(nueVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        mue mueVar = (mue) arrayList.get(i3);
                        Bitmap bitmap = mueVar.e;
                        if (bitmap != null) {
                            nueVar.a.c(mueVar.f, bitmap, mueVar.c, mueVar.d);
                        } else {
                            ArrayList arrayList2 = mueVar.b;
                            lue lueVar3 = nueVar.a;
                            if (arrayList2 != null) {
                                lueVar3.d(arrayList2, mueVar.d);
                            } else {
                                lueVar3.b(mueVar.g, mueVar.a, mueVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(nueVar.b);
                    break;
                }
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                qt5 qt5Var = (qt5) this.b;
                pt5 pt5Var = qt5Var.M;
                if (pt5Var != null) {
                    pt5Var.postRunnable(new c55(pt5Var, (byte) 28));
                    qt5Var.M = null;
                }
                return true;
            case 2:
                ((cn9) this.b).j.b("preview surface destroyed: active=" + ((cn9) this.b).V + ", stopping=" + ((cn9) this.b).Z);
                if (((cn9) this.b).V && !((cn9) this.b).Z) {
                    ((cn9) this.b).R(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                }
                break;
            case 1:
                return true;
            case 3:
                vq9 vq9Var = (vq9) this.b;
                Surface surface = vq9Var.u0;
                vq9Var.u0 = null;
                lb6 lb6Var = new lb6(surface, surfaceTexture, (byte) 3);
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (!vq9Var.v0 || sharedInstance == null) {
                    vq9Var.v0 = false;
                    lb6Var.run();
                } else {
                    vq9Var.v0 = false;
                    sharedInstance.setRtmpStreamVideoOutput(null, lb6Var);
                }
                return false;
            case 4:
                una unaVar = ((vna) this.b).f;
                if (unaVar != null) {
                    unaVar.a = false;
                    ((vna) this.b).f = null;
                }
                return true;
            case 5:
                ThreadUtils.checkIsOnMainThread();
                ((hue) this.b).c.f(null, true);
                return false;
            case 6:
                nue nueVar = (nue) this.b;
                lue lueVar = nueVar.a;
                if (lueVar != null) {
                    lueVar.g();
                    nueVar.a = null;
                }
                Runnable runnable = nueVar.d;
                if (runnable != null) {
                    nueVar.d = null;
                    nue.b(runnable);
                }
                return false;
            default:
                i7g i7gVar = (i7g) this.b;
                TextureView textureView = i7gVar.d;
                if (!i7gVar.W) {
                    return true;
                }
                if (i7gVar.d0) {
                    i7gVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                i7gVar.W = false;
                return false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((qt5) this.b).M != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                zg8 zg8Var = (zg8) this.b;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                zg8Var.a.setLayoutAspectRatio(i / i2);
                return;
            case 2:
                cn9 cn9Var = (cn9) this.b;
                cn9Var.j.b("preview surface size changed: view=" + i + "x" + i2);
                cn9Var.f0();
                return;
            case 3:
                return;
            case 4:
                una unaVar = ((vna) this.b).f;
                if (unaVar != null) {
                    synchronized (unaVar.e) {
                        unaVar.f = true;
                        unaVar.h = i;
                        unaVar.n = i2;
                    }
                    return;
                }
                return;
            case 5:
                return;
            case 6:
                lue lueVar = ((nue) this.b).a;
                if (lueVar == null || (handler = lueVar.getHandler()) == null || !lueVar.b.get()) {
                    return;
                }
                handler.sendMessage(handler.obtainMessage(1, i, i2));
                return;
            default:
                return;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        long j;
        long j2;
        float f;
        byte b = 1;
        switch (this.a) {
            case 0:
            case 1:
                break;
            case 2:
                rn9 rn9Var = ((cn9) this.b).v;
                if (rn9Var != null) {
                    long timestamp = surfaceTexture.getTimestamp();
                    long j3 = rn9Var.I1;
                    if (j3 != 0 && timestamp >= j3) {
                        rn9Var.J1 = true;
                    }
                    if (rn9Var.D1) {
                        rn9Var.Q1++;
                        if (timestamp != rn9Var.S1) {
                            rn9Var.R1++;
                        }
                        rn9Var.S1 = timestamp;
                    }
                }
                if (((cn9) this.b).Y) {
                    byte b2 = 0;
                    ((cn9) this.b).Y = false;
                    fn9 fn9Var = ((cn9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    sb.append(((cn9) this.b).n0 ? "DUAL_ACTIVE" : "SEQUENTIAL");
                    sb.append(", totalElapsedMs=");
                    sb.append(cn9.y(((cn9) this.b).J0));
                    fn9Var.b(sb.toString());
                    bp9 bp9Var = (bp9) ((cn9) this.b).k.b;
                    Handler handler = bp9Var.i;
                    ya3 ya3Var = bp9Var.d;
                    Objects.requireNonNull(ya3Var);
                    handler.post(new so9(ya3Var, b2));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp2 = surfaceTexture.getTimestamp();
                cn9 cn9Var = (cn9) this.b;
                if (!cn9Var.C1 && cn9Var.e0) {
                    cn9 cn9Var2 = (cn9) this.b;
                    cn9Var2.C1 = true;
                    bp9 bp9Var2 = (bp9) cn9Var2.k.b;
                    Handler handler2 = bp9Var2.i;
                    ya3 ya3Var2 = bp9Var2.d;
                    Objects.requireNonNull(ya3Var2);
                    handler2.post(new so9(ya3Var2, b));
                }
                cn9 cn9Var3 = (cn9) this.b;
                if (cn9Var3.K0 == 0) {
                    cn9Var3.K0 = elapsedRealtimeNanos;
                    fn9 fn9Var2 = cn9Var3.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((cn9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((cn9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    js5 js5Var = ((cn9) this.b).c;
                    sb2.append(Math.max(1, Math.min(1080, Math.min(js5Var.getWidth(), js5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((cn9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((cn9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((cn9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((cn9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    sb2.append(((cn9) this.b).c.getDisplay() == null ? "unknown" : Float.valueOf(((cn9) this.b).c.getDisplay().getRefreshRate()));
                    fn9Var2.b(sb2.toString());
                }
                cn9 cn9Var4 = (cn9) this.b;
                long j4 = cn9Var4.M0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    cn9Var4.O0++;
                    cn9Var4.P0 += j5;
                    j2 = 1;
                    double d = j5;
                    cn9Var4.Q0 = (d * d) + cn9Var4.Q0;
                    long j6 = cn9Var4.R0;
                    if (j6 == 0 || j5 < j6) {
                        cn9Var4.R0 = j5;
                    }
                    cn9Var4.S0 = Math.max(cn9Var4.S0, j5);
                    if (j5 > 50000000) {
                        cn9Var4.T0++;
                    }
                    if (j5 > 100000000) {
                        cn9Var4.U0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                cn9 cn9Var5 = (cn9) this.b;
                cn9Var5.M0 = elapsedRealtimeNanos;
                long j7 = cn9Var5.N0;
                if (timestamp2 > j7) {
                    if (cn9Var5.W0 == j) {
                        cn9Var5.W0 = timestamp2;
                    }
                    cn9Var5.X0 = timestamp2;
                    cn9Var5.V0 += j2;
                } else if (j7 != j) {
                    cn9Var5.Y0 += j2;
                }
                cn9Var5.N0 = timestamp2;
                cn9Var5.L0 += j2;
                long j8 = elapsedRealtimeNanos - cn9Var5.K0;
                if (j8 >= 5000000000L) {
                    js5 js5Var2 = cn9Var5.c;
                    long j9 = cn9Var5.X0 - cn9Var5.W0;
                    if (j9 > j) {
                        if (cn9Var5.V0 > j2) {
                            f = ((r11 - j2) * 1.0E9f) / j9;
                            cn9Var5.j.b("preview frame delivery: callbackFps=" + ((cn9Var5.L0 * 1.0E9f) / j8) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + cn9.d(cn9Var5.P0, cn9Var5.O0) + ", min=" + (cn9Var5.R0 / 1000000.0f) + ", max=" + (cn9Var5.S0 / 1000000.0f) + ", jitter=" + cn9.Y(cn9Var5.Q0, cn9Var5.P0, cn9Var5.O0) + "}, gaps={over50ms=" + cn9Var5.T0 + ", over100ms=" + cn9Var5.U0 + "}, nonMonotonicTimestamps=" + cn9Var5.Y0 + ", viewState={shown=" + js5Var2.isShown() + ", alpha=" + js5Var2.getAlpha() + ", windowVisibility=" + js5Var2.getWindowVisibility() + "}");
                            cn9Var5.T();
                            cn9Var5.K0 = elapsedRealtimeNanos;
                            break;
                        }
                    }
                    f = 0.0f;
                    cn9Var5.j.b("preview frame delivery: callbackFps=" + ((cn9Var5.L0 * 1.0E9f) / j8) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + cn9.d(cn9Var5.P0, cn9Var5.O0) + ", min=" + (cn9Var5.R0 / 1000000.0f) + ", max=" + (cn9Var5.S0 / 1000000.0f) + ", jitter=" + cn9.Y(cn9Var5.Q0, cn9Var5.P0, cn9Var5.O0) + "}, gaps={over50ms=" + cn9Var5.T0 + ", over100ms=" + cn9Var5.U0 + "}, nonMonotonicTimestamps=" + cn9Var5.Y0 + ", viewState={shown=" + js5Var2.isShown() + ", alpha=" + js5Var2.getAlpha() + ", windowVisibility=" + js5Var2.getWindowVisibility() + "}");
                    cn9Var5.T();
                    cn9Var5.K0 = elapsedRealtimeNanos;
                }
                break;
            case 3:
                vq9 vq9Var = (vq9) this.b;
                if (!vq9Var.x0) {
                    vq9Var.x0 = true;
                    pm.r(vq9Var.P0);
                    vq9Var.w.setVisibility(8);
                    vq9Var.x.setVisibility(8);
                    vq9Var.p();
                    vq9Var.j();
                    break;
                }
                break;
            case 4:
            case 5:
            case 6:
                break;
            default:
                i7g i7gVar = (i7g) this.b;
                if (i7gVar.r == 1) {
                    i7gVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    i7gVar.n.invalidate();
                    break;
                }
                break;
        }
    }

    private final void e(SurfaceTexture surfaceTexture) {
    }

    private final void f(SurfaceTexture surfaceTexture) {
    }

    private final void g(SurfaceTexture surfaceTexture) {
    }

    private final void h(SurfaceTexture surfaceTexture) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void a(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void b(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void c(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void d(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
