// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class bn3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ dn3 d;

    public bn3(dn3 dn3Var) {
        this.d = dn3Var;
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
            this.d.post(new Runnable(this) { // from class: an3
                public final /* synthetic */ bn3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            bn3 bn3Var = this.b;
                            bn3Var.d.d(i);
                            break;
                        default:
                            bn3 bn3Var2 = this.b;
                            int i2 = i;
                            dn3 dn3Var = bn3Var2.d;
                            if (dn3Var.e && !dn3Var.r && i2 == bn3Var2.d.H) {
                                dn3 dn3Var2 = bn3Var2.d;
                                dn3Var2.s = true;
                                Runnable runnable = dn3Var2.w;
                                dn3Var2.w = null;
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
            dn3 dn3Var = this.d;
            dn3Var.a.c.A = dn3Var.x;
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
            this.d.post(new Runnable(this) { // from class: an3
                public final /* synthetic */ bn3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            bn3 bn3Var = this.b;
                            bn3Var.d.d(i2);
                            break;
                        default:
                            bn3 bn3Var2 = this.b;
                            int i22 = i2;
                            dn3 dn3Var2 = bn3Var2.d;
                            if (dn3Var2.e && !dn3Var2.r && i22 == bn3Var2.d.H) {
                                dn3 dn3Var22 = bn3Var2.d;
                                dn3Var22.s = true;
                                Runnable runnable = dn3Var22.w;
                                dn3Var22.w = null;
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
            zd4.g(e, true);
            this.d.r = true;
            this.d.post(new ie3(this, (byte) 15));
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
        dn3 dn3Var = this.d;
        int i = dn3Var.H + 1;
        dn3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        wu4 wu4Var = this.d.a;
        wu4Var.c = null;
        try {
            wu4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            zd4.g(e, true);
            this.d.r = true;
            this.d.post(new ie3(this, (byte) 15));
        }
    }
}
