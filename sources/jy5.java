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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jy5 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jy5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kxb] */
    /* JADX WARN: Type inference failed for: r7v0, types: [kxb] */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Object[] objArr = 0;
        final byte b = 1;
        switch (this.a) {
            case 0:
                ly5 ly5Var = (ly5) this.b;
                if (ly5Var.J == null && surfaceTexture != null) {
                    ly5Var.J = new ky5(ly5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    ly5Var.J.postRunnable(new ra5(this, (byte) 23));
                    ky5 ky5Var = ly5Var.J;
                    ky5Var.postRunnable(ky5Var.x);
                    break;
                }
                break;
            case 1:
                hn8 hn8Var = (hn8) this.b;
                EglRenderer eglRenderer = hn8Var.a;
                if (!hn8Var.c && hn8Var.b != surfaceTexture) {
                    hn8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    break;
                }
                break;
            case 2:
                pw9 pw9Var = (pw9) this.b;
                pw9Var.j.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = pw9Var.n;
                if (pw9Var.U && handler != null && pw9Var.c.isAvailable()) {
                    handler.post(new fw9(pw9Var, b));
                    break;
                }
                break;
            case 3:
                eza ezaVar = (eza) this.b;
                if (ezaVar.f == null) {
                    dza dzaVar = new dza(ezaVar, surfaceTexture, i, i2, new cza(ezaVar, (byte) 1));
                    ezaVar.f = dzaVar;
                    dzaVar.start();
                    break;
                }
                break;
            case 4:
                ((jxb) this.b).c.a(surfaceTexture, true);
                break;
            case 5:
                final pxb pxbVar = (pxb) this.b;
                ArrayList arrayList = pxbVar.c;
                nxb nxbVar = pxbVar.a;
                if (nxbVar != null) {
                    nxbVar.g();
                    pxbVar.a = null;
                }
                final Object[] objArr2 = objArr == true ? 1 : 0;
                nxb nxbVar2 = new nxb(surfaceTexture, new Runnable() { // from class: kxb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr2;
                        pxb pxbVar2 = pxbVar;
                        switch (b2) {
                            case 0:
                                pxbVar2.invalidate();
                                break;
                            default:
                                Boolean bool = pxb.f;
                                Runnable runnable = pxbVar2.d;
                                if (runnable != null) {
                                    pxbVar2.e = true;
                                    pxbVar2.d = null;
                                    pxb.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, new Runnable() { // from class: kxb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        pxb pxbVar2 = pxbVar;
                        switch (b2) {
                            case 0:
                                pxbVar2.invalidate();
                                break;
                            default:
                                Boolean bool = pxb.f;
                                Runnable runnable = pxbVar2.d;
                                if (runnable != null) {
                                    pxbVar2.e = true;
                                    pxbVar2.d = null;
                                    pxb.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, i, i2);
                pxbVar.a = nxbVar2;
                nxbVar2.a = d64.k(pxbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        oxb oxbVar = (oxb) arrayList.get(i3);
                        Bitmap bitmap = oxbVar.e;
                        if (bitmap != null) {
                            pxbVar.a.c(oxbVar.f, bitmap, oxbVar.c, oxbVar.d);
                        } else {
                            ArrayList arrayList2 = oxbVar.b;
                            nxb nxbVar3 = pxbVar.a;
                            if (arrayList2 != null) {
                                nxbVar3.d(arrayList2, oxbVar.d);
                            } else {
                                nxbVar3.b(oxbVar.g, oxbVar.a, oxbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(pxbVar.b);
                    break;
                }
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                ly5 ly5Var = (ly5) this.b;
                ky5 ky5Var = ly5Var.J;
                if (ky5Var != null) {
                    ky5Var.postRunnable(new ra5(ky5Var, (byte) 25));
                    ly5Var.J = null;
                }
                return true;
            case 2:
                ((pw9) this.b).j.b("preview surface destroyed: active=" + ((pw9) this.b).U);
                if (((pw9) this.b).U) {
                    ((pw9) this.b).N(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                }
            case 1:
                return true;
            case 3:
                dza dzaVar = ((eza) this.b).f;
                if (dzaVar != null) {
                    dzaVar.a = false;
                    ((eza) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((jxb) this.b).c.f(null, true);
                return false;
            case 5:
                pxb pxbVar = (pxb) this.b;
                nxb nxbVar = pxbVar.a;
                if (nxbVar != null) {
                    nxbVar.g();
                    pxbVar.a = null;
                }
                Runnable runnable = pxbVar.d;
                if (runnable != null) {
                    pxbVar.d = null;
                    pxb.b(runnable);
                }
                return false;
            default:
                o9d o9dVar = (o9d) this.b;
                TextureView textureView = o9dVar.d;
                if (!o9dVar.T) {
                    return true;
                }
                if (o9dVar.a0) {
                    o9dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                o9dVar.T = false;
                return false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((ly5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                hn8 hn8Var = (hn8) this.b;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                hn8Var.a.setLayoutAspectRatio(i / i2);
                return;
            case 2:
                pw9 pw9Var = (pw9) this.b;
                pw9Var.j.b("preview surface size changed: view=" + i + "x" + i2);
                pw9Var.c0();
                return;
            case 3:
                dza dzaVar = ((eza) this.b).f;
                if (dzaVar != null) {
                    synchronized (dzaVar.e) {
                        dzaVar.f = true;
                        dzaVar.h = i;
                        dzaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                nxb nxbVar = ((pxb) this.b).a;
                if (nxbVar == null || (handler = nxbVar.getHandler()) == null || !nxbVar.b.get()) {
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
        switch (this.a) {
            case 0:
            case 1:
                break;
            case 2:
                if (((pw9) this.b).X) {
                    ((pw9) this.b).X = false;
                    tw9 tw9Var = ((pw9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    sb.append(((pw9) this.b).m0 ? "DUAL_ACTIVE" : "SEQUENTIAL");
                    sb.append(", totalElapsedMs=");
                    sb.append(pw9.y(((pw9) this.b).H0));
                    tw9Var.b(sb.toString());
                    iy9 iy9Var = (iy9) ((pw9) this.b).k.b;
                    Handler handler = iy9Var.i;
                    xl4 xl4Var = iy9Var.d;
                    Objects.requireNonNull(xl4Var);
                    handler.post(new du9(xl4Var, (byte) 4));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                pw9 pw9Var = (pw9) this.b;
                if (pw9Var.I0 == 0) {
                    pw9Var.I0 = elapsedRealtimeNanos;
                    tw9 tw9Var2 = pw9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((pw9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((pw9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    gx5 gx5Var = ((pw9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(gx5Var.getWidth(), gx5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((pw9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((pw9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((pw9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((pw9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    sb2.append(((pw9) this.b).c.getDisplay() == null ? "unknown" : Float.valueOf(((pw9) this.b).c.getDisplay().getRefreshRate()));
                    tw9Var2.b(sb2.toString());
                }
                pw9 pw9Var2 = (pw9) this.b;
                long j3 = pw9Var2.K0;
                if (j3 != 0) {
                    long j4 = elapsedRealtimeNanos - j3;
                    j = 0;
                    pw9Var2.M0++;
                    pw9Var2.N0 += j4;
                    j2 = 1;
                    double d = j4;
                    pw9Var2.O0 = (d * d) + pw9Var2.O0;
                    long j5 = pw9Var2.P0;
                    if (j5 == 0 || j4 < j5) {
                        pw9Var2.P0 = j4;
                    }
                    pw9Var2.Q0 = Math.max(pw9Var2.Q0, j4);
                    if (j4 > 50000000) {
                        pw9Var2.R0++;
                    }
                    if (j4 > 100000000) {
                        pw9Var2.S0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                pw9 pw9Var3 = (pw9) this.b;
                pw9Var3.K0 = elapsedRealtimeNanos;
                long j6 = pw9Var3.L0;
                if (timestamp > j6) {
                    if (pw9Var3.U0 == j) {
                        pw9Var3.U0 = timestamp;
                    }
                    pw9Var3.V0 = timestamp;
                    pw9Var3.T0 += j2;
                } else if (j6 != j) {
                    pw9Var3.W0 += j2;
                }
                pw9Var3.L0 = timestamp;
                pw9Var3.J0 += j2;
                long j7 = elapsedRealtimeNanos - pw9Var3.I0;
                if (j7 >= 5000000000L) {
                    gx5 gx5Var2 = pw9Var3.c;
                    long j8 = pw9Var3.V0 - pw9Var3.U0;
                    if (j8 > j) {
                        if (pw9Var3.T0 > j2) {
                            f = ((r11 - j2) * 1.0E9f) / j8;
                            pw9Var3.j.b("preview frame delivery: callbackFps=" + ((pw9Var3.J0 * 1.0E9f) / j7) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + pw9.d(pw9Var3.N0, pw9Var3.M0) + ", min=" + (pw9Var3.P0 / 1000000.0f) + ", max=" + (pw9Var3.Q0 / 1000000.0f) + ", jitter=" + pw9.V(pw9Var3.O0, pw9Var3.N0, pw9Var3.M0) + "}, gaps={over50ms=" + pw9Var3.R0 + ", over100ms=" + pw9Var3.S0 + "}, nonMonotonicTimestamps=" + pw9Var3.W0 + ", viewState={shown=" + gx5Var2.isShown() + ", alpha=" + gx5Var2.getAlpha() + ", windowVisibility=" + gx5Var2.getWindowVisibility() + "}");
                            pw9Var3.P();
                            pw9Var3.I0 = elapsedRealtimeNanos;
                            break;
                        }
                    }
                    f = 0.0f;
                    pw9Var3.j.b("preview frame delivery: callbackFps=" + ((pw9Var3.J0 * 1.0E9f) / j7) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + pw9.d(pw9Var3.N0, pw9Var3.M0) + ", min=" + (pw9Var3.P0 / 1000000.0f) + ", max=" + (pw9Var3.Q0 / 1000000.0f) + ", jitter=" + pw9.V(pw9Var3.O0, pw9Var3.N0, pw9Var3.M0) + "}, gaps={over50ms=" + pw9Var3.R0 + ", over100ms=" + pw9Var3.S0 + "}, nonMonotonicTimestamps=" + pw9Var3.W0 + ", viewState={shown=" + gx5Var2.isShown() + ", alpha=" + gx5Var2.getAlpha() + ", windowVisibility=" + gx5Var2.getWindowVisibility() + "}");
                    pw9Var3.P();
                    pw9Var3.I0 = elapsedRealtimeNanos;
                }
                break;
            case 3:
            case 4:
            case 5:
                break;
            default:
                o9d o9dVar = (o9d) this.b;
                if (o9dVar.r == 1) {
                    o9dVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    o9dVar.n.invalidate();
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
