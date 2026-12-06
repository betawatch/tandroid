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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fw5 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fw5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [uub] */
    /* JADX WARN: Type inference failed for: r7v0, types: [uub] */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Object[] objArr = 0;
        final byte b = 1;
        switch (this.a) {
            case 0:
                hw5 hw5Var = (hw5) this.b;
                if (hw5Var.J == null && surfaceTexture != null) {
                    hw5Var.J = new gw5(hw5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    hw5Var.J.postRunnable(new dd5(this, (byte) 19));
                    gw5 gw5Var = hw5Var.J;
                    gw5Var.postRunnable(gw5Var.x);
                    break;
                }
                break;
            case 1:
                el8 el8Var = (el8) this.b;
                EglRenderer eglRenderer = el8Var.a;
                if (!el8Var.c && el8Var.b != surfaceTexture) {
                    el8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    break;
                }
                break;
            case 2:
                qu9 qu9Var = (qu9) this.b;
                qu9Var.j.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = qu9Var.n;
                if (qu9Var.U && handler != null && qu9Var.c.isAvailable()) {
                    handler.post(new fu9(qu9Var, b));
                    break;
                }
                break;
            case 3:
                zwa zwaVar = (zwa) this.b;
                if (zwaVar.f == null) {
                    ywa ywaVar = new ywa(zwaVar, surfaceTexture, i, i2, new xwa(zwaVar, (byte) 1));
                    zwaVar.f = ywaVar;
                    ywaVar.start();
                    break;
                }
                break;
            case 4:
                ((tub) this.b).c.a(surfaceTexture, true);
                break;
            case 5:
                final avb avbVar = (avb) this.b;
                ArrayList arrayList = avbVar.c;
                yub yubVar = avbVar.a;
                if (yubVar != null) {
                    yubVar.g();
                    avbVar.a = null;
                }
                final Object[] objArr2 = objArr == true ? 1 : 0;
                yub yubVar2 = new yub(surfaceTexture, new Runnable() { // from class: uub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr2;
                        avb avbVar2 = avbVar;
                        switch (b2) {
                            case 0:
                                avbVar2.invalidate();
                                break;
                            default:
                                Boolean bool = avb.f;
                                Runnable runnable = avbVar2.d;
                                if (runnable != null) {
                                    avbVar2.e = true;
                                    avbVar2.d = null;
                                    avb.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, new Runnable() { // from class: uub
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        avb avbVar2 = avbVar;
                        switch (b2) {
                            case 0:
                                avbVar2.invalidate();
                                break;
                            default:
                                Boolean bool = avb.f;
                                Runnable runnable = avbVar2.d;
                                if (runnable != null) {
                                    avbVar2.e = true;
                                    avbVar2.d = null;
                                    avb.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, i, i2);
                avbVar.a = yubVar2;
                yubVar2.a = k54.l(avbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        zub zubVar = (zub) arrayList.get(i3);
                        Bitmap bitmap = zubVar.e;
                        if (bitmap != null) {
                            avbVar.a.c(zubVar.f, bitmap, zubVar.c, zubVar.d);
                        } else {
                            ArrayList arrayList2 = zubVar.b;
                            yub yubVar3 = avbVar.a;
                            if (arrayList2 != null) {
                                yubVar3.d(arrayList2, zubVar.d);
                            } else {
                                yubVar3.b(zubVar.g, zubVar.a, zubVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(avbVar.b);
                    break;
                }
                break;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                hw5 hw5Var = (hw5) this.b;
                gw5 gw5Var = hw5Var.J;
                if (gw5Var != null) {
                    gw5Var.postRunnable(new dd5(gw5Var, (byte) 21));
                    hw5Var.J = null;
                }
                return true;
            case 2:
                ((qu9) this.b).j.b("preview surface destroyed: active=" + ((qu9) this.b).U);
                if (((qu9) this.b).U) {
                    ((qu9) this.b).N(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                }
            case 1:
                return true;
            case 3:
                ywa ywaVar = ((zwa) this.b).f;
                if (ywaVar != null) {
                    ywaVar.a = false;
                    ((zwa) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((tub) this.b).c.f(null, true);
                return false;
            case 5:
                avb avbVar = (avb) this.b;
                yub yubVar = avbVar.a;
                if (yubVar != null) {
                    yubVar.g();
                    avbVar.a = null;
                }
                Runnable runnable = avbVar.d;
                if (runnable != null) {
                    avbVar.d = null;
                    avb.b(runnable);
                }
                return false;
            default:
                v6d v6dVar = (v6d) this.b;
                TextureView textureView = v6dVar.d;
                if (!v6dVar.T) {
                    return true;
                }
                if (v6dVar.a0) {
                    v6dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                v6dVar.T = false;
                return false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((hw5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                el8 el8Var = (el8) this.b;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                el8Var.a.setLayoutAspectRatio(i / i2);
                return;
            case 2:
                qu9 qu9Var = (qu9) this.b;
                qu9Var.j.b("preview surface size changed: view=" + i + "x" + i2);
                qu9Var.c0();
                return;
            case 3:
                ywa ywaVar = ((zwa) this.b).f;
                if (ywaVar != null) {
                    synchronized (ywaVar.e) {
                        ywaVar.f = true;
                        ywaVar.h = i;
                        ywaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                yub yubVar = ((avb) this.b).a;
                if (yubVar == null || (handler = yubVar.getHandler()) == null || !yubVar.b.get()) {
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
                if (((qu9) this.b).X) {
                    ((qu9) this.b).X = false;
                    uu9 uu9Var = ((qu9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    sb.append(((qu9) this.b).m0 ? "DUAL_ACTIVE" : "SEQUENTIAL");
                    sb.append(", totalElapsedMs=");
                    sb.append(qu9.y(((qu9) this.b).H0));
                    uu9Var.b(sb.toString());
                    jw9 jw9Var = (jw9) ((qu9) this.b).k.b;
                    Handler handler = jw9Var.i;
                    kt4 kt4Var = jw9Var.d;
                    Objects.requireNonNull(kt4Var);
                    handler.post(new u79(kt4Var, (byte) 26));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                qu9 qu9Var = (qu9) this.b;
                if (qu9Var.I0 == 0) {
                    qu9Var.I0 = elapsedRealtimeNanos;
                    uu9 uu9Var2 = qu9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((qu9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((qu9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    dv5 dv5Var = ((qu9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(dv5Var.getWidth(), dv5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((qu9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((qu9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((qu9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((qu9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    sb2.append(((qu9) this.b).c.getDisplay() == null ? "unknown" : Float.valueOf(((qu9) this.b).c.getDisplay().getRefreshRate()));
                    uu9Var2.b(sb2.toString());
                }
                qu9 qu9Var2 = (qu9) this.b;
                long j3 = qu9Var2.K0;
                if (j3 != 0) {
                    long j4 = elapsedRealtimeNanos - j3;
                    j = 0;
                    qu9Var2.M0++;
                    qu9Var2.N0 += j4;
                    j2 = 1;
                    double d = j4;
                    qu9Var2.O0 = (d * d) + qu9Var2.O0;
                    long j5 = qu9Var2.P0;
                    if (j5 == 0 || j4 < j5) {
                        qu9Var2.P0 = j4;
                    }
                    qu9Var2.Q0 = Math.max(qu9Var2.Q0, j4);
                    if (j4 > 50000000) {
                        qu9Var2.R0++;
                    }
                    if (j4 > 100000000) {
                        qu9Var2.S0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                qu9 qu9Var3 = (qu9) this.b;
                qu9Var3.K0 = elapsedRealtimeNanos;
                long j6 = qu9Var3.L0;
                if (timestamp > j6) {
                    if (qu9Var3.U0 == j) {
                        qu9Var3.U0 = timestamp;
                    }
                    qu9Var3.V0 = timestamp;
                    qu9Var3.T0 += j2;
                } else if (j6 != j) {
                    qu9Var3.W0 += j2;
                }
                qu9Var3.L0 = timestamp;
                qu9Var3.J0 += j2;
                long j7 = elapsedRealtimeNanos - qu9Var3.I0;
                if (j7 >= 5000000000L) {
                    dv5 dv5Var2 = qu9Var3.c;
                    long j8 = qu9Var3.V0 - qu9Var3.U0;
                    if (j8 > j) {
                        if (qu9Var3.T0 > j2) {
                            f = ((r11 - j2) * 1.0E9f) / j8;
                            qu9Var3.j.b("preview frame delivery: callbackFps=" + ((qu9Var3.J0 * 1.0E9f) / j7) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + qu9.d(qu9Var3.N0, qu9Var3.M0) + ", min=" + (qu9Var3.P0 / 1000000.0f) + ", max=" + (qu9Var3.Q0 / 1000000.0f) + ", jitter=" + qu9.V(qu9Var3.O0, qu9Var3.N0, qu9Var3.M0) + "}, gaps={over50ms=" + qu9Var3.R0 + ", over100ms=" + qu9Var3.S0 + "}, nonMonotonicTimestamps=" + qu9Var3.W0 + ", viewState={shown=" + dv5Var2.isShown() + ", alpha=" + dv5Var2.getAlpha() + ", windowVisibility=" + dv5Var2.getWindowVisibility() + "}");
                            qu9Var3.P();
                            qu9Var3.I0 = elapsedRealtimeNanos;
                            break;
                        }
                    }
                    f = 0.0f;
                    qu9Var3.j.b("preview frame delivery: callbackFps=" + ((qu9Var3.J0 * 1.0E9f) / j7) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + qu9.d(qu9Var3.N0, qu9Var3.M0) + ", min=" + (qu9Var3.P0 / 1000000.0f) + ", max=" + (qu9Var3.Q0 / 1000000.0f) + ", jitter=" + qu9.V(qu9Var3.O0, qu9Var3.N0, qu9Var3.M0) + "}, gaps={over50ms=" + qu9Var3.R0 + ", over100ms=" + qu9Var3.S0 + "}, nonMonotonicTimestamps=" + qu9Var3.W0 + ", viewState={shown=" + dv5Var2.isShown() + ", alpha=" + dv5Var2.getAlpha() + ", windowVisibility=" + dv5Var2.getWindowVisibility() + "}");
                    qu9Var3.P();
                    qu9Var3.I0 = elapsedRealtimeNanos;
                }
                break;
            case 3:
            case 4:
            case 5:
                break;
            default:
                v6d v6dVar = (v6d) this.b;
                if (v6dVar.r == 1) {
                    v6dVar.n.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 13));
                    v6dVar.n.invalidate();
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
