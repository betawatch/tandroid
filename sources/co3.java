// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class co3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ eo3 d;

    public co3(eo3 eo3Var) {
        this.d = eo3Var;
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
            this.d.post(new Runnable(this) { // from class: bo3
                public final /* synthetic */ co3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            co3 co3Var = this.b;
                            co3Var.d.d(i);
                            break;
                        default:
                            co3 co3Var2 = this.b;
                            int i2 = i;
                            eo3 eo3Var = co3Var2.d;
                            if (eo3Var.e && !eo3Var.r && i2 == co3Var2.d.H) {
                                eo3 eo3Var2 = co3Var2.d;
                                eo3Var2.s = true;
                                Runnable runnable = eo3Var2.w;
                                eo3Var2.w = null;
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
            eo3 eo3Var = this.d;
            eo3Var.a.c.A = eo3Var.x;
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
            this.d.post(new Runnable(this) { // from class: bo3
                public final /* synthetic */ co3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            co3 co3Var = this.b;
                            co3Var.d.d(i2);
                            break;
                        default:
                            co3 co3Var2 = this.b;
                            int i22 = i2;
                            eo3 eo3Var2 = co3Var2.d;
                            if (eo3Var2.e && !eo3Var2.r && i22 == co3Var2.d.H) {
                                eo3 eo3Var22 = co3Var2.d;
                                eo3Var22.s = true;
                                Runnable runnable = eo3Var22.w;
                                eo3Var22.w = null;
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
            lf4.g(e, true);
            this.d.r = true;
            this.d.post(new kf3(this, (byte) 15));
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
        eo3 eo3Var = this.d;
        int i = eo3Var.H + 1;
        eo3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        hw4 hw4Var = this.d.a;
        hw4Var.c = null;
        try {
            hw4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            lf4.g(e, true);
            this.d.r = true;
            this.d.post(new kf3(this, (byte) 15));
        }
    }
}
