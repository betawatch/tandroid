// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ao3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ co3 d;

    public ao3(co3 co3Var) {
        this.d = co3Var;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        if (this.d.r) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
            return;
        }
        final byte b = 1;
        if (!this.d.y) {
            final byte b2 = 0;
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
            if (this.d.E) {
                return;
            }
            this.d.E = true;
            final int i = this.d.F;
            this.d.post(new Runnable(this) { // from class: zn3
                public final /* synthetic */ ao3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            ao3 ao3Var = this.b;
                            ao3Var.d.d(i);
                            break;
                        default:
                            ao3 ao3Var2 = this.b;
                            int i2 = i;
                            co3 co3Var = ao3Var2.d;
                            if (co3Var.e && !co3Var.r && i2 == ao3Var2.d.H) {
                                co3 co3Var2 = ao3Var2.d;
                                co3Var2.s = true;
                                Runnable runnable = co3Var2.w;
                                co3Var2.w = null;
                                if (runnable != null) {
                                    runnable.run();
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            return;
        }
        try {
            long nanoTime = System.nanoTime();
            this.d.a.G = this.a == 0 ? 0.016666668f : Math.min(0.1f, (nanoTime - r5) / 1.0E9f);
            this.a = nanoTime;
            co3 co3Var = this.d;
            co3Var.a.c.A = co3Var.x;
            this.d.a.onDrawFrame(gl10);
            int glGetError = GLES20.glGetError();
            if (glGetError != 0) {
                throw new IllegalStateException("Diamond GL error: " + glGetError);
            }
            if (this.b) {
                return;
            }
            this.b = true;
            final int i2 = this.c;
            this.d.post(new Runnable(this) { // from class: zn3
                public final /* synthetic */ ao3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            ao3 ao3Var = this.b;
                            ao3Var.d.d(i2);
                            break;
                        default:
                            ao3 ao3Var2 = this.b;
                            int i22 = i2;
                            co3 co3Var2 = ao3Var2.d;
                            if (co3Var2.e && !co3Var2.r && i22 == ao3Var2.d.H) {
                                co3 co3Var22 = ao3Var2.d;
                                co3Var22.s = true;
                                Runnable runnable = co3Var22.w;
                                co3Var22.w = null;
                                if (runnable != null) {
                                    runnable.run();
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        } catch (RuntimeException e) {
            if4.g(e, true);
            this.d.r = true;
            this.d.post(new hf3(this, (byte) 15));
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        this.b = false;
        this.c = this.d.H;
        if (this.d.r) {
            return;
        }
        this.d.a.onSurfaceChanged(gl10, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        co3 co3Var = this.d;
        int i = co3Var.H + 1;
        co3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        ew4 ew4Var = this.d.a;
        ew4Var.c = null;
        try {
            ew4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            if4.g(e, true);
            this.d.r = true;
            this.d.post(new hf3(this, (byte) 15));
        }
    }
}
