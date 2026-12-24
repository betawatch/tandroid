// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class is3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ ks3 d;

    public is3(ks3 ks3Var) {
        this.d = ks3Var;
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
            this.d.post(new Runnable(this) { // from class: hs3
                public final /* synthetic */ is3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            is3 is3Var = this.b;
                            is3Var.d.d(i);
                            break;
                        default:
                            is3 is3Var2 = this.b;
                            int i2 = i;
                            ks3 ks3Var = is3Var2.d;
                            if (ks3Var.e && !ks3Var.r && i2 == is3Var2.d.K) {
                                ks3 ks3Var2 = is3Var2.d;
                                ks3Var2.s = true;
                                Runnable runnable = ks3Var2.w;
                                ks3Var2.w = null;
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
            ks3 ks3Var = this.d;
            ks3Var.a.c.A = ks3Var.x;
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
            this.d.post(new Runnable(this) { // from class: hs3
                public final /* synthetic */ is3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            is3 is3Var = this.b;
                            is3Var.d.d(i2);
                            break;
                        default:
                            is3 is3Var2 = this.b;
                            int i22 = i2;
                            ks3 ks3Var2 = is3Var2.d;
                            if (ks3Var2.e && !ks3Var2.r && i22 == is3Var2.d.K) {
                                ks3 ks3Var22 = is3Var2.d;
                                ks3Var22.s = true;
                                Runnable runnable = ks3Var22.w;
                                ks3Var22.w = null;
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
            tk4.g(e, true);
            this.d.r = true;
            this.d.post(new kg3((Object) this, (byte) 18));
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
        ks3 ks3Var = this.d;
        int i = ks3Var.K + 1;
        ks3Var.K = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        g25 g25Var = this.d.a;
        g25Var.c = null;
        try {
            g25Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            tk4.g(e, true);
            this.d.r = true;
            this.d.post(new kg3((Object) this, (byte) 18));
        }
    }
}
