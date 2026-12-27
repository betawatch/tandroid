// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bs3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ ds3 d;

    public bs3(ds3 ds3Var) {
        this.d = ds3Var;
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
            this.d.post(new Runnable(this) { // from class: as3
                public final /* synthetic */ bs3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            bs3 bs3Var = this.b;
                            bs3Var.d.d(i);
                            break;
                        default:
                            bs3 bs3Var2 = this.b;
                            int i2 = i;
                            ds3 ds3Var = bs3Var2.d;
                            if (ds3Var.e && !ds3Var.r && i2 == bs3Var2.d.K) {
                                ds3 ds3Var2 = bs3Var2.d;
                                ds3Var2.s = true;
                                Runnable runnable = ds3Var2.w;
                                ds3Var2.w = null;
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
            ds3 ds3Var = this.d;
            ds3Var.a.c.A = ds3Var.x;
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
            this.d.post(new Runnable(this) { // from class: as3
                public final /* synthetic */ bs3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            bs3 bs3Var = this.b;
                            bs3Var.d.d(i2);
                            break;
                        default:
                            bs3 bs3Var2 = this.b;
                            int i22 = i2;
                            ds3 ds3Var2 = bs3Var2.d;
                            if (ds3Var2.e && !ds3Var2.r && i22 == bs3Var2.d.K) {
                                ds3 ds3Var22 = bs3Var2.d;
                                ds3Var22.s = true;
                                Runnable runnable = ds3Var22.w;
                                ds3Var22.w = null;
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
            lk4.g(e, true);
            this.d.r = true;
            this.d.post(new ag3((Object) this, (byte) 17));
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
        ds3 ds3Var = this.d;
        int i = ds3Var.K + 1;
        ds3Var.K = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        z15 z15Var = this.d.a;
        z15Var.c = null;
        try {
            z15Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            lk4.g(e, true);
            this.d.r = true;
            this.d.post(new ag3((Object) this, (byte) 17));
        }
    }
}
