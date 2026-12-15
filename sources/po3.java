// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class po3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ ro3 d;

    public po3(ro3 ro3Var) {
        this.d = ro3Var;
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
            this.d.post(new Runnable(this) { // from class: oo3
                public final /* synthetic */ po3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            po3 po3Var = this.b;
                            po3Var.d.d(i);
                            break;
                        default:
                            po3 po3Var2 = this.b;
                            int i2 = i;
                            ro3 ro3Var = po3Var2.d;
                            if (ro3Var.e && !ro3Var.r && i2 == po3Var2.d.H) {
                                ro3 ro3Var2 = po3Var2.d;
                                ro3Var2.s = true;
                                Runnable runnable = ro3Var2.w;
                                ro3Var2.w = null;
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
            ro3 ro3Var = this.d;
            ro3Var.a.c.A = ro3Var.x;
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
            this.d.post(new Runnable(this) { // from class: oo3
                public final /* synthetic */ po3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            po3 po3Var = this.b;
                            po3Var.d.d(i2);
                            break;
                        default:
                            po3 po3Var2 = this.b;
                            int i22 = i2;
                            ro3 ro3Var2 = po3Var2.d;
                            if (ro3Var2.e && !ro3Var2.r && i22 == po3Var2.d.H) {
                                ro3 ro3Var22 = po3Var2.d;
                                ro3Var22.s = true;
                                Runnable runnable = ro3Var22.w;
                                ro3Var22.w = null;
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
            cg4.g(e, true);
            this.d.r = true;
            this.d.post(new xf3(this, (byte) 15));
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
        ro3 ro3Var = this.d;
        int i = ro3Var.H + 1;
        ro3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        zw4 zw4Var = this.d.a;
        zw4Var.c = null;
        try {
            zw4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            cg4.g(e, true);
            this.d.r = true;
            this.d.post(new xf3(this, (byte) 15));
        }
    }
}
