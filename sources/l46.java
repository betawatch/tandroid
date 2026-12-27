// default package

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.TextureView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.webrtc.EglRenderer;
import org.webrtc.ThreadUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l46 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l46(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [sqd] */
    /* JADX WARN: Type inference failed for: r7v0, types: [sqd] */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Object[] objArr = 0;
        final byte b = 1;
        switch (this.a) {
            case 0:
                o46 o46Var = (o46) this.b;
                if (o46Var.M == null && surfaceTexture != null) {
                    o46Var.M = new n46(o46Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    o46Var.M.postRunnable(new lb5(this, (byte) 28));
                    n46 n46Var = o46Var.M;
                    n46Var.postRunnable(n46Var.x);
                    break;
                }
                break;
            case 1:
                fv8 fv8Var = (fv8) this.b;
                EglRenderer eglRenderer = fv8Var.a;
                if (!fv8Var.c && fv8Var.b != surfaceTexture) {
                    fv8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    break;
                }
                break;
            case 2:
                w4a w4aVar = (w4a) this.b;
                w4aVar.j.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = w4aVar.n;
                if (w4aVar.V && handler != null && w4aVar.c.isAvailable()) {
                    handler.post(new k4a(w4aVar, b));
                    break;
                }
                break;
            case 3:
                q8b q8bVar = (q8b) this.b;
                if (q8bVar.f == null) {
                    p8b p8bVar = new p8b(q8bVar, surfaceTexture, i, i2, new o8b(q8bVar, (byte) 1));
                    q8bVar.f = p8bVar;
                    p8bVar.start();
                    break;
                }
                break;
            case 4:
                ((rqd) this.b).c.a(surfaceTexture, true);
                break;
            case 5:
                final xqd xqdVar = (xqd) this.b;
                ArrayList arrayList = xqdVar.c;
                vqd vqdVar = xqdVar.a;
                if (vqdVar != null) {
                    vqdVar.g();
                    xqdVar.a = null;
                }
                final Object[] objArr2 = objArr == true ? 1 : 0;
                vqd vqdVar2 = new vqd(surfaceTexture, new Runnable() { // from class: sqd
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr2;
                        xqd xqdVar2 = xqdVar;
                        switch (b2) {
                            case 0:
                                xqdVar2.invalidate();
                                break;
                            default:
                                Boolean bool = xqd.f;
                                Runnable runnable = xqdVar2.d;
                                if (runnable != null) {
                                    xqdVar2.e = true;
                                    xqdVar2.d = null;
                                    xqd.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, new Runnable() { // from class: sqd
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        xqd xqdVar2 = xqdVar;
                        switch (b2) {
                            case 0:
                                xqdVar2.invalidate();
                                break;
                            default:
                                Boolean bool = xqd.f;
                                Runnable runnable = xqdVar2.d;
                                if (runnable != null) {
                                    xqdVar2.e = true;
                                    xqdVar2.d = null;
                                    xqd.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, i, i2);
                xqdVar.a = vqdVar2;
                vqdVar2.a = x94.l(xqdVar.getContext()).i();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        wqd wqdVar = (wqd) arrayList.get(i3);
                        Bitmap bitmap = wqdVar.e;
                        if (bitmap != null) {
                            xqdVar.a.c(wqdVar.f, bitmap, wqdVar.c, wqdVar.d);
                        } else {
                            ArrayList arrayList2 = wqdVar.b;
                            vqd vqdVar3 = xqdVar.a;
                            if (arrayList2 != null) {
                                vqdVar3.d(arrayList2, wqdVar.d);
                            } else {
                                vqdVar3.b(wqdVar.g, wqdVar.a, wqdVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(xqdVar.b);
                    break;
                }
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        byte b = 0;
        switch (this.a) {
            case 0:
                o46 o46Var = (o46) this.b;
                n46 n46Var = o46Var.M;
                if (n46Var != null) {
                    n46Var.postRunnable(new m46(n46Var, b));
                    o46Var.M = null;
                }
                return true;
            case 2:
                ((w4a) this.b).j.b("preview surface destroyed: active=" + ((w4a) this.b).V + ", stopping=" + ((w4a) this.b).Z);
                if (((w4a) this.b).V && !((w4a) this.b).Z) {
                    ((w4a) this.b).R(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                }
                break;
            case 1:
                return true;
            case 3:
                p8b p8bVar = ((q8b) this.b).f;
                if (p8bVar != null) {
                    p8bVar.a = false;
                    ((q8b) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((rqd) this.b).c.f(null, true);
                return false;
            case 5:
                xqd xqdVar = (xqd) this.b;
                vqd vqdVar = xqdVar.a;
                if (vqdVar != null) {
                    vqdVar.g();
                    xqdVar.a = null;
                }
                Runnable runnable = xqdVar.d;
                if (runnable != null) {
                    xqdVar.d = null;
                    xqd.b(runnable);
                }
                return false;
            default:
                p5f p5fVar = (p5f) this.b;
                TextureView textureView = p5fVar.d;
                if (!p5fVar.W) {
                    return true;
                }
                if (p5fVar.d0) {
                    p5fVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                p5fVar.W = false;
                return false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((o46) this.b).M != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                fv8 fv8Var = (fv8) this.b;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                fv8Var.a.setLayoutAspectRatio(i / i2);
                return;
            case 2:
                w4a w4aVar = (w4a) this.b;
                w4aVar.j.b("preview surface size changed: view=" + i + "x" + i2);
                w4aVar.f0();
                return;
            case 3:
                p8b p8bVar = ((q8b) this.b).f;
                if (p8bVar != null) {
                    synchronized (p8bVar.e) {
                        p8bVar.f = true;
                        p8bVar.h = i;
                        p8bVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                vqd vqdVar = ((xqd) this.b).a;
                if (vqdVar == null || (handler = vqdVar.getHandler()) == null || !vqdVar.b.get()) {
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
                m5a m5aVar = ((w4a) this.b).v;
                if (m5aVar != null) {
                    long timestamp = surfaceTexture.getTimestamp();
                    long j3 = m5aVar.I1;
                    if (j3 != 0 && timestamp >= j3) {
                        m5aVar.J1 = true;
                    }
                    if (m5aVar.D1) {
                        m5aVar.Q1++;
                        if (timestamp != m5aVar.S1) {
                            m5aVar.R1++;
                        }
                        m5aVar.S1 = timestamp;
                    }
                }
                if (((w4a) this.b).Y) {
                    byte b2 = 0;
                    ((w4a) this.b).Y = false;
                    z4a z4aVar = ((w4a) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    sb.append(((w4a) this.b).n0 ? "DUAL_ACTIVE" : "SEQUENTIAL");
                    sb.append(", totalElapsedMs=");
                    sb.append(w4a.y(((w4a) this.b).J0));
                    z4aVar.b(sb.toString());
                    y6a y6aVar = (y6a) ((w4a) this.b).k.b;
                    Handler handler = y6aVar.i;
                    hk3 hk3Var = y6aVar.d;
                    Objects.requireNonNull(hk3Var);
                    handler.post(new o6a(hk3Var, b2));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp2 = surfaceTexture.getTimestamp();
                w4a w4aVar = (w4a) this.b;
                if (!w4aVar.C1 && w4aVar.e0) {
                    w4a w4aVar2 = (w4a) this.b;
                    w4aVar2.C1 = true;
                    y6a y6aVar2 = (y6a) w4aVar2.k.b;
                    Handler handler2 = y6aVar2.i;
                    hk3 hk3Var2 = y6aVar2.d;
                    Objects.requireNonNull(hk3Var2);
                    handler2.post(new o6a(hk3Var2, b));
                }
                w4a w4aVar3 = (w4a) this.b;
                if (w4aVar3.K0 == 0) {
                    w4aVar3.K0 = elapsedRealtimeNanos;
                    z4a z4aVar2 = w4aVar3.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((w4a) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((w4a) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    g36 g36Var = ((w4a) this.b).c;
                    sb2.append(Math.max(1, Math.min(1080, Math.min(g36Var.getWidth(), g36Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((w4a) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((w4a) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((w4a) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((w4a) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    sb2.append(((w4a) this.b).c.getDisplay() == null ? "unknown" : Float.valueOf(((w4a) this.b).c.getDisplay().getRefreshRate()));
                    z4aVar2.b(sb2.toString());
                }
                w4a w4aVar4 = (w4a) this.b;
                long j4 = w4aVar4.M0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    w4aVar4.O0++;
                    w4aVar4.P0 += j5;
                    j2 = 1;
                    double d = j5;
                    w4aVar4.Q0 = (d * d) + w4aVar4.Q0;
                    long j6 = w4aVar4.R0;
                    if (j6 == 0 || j5 < j6) {
                        w4aVar4.R0 = j5;
                    }
                    w4aVar4.S0 = Math.max(w4aVar4.S0, j5);
                    if (j5 > 50000000) {
                        w4aVar4.T0++;
                    }
                    if (j5 > 100000000) {
                        w4aVar4.U0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                w4a w4aVar5 = (w4a) this.b;
                w4aVar5.M0 = elapsedRealtimeNanos;
                long j7 = w4aVar5.N0;
                if (timestamp2 > j7) {
                    if (w4aVar5.W0 == j) {
                        w4aVar5.W0 = timestamp2;
                    }
                    w4aVar5.X0 = timestamp2;
                    w4aVar5.V0 += j2;
                } else if (j7 != j) {
                    w4aVar5.Y0 += j2;
                }
                w4aVar5.N0 = timestamp2;
                w4aVar5.L0 += j2;
                long j8 = elapsedRealtimeNanos - w4aVar5.K0;
                if (j8 >= 5000000000L) {
                    g36 g36Var2 = w4aVar5.c;
                    long j9 = w4aVar5.X0 - w4aVar5.W0;
                    if (j9 > j) {
                        if (w4aVar5.V0 > j2) {
                            f = ((r11 - j2) * 1.0E9f) / j9;
                            w4aVar5.j.b("preview frame delivery: callbackFps=" + ((w4aVar5.L0 * 1.0E9f) / j8) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + w4a.d(w4aVar5.P0, w4aVar5.O0) + ", min=" + (w4aVar5.R0 / 1000000.0f) + ", max=" + (w4aVar5.S0 / 1000000.0f) + ", jitter=" + w4a.Y(w4aVar5.Q0, w4aVar5.P0, w4aVar5.O0) + "}, gaps={over50ms=" + w4aVar5.T0 + ", over100ms=" + w4aVar5.U0 + "}, nonMonotonicTimestamps=" + w4aVar5.Y0 + ", viewState={shown=" + g36Var2.isShown() + ", alpha=" + g36Var2.getAlpha() + ", windowVisibility=" + g36Var2.getWindowVisibility() + "}");
                            w4aVar5.T();
                            w4aVar5.K0 = elapsedRealtimeNanos;
                            break;
                        }
                    }
                    f = 0.0f;
                    w4aVar5.j.b("preview frame delivery: callbackFps=" + ((w4aVar5.L0 * 1.0E9f) / j8) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + w4a.d(w4aVar5.P0, w4aVar5.O0) + ", min=" + (w4aVar5.R0 / 1000000.0f) + ", max=" + (w4aVar5.S0 / 1000000.0f) + ", jitter=" + w4a.Y(w4aVar5.Q0, w4aVar5.P0, w4aVar5.O0) + "}, gaps={over50ms=" + w4aVar5.T0 + ", over100ms=" + w4aVar5.U0 + "}, nonMonotonicTimestamps=" + w4aVar5.Y0 + ", viewState={shown=" + g36Var2.isShown() + ", alpha=" + g36Var2.getAlpha() + ", windowVisibility=" + g36Var2.getWindowVisibility() + "}");
                    w4aVar5.T();
                    w4aVar5.K0 = elapsedRealtimeNanos;
                }
                break;
            case 3:
            case 4:
            case 5:
                break;
            default:
                p5f p5fVar = (p5f) this.b;
                if (p5fVar.r == 1) {
                    p5fVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    p5fVar.n.invalidate();
                    break;
                }
                break;
        }
    }

    private final void d(SurfaceTexture surfaceTexture) {
    }

    private final void e(SurfaceTexture surfaceTexture) {
    }

    private final void f(SurfaceTexture surfaceTexture) {
    }

    private final void g(SurfaceTexture surfaceTexture) {
    }

    private final void h(SurfaceTexture surfaceTexture) {
    }

    private final void a(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void b(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void c(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
