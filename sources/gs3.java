// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gs3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ is3 d;

    public gs3(is3 is3Var) {
        this.d = is3Var;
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
            if (this.d.H) {
                return;
            }
            this.d.H = true;
            final int i = this.d.I;
            this.d.post(new Runnable(this) { // from class: fs3
                public final /* synthetic */ gs3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            gs3 gs3Var = this.b;
                            gs3Var.d.d(i);
                            break;
                        default:
                            gs3 gs3Var2 = this.b;
                            int i2 = i;
                            is3 is3Var = gs3Var2.d;
                            if (is3Var.e && !is3Var.r && i2 == gs3Var2.d.K) {
                                is3 is3Var2 = gs3Var2.d;
                                is3Var2.s = true;
                                Runnable runnable = is3Var2.w;
                                is3Var2.w = null;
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
            is3 is3Var = this.d;
            is3Var.a.c.A = is3Var.x;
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
            this.d.post(new Runnable(this) { // from class: fs3
                public final /* synthetic */ gs3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            gs3 gs3Var = this.b;
                            gs3Var.d.d(i2);
                            break;
                        default:
                            gs3 gs3Var2 = this.b;
                            int i22 = i2;
                            is3 is3Var2 = gs3Var2.d;
                            if (is3Var2.e && !is3Var2.r && i22 == gs3Var2.d.K) {
                                is3 is3Var22 = gs3Var2.d;
                                is3Var22.s = true;
                                Runnable runnable = is3Var22.w;
                                is3Var22.w = null;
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
            rk4.g(e, true);
            this.d.r = true;
            this.d.post(new hg3((Object) this, (byte) 19));
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        this.b = false;
        this.c = this.d.K;
        if (this.d.r) {
            return;
        }
        this.d.a.onSurfaceChanged(gl10, i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        is3 is3Var = this.d;
        int i = is3Var.K + 1;
        is3Var.K = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        e25 e25Var = this.d.a;
        e25Var.c = null;
        try {
            e25Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            rk4.g(e, true);
            this.d.r = true;
            this.d.post(new hg3((Object) this, (byte) 19));
        }
    }
}
