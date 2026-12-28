// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bp3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ dp3 d;

    public bp3(dp3 dp3Var) {
        this.d = dp3Var;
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
            this.d.post(new Runnable(this) { // from class: ap3
                public final /* synthetic */ bp3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            bp3 bp3Var = this.b;
                            bp3Var.d.d(i);
                            break;
                        default:
                            bp3 bp3Var2 = this.b;
                            int i2 = i;
                            dp3 dp3Var = bp3Var2.d;
                            if (dp3Var.e && !dp3Var.r && i2 == bp3Var2.d.K) {
                                dp3 dp3Var2 = bp3Var2.d;
                                dp3Var2.s = true;
                                Runnable runnable = dp3Var2.w;
                                dp3Var2.w = null;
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
            dp3 dp3Var = this.d;
            dp3Var.a.c.A = dp3Var.x;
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
            this.d.post(new Runnable(this) { // from class: ap3
                public final /* synthetic */ bp3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            bp3 bp3Var = this.b;
                            bp3Var.d.d(i2);
                            break;
                        default:
                            bp3 bp3Var2 = this.b;
                            int i22 = i2;
                            dp3 dp3Var2 = bp3Var2.d;
                            if (dp3Var2.e && !dp3Var2.r && i22 == bp3Var2.d.K) {
                                dp3 dp3Var22 = bp3Var2.d;
                                dp3Var22.s = true;
                                Runnable runnable = dp3Var22.w;
                                dp3Var22.w = null;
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
            tg4.g(e, true);
            this.d.r = true;
            this.d.post(new ed3((Object) this, (byte) 19));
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
        dp3 dp3Var = this.d;
        int i = dp3Var.K + 1;
        dp3Var.K = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        ay4 ay4Var = this.d.a;
        ay4Var.c = null;
        try {
            ay4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            tg4.g(e, true);
            this.d.r = true;
            this.d.post(new ed3((Object) this, (byte) 19));
        }
    }
}
