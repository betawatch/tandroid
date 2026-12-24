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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t46 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t46(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [o7c] */
    /* JADX WARN: Type inference failed for: r7v0, types: [o7c] */
    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Object[] objArr = 0;
        final byte b = 1;
        switch (this.a) {
            case 0:
                w46 w46Var = (w46) this.b;
                if (w46Var.M == null && surfaceTexture != null) {
                    w46Var.M = new v46(w46Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    w46Var.M.postRunnable(new rb5(this, (byte) 28));
                    v46 v46Var = w46Var.M;
                    v46Var.postRunnable(v46Var.x);
                    break;
                }
                break;
            case 1:
                jv8 jv8Var = (jv8) this.b;
                EglRenderer eglRenderer = jv8Var.a;
                if (!jv8Var.c && jv8Var.b != surfaceTexture) {
                    jv8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    break;
                }
                break;
            case 2:
                d5a d5aVar = (d5a) this.b;
                d5aVar.j.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = d5aVar.n;
                if (d5aVar.V && handler != null && d5aVar.c.isAvailable()) {
                    handler.post(new r4a(d5aVar, b));
                    break;
                }
                break;
            case 3:
                x8b x8bVar = (x8b) this.b;
                if (x8bVar.f == null) {
                    w8b w8bVar = new w8b(x8bVar, surfaceTexture, i, i2, new v8b(x8bVar, (byte) 1));
                    x8bVar.f = w8bVar;
                    w8bVar.start();
                    break;
                }
                break;
            case 4:
                ((n7c) this.b).c.a(surfaceTexture, true);
                break;
            case 5:
                final t7c t7cVar = (t7c) this.b;
                ArrayList arrayList = t7cVar.c;
                r7c r7cVar = t7cVar.a;
                if (r7cVar != null) {
                    r7cVar.g();
                    t7cVar.a = null;
                }
                final Object[] objArr2 = objArr == true ? 1 : 0;
                r7c r7cVar2 = new r7c(surfaceTexture, new Runnable() { // from class: o7c
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = objArr2;
                        t7c t7cVar2 = t7cVar;
                        switch (b2) {
                            case 0:
                                t7cVar2.invalidate();
                                break;
                            default:
                                Boolean bool = t7c.f;
                                Runnable runnable = t7cVar2.d;
                                if (runnable != null) {
                                    t7cVar2.e = true;
                                    t7cVar2.d = null;
                                    t7c.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, new Runnable() { // from class: o7c
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        t7c t7cVar2 = t7cVar;
                        switch (b2) {
                            case 0:
                                t7cVar2.invalidate();
                                break;
                            default:
                                Boolean bool = t7c.f;
                                Runnable runnable = t7cVar2.d;
                                if (runnable != null) {
                                    t7cVar2.e = true;
                                    t7cVar2.d = null;
                                    t7c.b(runnable);
                                    break;
                                }
                                break;
                        }
                    }
                }, i, i2);
                t7cVar.a = r7cVar2;
                r7cVar2.a = da4.l(t7cVar.getContext()).i();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        s7c s7cVar = (s7c) arrayList.get(i3);
                        Bitmap bitmap = s7cVar.e;
                        if (bitmap != null) {
                            t7cVar.a.c(s7cVar.f, bitmap, s7cVar.c, s7cVar.d);
                        } else {
                            ArrayList arrayList2 = s7cVar.b;
                            r7c r7cVar3 = t7cVar.a;
                            if (arrayList2 != null) {
                                r7cVar3.d(arrayList2, s7cVar.d);
                            } else {
                                r7cVar3.b(s7cVar.g, s7cVar.a, s7cVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(t7cVar.b);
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
                w46 w46Var = (w46) this.b;
                v46 v46Var = w46Var.M;
                if (v46Var != null) {
                    v46Var.postRunnable(new u46(v46Var, b));
                    w46Var.M = null;
                }
                return true;
            case 2:
                ((d5a) this.b).j.b("preview surface destroyed: active=" + ((d5a) this.b).V);
                if (((d5a) this.b).V) {
                    ((d5a) this.b).P(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                }
            case 1:
                return true;
            case 3:
                w8b w8bVar = ((x8b) this.b).f;
                if (w8bVar != null) {
                    w8bVar.a = false;
                    ((x8b) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((n7c) this.b).c.f(null, true);
                return false;
            case 5:
                t7c t7cVar = (t7c) this.b;
                r7c r7cVar = t7cVar.a;
                if (r7cVar != null) {
                    r7cVar.g();
                    t7cVar.a = null;
                }
                Runnable runnable = t7cVar.d;
                if (runnable != null) {
                    t7cVar.d = null;
                    t7c.b(runnable);
                }
                return false;
            default:
                kmd kmdVar = (kmd) this.b;
                TextureView textureView = kmdVar.d;
                if (!kmdVar.W) {
                    return true;
                }
                if (kmdVar.d0) {
                    kmdVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                kmdVar.W = false;
                return false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((w46) this.b).M != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                jv8 jv8Var = (jv8) this.b;
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                jv8Var.a.setLayoutAspectRatio(i / i2);
                return;
            case 2:
                d5a d5aVar = (d5a) this.b;
                d5aVar.j.b("preview surface size changed: view=" + i + "x" + i2);
                d5aVar.d0();
                return;
            case 3:
                w8b w8bVar = ((x8b) this.b).f;
                if (w8bVar != null) {
                    synchronized (w8bVar.e) {
                        w8bVar.f = true;
                        w8bVar.h = i;
                        w8bVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                r7c r7cVar = ((t7c) this.b).a;
                if (r7cVar == null || (handler = r7cVar.getHandler()) == null || !r7cVar.b.get()) {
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
                v5a v5aVar = ((d5a) this.b).v;
                if (v5aVar != null) {
                    long timestamp = surfaceTexture.getTimestamp();
                    long j3 = v5aVar.I1;
                    if (j3 != 0 && timestamp >= j3) {
                        v5aVar.J1 = true;
                    }
                    if (v5aVar.D1) {
                        v5aVar.Q1++;
                        if (timestamp != v5aVar.S1) {
                            v5aVar.R1++;
                        }
                        v5aVar.S1 = timestamp;
                    }
                }
                if (((d5a) this.b).Y) {
                    byte b2 = 0;
                    ((d5a) this.b).Y = false;
                    g5a g5aVar = ((d5a) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    sb.append(((d5a) this.b).n0 ? "DUAL_ACTIVE" : "SEQUENTIAL");
                    sb.append(", totalElapsedMs=");
                    sb.append(d5a.y(((d5a) this.b).I0));
                    g5aVar.b(sb.toString());
                    f7a f7aVar = (f7a) ((d5a) this.b).k.b;
                    Handler handler = f7aVar.i;
                    oo4 oo4Var = f7aVar.d;
                    Objects.requireNonNull(oo4Var);
                    handler.post(new v6a(oo4Var, b2));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp2 = surfaceTexture.getTimestamp();
                d5a d5aVar = (d5a) this.b;
                if (!d5aVar.B1 && d5aVar.e0) {
                    d5a d5aVar2 = (d5a) this.b;
                    d5aVar2.B1 = true;
                    f7a f7aVar2 = (f7a) d5aVar2.k.b;
                    Handler handler2 = f7aVar2.i;
                    oo4 oo4Var2 = f7aVar2.d;
                    Objects.requireNonNull(oo4Var2);
                    handler2.post(new v6a(oo4Var2, b));
                }
                d5a d5aVar3 = (d5a) this.b;
                if (d5aVar3.J0 == 0) {
                    d5aVar3.J0 = elapsedRealtimeNanos;
                    g5a g5aVar2 = d5aVar3.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((d5a) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((d5a) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    p36 p36Var = ((d5a) this.b).c;
                    sb2.append(Math.max(1, Math.min(1080, Math.min(p36Var.getWidth(), p36Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((d5a) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((d5a) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((d5a) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((d5a) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    sb2.append(((d5a) this.b).c.getDisplay() == null ? "unknown" : Float.valueOf(((d5a) this.b).c.getDisplay().getRefreshRate()));
                    g5aVar2.b(sb2.toString());
                }
                d5a d5aVar4 = (d5a) this.b;
                long j4 = d5aVar4.L0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    d5aVar4.N0++;
                    d5aVar4.O0 += j5;
                    j2 = 1;
                    double d = j5;
                    d5aVar4.P0 = (d * d) + d5aVar4.P0;
                    long j6 = d5aVar4.Q0;
                    if (j6 == 0 || j5 < j6) {
                        d5aVar4.Q0 = j5;
                    }
                    d5aVar4.R0 = Math.max(d5aVar4.R0, j5);
                    if (j5 > 50000000) {
                        d5aVar4.S0++;
                    }
                    if (j5 > 100000000) {
                        d5aVar4.T0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                d5a d5aVar5 = (d5a) this.b;
                d5aVar5.L0 = elapsedRealtimeNanos;
                long j7 = d5aVar5.M0;
                if (timestamp2 > j7) {
                    if (d5aVar5.V0 == j) {
                        d5aVar5.V0 = timestamp2;
                    }
                    d5aVar5.W0 = timestamp2;
                    d5aVar5.U0 += j2;
                } else if (j7 != j) {
                    d5aVar5.X0 += j2;
                }
                d5aVar5.M0 = timestamp2;
                d5aVar5.K0 += j2;
                long j8 = elapsedRealtimeNanos - d5aVar5.J0;
                if (j8 >= 5000000000L) {
                    p36 p36Var2 = d5aVar5.c;
                    long j9 = d5aVar5.W0 - d5aVar5.V0;
                    if (j9 > j) {
                        if (d5aVar5.U0 > j2) {
                            f = ((r11 - j2) * 1.0E9f) / j9;
                            d5aVar5.j.b("preview frame delivery: callbackFps=" + ((d5aVar5.K0 * 1.0E9f) / j8) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + d5a.d(d5aVar5.O0, d5aVar5.N0) + ", min=" + (d5aVar5.Q0 / 1000000.0f) + ", max=" + (d5aVar5.R0 / 1000000.0f) + ", jitter=" + d5a.W(d5aVar5.P0, d5aVar5.O0, d5aVar5.N0) + "}, gaps={over50ms=" + d5aVar5.S0 + ", over100ms=" + d5aVar5.T0 + "}, nonMonotonicTimestamps=" + d5aVar5.X0 + ", viewState={shown=" + p36Var2.isShown() + ", alpha=" + p36Var2.getAlpha() + ", windowVisibility=" + p36Var2.getWindowVisibility() + "}");
                            d5aVar5.R();
                            d5aVar5.J0 = elapsedRealtimeNanos;
                            break;
                        }
                    }
                    f = 0.0f;
                    d5aVar5.j.b("preview frame delivery: callbackFps=" + ((d5aVar5.K0 * 1.0E9f) / j8) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + d5a.d(d5aVar5.O0, d5aVar5.N0) + ", min=" + (d5aVar5.Q0 / 1000000.0f) + ", max=" + (d5aVar5.R0 / 1000000.0f) + ", jitter=" + d5a.W(d5aVar5.P0, d5aVar5.O0, d5aVar5.N0) + "}, gaps={over50ms=" + d5aVar5.S0 + ", over100ms=" + d5aVar5.T0 + "}, nonMonotonicTimestamps=" + d5aVar5.X0 + ", viewState={shown=" + p36Var2.isShown() + ", alpha=" + p36Var2.getAlpha() + ", windowVisibility=" + p36Var2.getWindowVisibility() + "}");
                    d5aVar5.R();
                    d5aVar5.J0 = elapsedRealtimeNanos;
                }
                break;
            case 3:
            case 4:
            case 5:
                break;
            default:
                kmd kmdVar = (kmd) this.b;
                if (kmdVar.r == 1) {
                    kmdVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    kmdVar.n.invalidate();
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
