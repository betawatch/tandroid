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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class uy5 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uy5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [rzb] */
    /* JADX WARN: Type inference failed for: r7v0, types: [rzb] */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Object[] objArr = 0;
        final byte b = 1;
        switch (this.a) {
            case 0:
                wy5 wy5Var = (wy5) this.b;
                if (wy5Var.J == null && surfaceTexture != null) {
                    wy5Var.J = new vy5(wy5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    wy5Var.J.postRunnable(new ya5(this, (byte) 22));
                    vy5 vy5Var = wy5Var.J;
                    vy5Var.postRunnable(vy5Var.x);
                    break;
                }
                break;
            case 1:
                xo8 xo8Var = (xo8) this.b;
                EglRenderer eglRenderer = xo8Var.a;
                if (!xo8Var.c && xo8Var.b != surfaceTexture) {
                    xo8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    break;
                }
                break;
            case 2:
                ky9 ky9Var = (ky9) this.b;
                ky9Var.j.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = ky9Var.n;
                if (ky9Var.U && handler != null && ky9Var.c.isAvailable()) {
                    handler.post(new zx9(ky9Var, b));
                    break;
                }
                break;
            case 3:
                c1b c1bVar = (c1b) this.b;
                if (c1bVar.f == null) {
                    b1b b1bVar = new b1b(c1bVar, surfaceTexture, i, i2, new a1b(c1bVar, (byte) 1));
                    c1bVar.f = b1bVar;
                    b1bVar.start();
                    break;
                }
                break;
            case 4:
                ((qzb) this.b).c.a(surfaceTexture, true);
                break;
            case 5:
                final wzb wzbVar = (wzb) this.b;
                ArrayList arrayList = wzbVar.c;
                uzb uzbVar = wzbVar.a;
                if (uzbVar != null) {
                    uzbVar.g();
                    wzbVar.a = null;
                }
                final Object[] objArr2 = objArr == true ? 1 : 0;
                uzb uzbVar2 = new uzb(surfaceTexture, new Runnable() { // from class: rzb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr2;
                        wzb wzbVar2 = wzbVar;
                        switch (b2) {
                            case 0:
                                wzbVar2.invalidate();
                                break;
                            default:
                                Boolean bool = wzb.f;
                                Runnable runnable = wzbVar2.d;
                                if (runnable != null) {
                                    wzbVar2.e = true;
                                    wzbVar2.d = null;
                                    wzb.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, new Runnable() { // from class: rzb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        wzb wzbVar2 = wzbVar;
                        switch (b2) {
                            case 0:
                                wzbVar2.invalidate();
                                break;
                            default:
                                Boolean bool = wzb.f;
                                Runnable runnable = wzbVar2.d;
                                if (runnable != null) {
                                    wzbVar2.e = true;
                                    wzbVar2.d = null;
                                    wzb.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, i, i2);
                wzbVar.a = uzbVar2;
                uzbVar2.a = b64.k(wzbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        vzb vzbVar = (vzb) arrayList.get(i3);
                        Bitmap bitmap = vzbVar.e;
                        if (bitmap != null) {
                            wzbVar.a.c(vzbVar.f, bitmap, vzbVar.c, vzbVar.d);
                        } else {
                            ArrayList arrayList2 = vzbVar.b;
                            uzb uzbVar3 = wzbVar.a;
                            if (arrayList2 != null) {
                                uzbVar3.d(arrayList2, vzbVar.d);
                            } else {
                                uzbVar3.b(vzbVar.g, vzbVar.a, vzbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(wzbVar.b);
                    break;
                }
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                wy5 wy5Var = (wy5) this.b;
                vy5 vy5Var = wy5Var.J;
                if (vy5Var != null) {
                    vy5Var.postRunnable(new ya5(vy5Var, (byte) 24));
                    wy5Var.J = null;
                }
                return true;
            case 2:
                ((ky9) this.b).j.b("preview surface destroyed: active=" + ((ky9) this.b).U);
                if (((ky9) this.b).U) {
                    ((ky9) this.b).N(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                }
            case 1:
                return true;
            case 3:
                b1b b1bVar = ((c1b) this.b).f;
                if (b1bVar != null) {
                    b1bVar.a = false;
                    ((c1b) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((qzb) this.b).c.f(null, true);
                return false;
            case 5:
                wzb wzbVar = (wzb) this.b;
                uzb uzbVar = wzbVar.a;
                if (uzbVar != null) {
                    uzbVar.g();
                    wzbVar.a = null;
                }
                Runnable runnable = wzbVar.d;
                if (runnable != null) {
                    wzbVar.d = null;
                    wzb.b(runnable);
                }
                return false;
            default:
                tcd tcdVar = (tcd) this.b;
                TextureView textureView = tcdVar.d;
                if (!tcdVar.T) {
                    return true;
                }
                if (tcdVar.a0) {
                    tcdVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                tcdVar.T = false;
                return false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((wy5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                xo8 xo8Var = (xo8) this.b;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                xo8Var.a.setLayoutAspectRatio(i / i2);
                return;
            case 2:
                ky9 ky9Var = (ky9) this.b;
                ky9Var.j.b("preview surface size changed: view=" + i + "x" + i2);
                ky9Var.c0();
                return;
            case 3:
                b1b b1bVar = ((c1b) this.b).f;
                if (b1bVar != null) {
                    synchronized (b1bVar.e) {
                        b1bVar.f = true;
                        b1bVar.h = i;
                        b1bVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                uzb uzbVar = ((wzb) this.b).a;
                if (uzbVar == null || (handler = uzbVar.getHandler()) == null || !uzbVar.b.get()) {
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
                if (((ky9) this.b).X) {
                    ((ky9) this.b).X = false;
                    oy9 oy9Var = ((ky9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    sb.append(((ky9) this.b).m0 ? "DUAL_ACTIVE" : "SEQUENTIAL");
                    sb.append(", totalElapsedMs=");
                    sb.append(ky9.y(((ky9) this.b).H0));
                    oy9Var.b(sb.toString());
                    c0a c0aVar = (c0a) ((ky9) this.b).k.b;
                    Handler handler = c0aVar.i;
                    pr4 pr4Var = c0aVar.d;
                    Objects.requireNonNull(pr4Var);
                    handler.post(new gx9(pr4Var, (byte) 3));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                ky9 ky9Var = (ky9) this.b;
                if (ky9Var.I0 == 0) {
                    ky9Var.I0 = elapsedRealtimeNanos;
                    oy9 oy9Var2 = ky9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((ky9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((ky9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    rx5 rx5Var = ((ky9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(rx5Var.getWidth(), rx5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((ky9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((ky9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((ky9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((ky9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    sb2.append(((ky9) this.b).c.getDisplay() == null ? "unknown" : Float.valueOf(((ky9) this.b).c.getDisplay().getRefreshRate()));
                    oy9Var2.b(sb2.toString());
                }
                ky9 ky9Var2 = (ky9) this.b;
                long j3 = ky9Var2.K0;
                if (j3 != 0) {
                    long j4 = elapsedRealtimeNanos - j3;
                    j = 0;
                    ky9Var2.M0++;
                    ky9Var2.N0 += j4;
                    j2 = 1;
                    double d = j4;
                    ky9Var2.O0 = (d * d) + ky9Var2.O0;
                    long j5 = ky9Var2.P0;
                    if (j5 == 0 || j4 < j5) {
                        ky9Var2.P0 = j4;
                    }
                    ky9Var2.Q0 = Math.max(ky9Var2.Q0, j4);
                    if (j4 > 50000000) {
                        ky9Var2.R0++;
                    }
                    if (j4 > 100000000) {
                        ky9Var2.S0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                ky9 ky9Var3 = (ky9) this.b;
                ky9Var3.K0 = elapsedRealtimeNanos;
                long j6 = ky9Var3.L0;
                if (timestamp > j6) {
                    if (ky9Var3.U0 == j) {
                        ky9Var3.U0 = timestamp;
                    }
                    ky9Var3.V0 = timestamp;
                    ky9Var3.T0 += j2;
                } else if (j6 != j) {
                    ky9Var3.W0 += j2;
                }
                ky9Var3.L0 = timestamp;
                ky9Var3.J0 += j2;
                long j7 = elapsedRealtimeNanos - ky9Var3.I0;
                if (j7 >= 5000000000L) {
                    rx5 rx5Var2 = ky9Var3.c;
                    long j8 = ky9Var3.V0 - ky9Var3.U0;
                    if (j8 > j) {
                        if (ky9Var3.T0 > j2) {
                            f = ((r11 - j2) * 1.0E9f) / j8;
                            ky9Var3.j.b("preview frame delivery: callbackFps=" + ((ky9Var3.J0 * 1.0E9f) / j7) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + ky9.d(ky9Var3.N0, ky9Var3.M0) + ", min=" + (ky9Var3.P0 / 1000000.0f) + ", max=" + (ky9Var3.Q0 / 1000000.0f) + ", jitter=" + ky9.V(ky9Var3.O0, ky9Var3.N0, ky9Var3.M0) + "}, gaps={over50ms=" + ky9Var3.R0 + ", over100ms=" + ky9Var3.S0 + "}, nonMonotonicTimestamps=" + ky9Var3.W0 + ", viewState={shown=" + rx5Var2.isShown() + ", alpha=" + rx5Var2.getAlpha() + ", windowVisibility=" + rx5Var2.getWindowVisibility() + "}");
                            ky9Var3.P();
                            ky9Var3.I0 = elapsedRealtimeNanos;
                            break;
                        }
                    }
                    f = 0.0f;
                    ky9Var3.j.b("preview frame delivery: callbackFps=" + ((ky9Var3.J0 * 1.0E9f) / j7) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + ky9.d(ky9Var3.N0, ky9Var3.M0) + ", min=" + (ky9Var3.P0 / 1000000.0f) + ", max=" + (ky9Var3.Q0 / 1000000.0f) + ", jitter=" + ky9.V(ky9Var3.O0, ky9Var3.N0, ky9Var3.M0) + "}, gaps={over50ms=" + ky9Var3.R0 + ", over100ms=" + ky9Var3.S0 + "}, nonMonotonicTimestamps=" + ky9Var3.W0 + ", viewState={shown=" + rx5Var2.isShown() + ", alpha=" + rx5Var2.getAlpha() + ", windowVisibility=" + rx5Var2.getWindowVisibility() + "}");
                    ky9Var3.P();
                    ky9Var3.I0 = elapsedRealtimeNanos;
                }
                break;
            case 3:
            case 4:
            case 5:
                break;
            default:
                tcd tcdVar = (tcd) this.b;
                if (tcdVar.r == 1) {
                    tcdVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    tcdVar.n.invalidate();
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
