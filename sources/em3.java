// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class em3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ gm3 d;

    public em3(gm3 gm3Var) {
        this.d = gm3Var;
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
            this.d.post(new Runnable(this) { // from class: dm3
                public final /* synthetic */ em3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            em3 em3Var = this.b;
                            em3Var.d.d(i);
                            break;
                        default:
                            em3 em3Var2 = this.b;
                            int i2 = i;
                            gm3 gm3Var = em3Var2.d;
                            if (gm3Var.e && !gm3Var.r && i2 == em3Var2.d.K) {
                                gm3 gm3Var2 = em3Var2.d;
                                gm3Var2.s = true;
                                Runnable runnable = gm3Var2.w;
                                gm3Var2.w = null;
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
            gm3 gm3Var = this.d;
            gm3Var.a.c.A = gm3Var.x;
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
            this.d.post(new Runnable(this) { // from class: dm3
                public final /* synthetic */ em3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            em3 em3Var = this.b;
                            em3Var.d.d(i2);
                            break;
                        default:
                            em3 em3Var2 = this.b;
                            int i22 = i2;
                            gm3 gm3Var2 = em3Var2.d;
                            if (gm3Var2.e && !gm3Var2.r && i22 == em3Var2.d.K) {
                                gm3 gm3Var22 = em3Var2.d;
                                gm3Var22.s = true;
                                Runnable runnable = gm3Var22.w;
                                gm3Var22.w = null;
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
            xc4.g(e, true);
            this.d.r = true;
            this.d.post(new la3((Object) this, (byte) 17));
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
        gm3 gm3Var = this.d;
        int i = gm3Var.K + 1;
        gm3Var.K = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        rt4 rt4Var = this.d.a;
        rt4Var.c = null;
        try {
            rt4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            xc4.g(e, true);
            this.d.r = true;
            this.d.post(new la3((Object) this, (byte) 17));
        }
    }
}
