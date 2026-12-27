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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j46 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j46(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [jpd] */
    /* JADX WARN: Type inference failed for: r7v0, types: [jpd] */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Object[] objArr = 0;
        final byte b = 1;
        switch (this.a) {
            case 0:
                m46 m46Var = (m46) this.b;
                if (m46Var.M == null && surfaceTexture != null) {
                    m46Var.M = new l46(m46Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    m46Var.M.postRunnable(new kb5(this, (byte) 28));
                    l46 l46Var = m46Var.M;
                    l46Var.postRunnable(l46Var.x);
                    break;
                }
                break;
            case 1:
                fu8 fu8Var = (fu8) this.b;
                EglRenderer eglRenderer = fu8Var.a;
                if (!fu8Var.c && fu8Var.b != surfaceTexture) {
                    fu8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    break;
                }
                break;
            case 2:
                x3a x3aVar = (x3a) this.b;
                x3aVar.j.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = x3aVar.n;
                if (x3aVar.V && handler != null && x3aVar.c.isAvailable()) {
                    handler.post(new l3a(x3aVar, b));
                    break;
                }
                break;
            case 3:
                r7b r7bVar = (r7b) this.b;
                if (r7bVar.f == null) {
                    q7b q7bVar = new q7b(r7bVar, surfaceTexture, i, i2, new p7b(r7bVar, (byte) 1));
                    r7bVar.f = q7bVar;
                    q7bVar.start();
                    break;
                }
                break;
            case 4:
                ((ipd) this.b).c.a(surfaceTexture, true);
                break;
            case 5:
                final opd opdVar = (opd) this.b;
                ArrayList arrayList = opdVar.c;
                mpd mpdVar = opdVar.a;
                if (mpdVar != null) {
                    mpdVar.g();
                    opdVar.a = null;
                }
                final Object[] objArr2 = objArr == true ? 1 : 0;
                mpd mpdVar2 = new mpd(surfaceTexture, new Runnable() { // from class: jpd
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr2;
                        opd opdVar2 = opdVar;
                        switch (b2) {
                            case 0:
                                opdVar2.invalidate();
                                break;
                            default:
                                Boolean bool = opd.f;
                                Runnable runnable = opdVar2.d;
                                if (runnable != null) {
                                    opdVar2.e = true;
                                    opdVar2.d = null;
                                    opd.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, new Runnable() { // from class: jpd
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        opd opdVar2 = opdVar;
                        switch (b2) {
                            case 0:
                                opdVar2.invalidate();
                                break;
                            default:
                                Boolean bool = opd.f;
                                Runnable runnable = opdVar2.d;
                                if (runnable != null) {
                                    opdVar2.e = true;
                                    opdVar2.d = null;
                                    opd.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, i, i2);
                opdVar.a = mpdVar2;
                mpdVar2.a = w94.l(opdVar.getContext()).i();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        npd npdVar = (npd) arrayList.get(i3);
                        Bitmap bitmap = npdVar.e;
                        if (bitmap != null) {
                            opdVar.a.c(npdVar.f, bitmap, npdVar.c, npdVar.d);
                        } else {
                            ArrayList arrayList2 = npdVar.b;
                            mpd mpdVar3 = opdVar.a;
                            if (arrayList2 != null) {
                                mpdVar3.d(arrayList2, npdVar.d);
                            } else {
                                mpdVar3.b(npdVar.g, npdVar.a, npdVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(opdVar.b);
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
                m46 m46Var = (m46) this.b;
                l46 l46Var = m46Var.M;
                if (l46Var != null) {
                    l46Var.postRunnable(new k46(l46Var, b));
                    m46Var.M = null;
                }
                return true;
            case 2:
                ((x3a) this.b).j.b("preview surface destroyed: active=" + ((x3a) this.b).V + ", stopping=" + ((x3a) this.b).Z);
                if (((x3a) this.b).V && !((x3a) this.b).Z) {
                    ((x3a) this.b).R(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                }
                break;
            case 1:
                return true;
            case 3:
                q7b q7bVar = ((r7b) this.b).f;
                if (q7bVar != null) {
                    q7bVar.a = false;
                    ((r7b) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((ipd) this.b).c.f(null, true);
                return false;
            case 5:
                opd opdVar = (opd) this.b;
                mpd mpdVar = opdVar.a;
                if (mpdVar != null) {
                    mpdVar.g();
                    opdVar.a = null;
                }
                Runnable runnable = opdVar.d;
                if (runnable != null) {
                    opdVar.d = null;
                    opd.b(runnable);
                }
                return false;
            default:
                a4f a4fVar = (a4f) this.b;
                TextureView textureView = a4fVar.d;
                if (!a4fVar.W) {
                    return true;
                }
                if (a4fVar.d0) {
                    a4fVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                a4fVar.W = false;
                return false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((m46) this.b).M != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                fu8 fu8Var = (fu8) this.b;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                fu8Var.a.setLayoutAspectRatio(i / i2);
                return;
            case 2:
                x3a x3aVar = (x3a) this.b;
                x3aVar.j.b("preview surface size changed: view=" + i + "x" + i2);
                x3aVar.f0();
                return;
            case 3:
                q7b q7bVar = ((r7b) this.b).f;
                if (q7bVar != null) {
                    synchronized (q7bVar.e) {
                        q7bVar.f = true;
                        q7bVar.h = i;
                        q7bVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                mpd mpdVar = ((opd) this.b).a;
                if (mpdVar == null || (handler = mpdVar.getHandler()) == null || !mpdVar.b.get()) {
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
                n4a n4aVar = ((x3a) this.b).v;
                if (n4aVar != null) {
                    long timestamp = surfaceTexture.getTimestamp();
                    long j3 = n4aVar.I1;
                    if (j3 != 0 && timestamp >= j3) {
                        n4aVar.J1 = true;
                    }
                    if (n4aVar.D1) {
                        n4aVar.Q1++;
                        if (timestamp != n4aVar.S1) {
                            n4aVar.R1++;
                        }
                        n4aVar.S1 = timestamp;
                    }
                }
                if (((x3a) this.b).Y) {
                    byte b2 = 0;
                    ((x3a) this.b).Y = false;
                    a4a a4aVar = ((x3a) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    sb.append(((x3a) this.b).n0 ? "DUAL_ACTIVE" : "SEQUENTIAL");
                    sb.append(", totalElapsedMs=");
                    sb.append(x3a.y(((x3a) this.b).J0));
                    a4aVar.b(sb.toString());
                    y5a y5aVar = (y5a) ((x3a) this.b).k.b;
                    Handler handler = y5aVar.i;
                    gk3 gk3Var = y5aVar.d;
                    Objects.requireNonNull(gk3Var);
                    handler.post(new o5a(gk3Var, b2));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp2 = surfaceTexture.getTimestamp();
                x3a x3aVar = (x3a) this.b;
                if (!x3aVar.C1 && x3aVar.e0) {
                    x3a x3aVar2 = (x3a) this.b;
                    x3aVar2.C1 = true;
                    y5a y5aVar2 = (y5a) x3aVar2.k.b;
                    Handler handler2 = y5aVar2.i;
                    gk3 gk3Var2 = y5aVar2.d;
                    Objects.requireNonNull(gk3Var2);
                    handler2.post(new o5a(gk3Var2, b));
                }
                x3a x3aVar3 = (x3a) this.b;
                if (x3aVar3.K0 == 0) {
                    x3aVar3.K0 = elapsedRealtimeNanos;
                    a4a a4aVar2 = x3aVar3.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((x3a) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((x3a) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    e36 e36Var = ((x3a) this.b).c;
                    sb2.append(Math.max(1, Math.min(1080, Math.min(e36Var.getWidth(), e36Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((x3a) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((x3a) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((x3a) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((x3a) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    sb2.append(((x3a) this.b).c.getDisplay() == null ? "unknown" : Float.valueOf(((x3a) this.b).c.getDisplay().getRefreshRate()));
                    a4aVar2.b(sb2.toString());
                }
                x3a x3aVar4 = (x3a) this.b;
                long j4 = x3aVar4.M0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    x3aVar4.O0++;
                    x3aVar4.P0 += j5;
                    j2 = 1;
                    double d = j5;
                    x3aVar4.Q0 = (d * d) + x3aVar4.Q0;
                    long j6 = x3aVar4.R0;
                    if (j6 == 0 || j5 < j6) {
                        x3aVar4.R0 = j5;
                    }
                    x3aVar4.S0 = Math.max(x3aVar4.S0, j5);
                    if (j5 > 50000000) {
                        x3aVar4.T0++;
                    }
                    if (j5 > 100000000) {
                        x3aVar4.U0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                x3a x3aVar5 = (x3a) this.b;
                x3aVar5.M0 = elapsedRealtimeNanos;
                long j7 = x3aVar5.N0;
                if (timestamp2 > j7) {
                    if (x3aVar5.W0 == j) {
                        x3aVar5.W0 = timestamp2;
                    }
                    x3aVar5.X0 = timestamp2;
                    x3aVar5.V0 += j2;
                } else if (j7 != j) {
                    x3aVar5.Y0 += j2;
                }
                x3aVar5.N0 = timestamp2;
                x3aVar5.L0 += j2;
                long j8 = elapsedRealtimeNanos - x3aVar5.K0;
                if (j8 >= 5000000000L) {
                    e36 e36Var2 = x3aVar5.c;
                    long j9 = x3aVar5.X0 - x3aVar5.W0;
                    if (j9 > j) {
                        if (x3aVar5.V0 > j2) {
                            f = ((r11 - j2) * 1.0E9f) / j9;
                            x3aVar5.j.b("preview frame delivery: callbackFps=" + ((x3aVar5.L0 * 1.0E9f) / j8) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + x3a.d(x3aVar5.P0, x3aVar5.O0) + ", min=" + (x3aVar5.R0 / 1000000.0f) + ", max=" + (x3aVar5.S0 / 1000000.0f) + ", jitter=" + x3a.Y(x3aVar5.Q0, x3aVar5.P0, x3aVar5.O0) + "}, gaps={over50ms=" + x3aVar5.T0 + ", over100ms=" + x3aVar5.U0 + "}, nonMonotonicTimestamps=" + x3aVar5.Y0 + ", viewState={shown=" + e36Var2.isShown() + ", alpha=" + e36Var2.getAlpha() + ", windowVisibility=" + e36Var2.getWindowVisibility() + "}");
                            x3aVar5.T();
                            x3aVar5.K0 = elapsedRealtimeNanos;
                            break;
                        }
                    }
                    f = 0.0f;
                    x3aVar5.j.b("preview frame delivery: callbackFps=" + ((x3aVar5.L0 * 1.0E9f) / j8) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + x3a.d(x3aVar5.P0, x3aVar5.O0) + ", min=" + (x3aVar5.R0 / 1000000.0f) + ", max=" + (x3aVar5.S0 / 1000000.0f) + ", jitter=" + x3a.Y(x3aVar5.Q0, x3aVar5.P0, x3aVar5.O0) + "}, gaps={over50ms=" + x3aVar5.T0 + ", over100ms=" + x3aVar5.U0 + "}, nonMonotonicTimestamps=" + x3aVar5.Y0 + ", viewState={shown=" + e36Var2.isShown() + ", alpha=" + e36Var2.getAlpha() + ", windowVisibility=" + e36Var2.getWindowVisibility() + "}");
                    x3aVar5.T();
                    x3aVar5.K0 = elapsedRealtimeNanos;
                }
                break;
            case 3:
            case 4:
            case 5:
                break;
            default:
                a4f a4fVar = (a4f) this.b;
                if (a4fVar.r == 1) {
                    a4fVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    a4fVar.n.invalidate();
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
