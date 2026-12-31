// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mn3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ on3 d;

    public mn3(on3 on3Var) {
        this.d = on3Var;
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
            this.d.post(new Runnable(this) { // from class: ln3
                public final /* synthetic */ mn3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            mn3 mn3Var = this.b;
                            mn3Var.d.d(i);
                            break;
                        default:
                            mn3 mn3Var2 = this.b;
                            int i2 = i;
                            on3 on3Var = mn3Var2.d;
                            if (on3Var.e && !on3Var.r && i2 == mn3Var2.d.K) {
                                on3 on3Var2 = mn3Var2.d;
                                on3Var2.s = true;
                                Runnable runnable = on3Var2.w;
                                on3Var2.w = null;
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
            on3 on3Var = this.d;
            on3Var.a.c.A = on3Var.x;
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
            this.d.post(new Runnable(this) { // from class: ln3
                public final /* synthetic */ mn3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            mn3 mn3Var = this.b;
                            mn3Var.d.d(i2);
                            break;
                        default:
                            mn3 mn3Var2 = this.b;
                            int i22 = i2;
                            on3 on3Var2 = mn3Var2.d;
                            if (on3Var2.e && !on3Var2.r && i22 == mn3Var2.d.K) {
                                on3 on3Var22 = mn3Var2.d;
                                on3Var22.s = true;
                                Runnable runnable = on3Var22.w;
                                on3Var22.w = null;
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
            qe4.g(e, true);
            this.d.r = true;
            this.d.post(new qb3((Object) this, (byte) 17));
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
        on3 on3Var = this.d;
        int i = on3Var.K + 1;
        on3Var.K = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        lv4 lv4Var = this.d.a;
        lv4Var.c = null;
        try {
            lv4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            qe4.g(e, true);
            this.d.r = true;
            this.d.post(new qb3((Object) this, (byte) 17));
        }
    }
}
