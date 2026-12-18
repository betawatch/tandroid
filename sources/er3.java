// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class er3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ gr3 d;

    public er3(gr3 gr3Var) {
        this.d = gr3Var;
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
            this.d.post(new Runnable(this) { // from class: dr3
                public final /* synthetic */ er3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            er3 er3Var = this.b;
                            er3Var.d.d(i);
                            break;
                        default:
                            er3 er3Var2 = this.b;
                            int i2 = i;
                            gr3 gr3Var = er3Var2.d;
                            if (gr3Var.e && !gr3Var.r && i2 == er3Var2.d.K) {
                                gr3 gr3Var2 = er3Var2.d;
                                gr3Var2.s = true;
                                Runnable runnable = gr3Var2.w;
                                gr3Var2.w = null;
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
            gr3 gr3Var = this.d;
            gr3Var.a.c.A = gr3Var.x;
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
            this.d.post(new Runnable(this) { // from class: dr3
                public final /* synthetic */ er3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            er3 er3Var = this.b;
                            er3Var.d.d(i2);
                            break;
                        default:
                            er3 er3Var2 = this.b;
                            int i22 = i2;
                            gr3 gr3Var2 = er3Var2.d;
                            if (gr3Var2.e && !gr3Var2.r && i22 == er3Var2.d.K) {
                                gr3 gr3Var22 = er3Var2.d;
                                gr3Var22.s = true;
                                Runnable runnable = gr3Var22.w;
                                gr3Var22.w = null;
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
            pj4.g(e, true);
            this.d.r = true;
            this.d.post(new pi3((Object) this, (byte) 14));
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
        gr3 gr3Var = this.d;
        int i = gr3Var.K + 1;
        gr3Var.K = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        b15 b15Var = this.d.a;
        b15Var.c = null;
        try {
            b15Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            pj4.g(e, true);
            this.d.r = true;
            this.d.post(new pi3((Object) this, (byte) 14));
        }
    }
}
