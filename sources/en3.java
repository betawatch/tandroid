// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class en3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ gn3 d;

    public en3(gn3 gn3Var) {
        this.d = gn3Var;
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
            this.d.post(new Runnable(this) { // from class: dn3
                public final /* synthetic */ en3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            en3 en3Var = this.b;
                            en3Var.d.d(i);
                            break;
                        default:
                            en3 en3Var2 = this.b;
                            int i2 = i;
                            gn3 gn3Var = en3Var2.d;
                            if (gn3Var.e && !gn3Var.r && i2 == en3Var2.d.H) {
                                gn3 gn3Var2 = en3Var2.d;
                                gn3Var2.s = true;
                                Runnable runnable = gn3Var2.w;
                                gn3Var2.w = null;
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
            gn3 gn3Var = this.d;
            gn3Var.a.c.A = gn3Var.x;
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
            this.d.post(new Runnable(this) { // from class: dn3
                public final /* synthetic */ en3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            en3 en3Var = this.b;
                            en3Var.d.d(i2);
                            break;
                        default:
                            en3 en3Var2 = this.b;
                            int i22 = i2;
                            gn3 gn3Var2 = en3Var2.d;
                            if (gn3Var2.e && !gn3Var2.r && i22 == en3Var2.d.H) {
                                gn3 gn3Var22 = en3Var2.d;
                                gn3Var22.s = true;
                                Runnable runnable = gn3Var22.w;
                                gn3Var22.w = null;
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
            fd4.g(e, true);
            this.d.r = true;
            this.d.post(new ke3(this, (byte) 15));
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
        gn3 gn3Var = this.d;
        int i = gn3Var.H + 1;
        gn3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        au4 au4Var = this.d.a;
        au4Var.c = null;
        try {
            au4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            fd4.g(e, true);
            this.d.r = true;
            this.d.post(new ke3(this, (byte) 15));
        }
    }
}
