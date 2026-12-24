// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qo3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ so3 d;

    public qo3(so3 so3Var) {
        this.d = so3Var;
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
            this.d.post(new Runnable(this) { // from class: po3
                public final /* synthetic */ qo3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            qo3 qo3Var = this.b;
                            qo3Var.d.d(i);
                            break;
                        default:
                            qo3 qo3Var2 = this.b;
                            int i2 = i;
                            so3 so3Var = qo3Var2.d;
                            if (so3Var.e && !so3Var.r && i2 == qo3Var2.d.H) {
                                so3 so3Var2 = qo3Var2.d;
                                so3Var2.s = true;
                                Runnable runnable = so3Var2.w;
                                so3Var2.w = null;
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
            so3 so3Var = this.d;
            so3Var.a.c.A = so3Var.x;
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
            this.d.post(new Runnable(this) { // from class: po3
                public final /* synthetic */ qo3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            qo3 qo3Var = this.b;
                            qo3Var.d.d(i2);
                            break;
                        default:
                            qo3 qo3Var2 = this.b;
                            int i22 = i2;
                            so3 so3Var2 = qo3Var2.d;
                            if (so3Var2.e && !so3Var2.r && i22 == qo3Var2.d.H) {
                                so3 so3Var22 = qo3Var2.d;
                                so3Var22.s = true;
                                Runnable runnable = so3Var22.w;
                                so3Var22.w = null;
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
            zf4.g(e, true);
            this.d.r = true;
            this.d.post(new uf3(this, (byte) 13));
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
        so3 so3Var = this.d;
        int i = so3Var.H + 1;
        so3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        ex4 ex4Var = this.d.a;
        ex4Var.c = null;
        try {
            ex4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            zf4.g(e, true);
            this.d.r = true;
            this.d.post(new uf3(this, (byte) 13));
        }
    }
}
