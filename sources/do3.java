// default package

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class do3 implements GLSurfaceView.Renderer {
    public long a;
    public boolean b;
    public int c;
    public final /* synthetic */ fo3 d;

    public do3(fo3 fo3Var) {
        this.d = fo3Var;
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
            this.d.post(new Runnable(this) { // from class: co3
                public final /* synthetic */ do3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            do3 do3Var = this.b;
                            do3Var.d.d(i);
                            break;
                        default:
                            do3 do3Var2 = this.b;
                            int i2 = i;
                            fo3 fo3Var = do3Var2.d;
                            if (fo3Var.e && !fo3Var.r && i2 == do3Var2.d.H) {
                                fo3 fo3Var2 = do3Var2.d;
                                fo3Var2.s = true;
                                Runnable runnable = fo3Var2.w;
                                fo3Var2.w = null;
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
            fo3 fo3Var = this.d;
            fo3Var.a.c.A = fo3Var.x;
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
            this.d.post(new Runnable(this) { // from class: co3
                public final /* synthetic */ do3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            do3 do3Var = this.b;
                            do3Var.d.d(i2);
                            break;
                        default:
                            do3 do3Var2 = this.b;
                            int i22 = i2;
                            fo3 fo3Var2 = do3Var2.d;
                            if (fo3Var2.e && !fo3Var2.r && i22 == do3Var2.d.H) {
                                fo3 fo3Var22 = do3Var2.d;
                                fo3Var22.s = true;
                                Runnable runnable = fo3Var22.w;
                                fo3Var22.w = null;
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
            mf4.g(e, true);
            this.d.r = true;
            this.d.post(new ed3(this, (byte) 17));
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
        fo3 fo3Var = this.d;
        int i = fo3Var.H + 1;
        fo3Var.H = i;
        this.c = i;
        this.b = false;
        this.a = 0L;
        this.d.r = false;
        jw4 jw4Var = this.d.a;
        jw4Var.c = null;
        try {
            jw4Var.onSurfaceCreated(gl10, eGLConfig);
        } catch (RuntimeException e) {
            mf4.g(e, true);
            this.d.r = true;
            this.d.post(new ed3(this, (byte) 17));
        }
    }
}
