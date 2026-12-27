// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do4 b;

    public /* synthetic */ bo4(do4 do4Var, byte b) {
        this.a = b;
        this.b = do4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fo4 fo4Var;
        byte b = this.a;
        do4 do4Var = this.b;
        switch (b) {
            case 0:
                do4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 1:
                if (do4Var.f) {
                    do4Var.a();
                    if (do4Var.y) {
                        do4Var.x.updateTexImage();
                        do4Var.x.getTransformMatrix(do4Var.H);
                        do4Var.d();
                        do4Var.y = false;
                        go4 go4Var = do4Var.N;
                        go4Var.P0 = do4Var.H;
                        go4Var.W0 = false;
                        do4Var.J = true;
                    }
                    if (do4Var.d0) {
                        if (!do4Var.h || ((fo4Var = do4Var.N.f1) != null && !fo4Var.x())) {
                            if (do4Var.f0 == null || do4Var.J) {
                                GLES20.glViewport(0, 0, do4Var.Y, do4Var.Z);
                                do4Var.N.f();
                                do4Var.N.d();
                                if (do4Var.f0 == null) {
                                    do4Var.N.e();
                                }
                                do4Var.N.c();
                                do4Var.X = do4Var.N.b();
                                do4Var.g0 = true;
                            }
                            if (do4Var.g0) {
                                GLES20.glViewport(0, 0, do4Var.n, do4Var.r);
                                GLES20.glBindFramebuffer(36160, 0);
                                int g = do4Var.N.g(!do4Var.X ? 1 : 0);
                                GLES20.glUseProgram(do4Var.O);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, g);
                                GLES20.glUniform1i(do4Var.R, 0);
                                GLES20.glEnableVertexAttribArray(do4Var.Q);
                                int i = do4Var.Q;
                                FloatBuffer floatBuffer = do4Var.c0;
                                if (floatBuffer == null) {
                                    floatBuffer = do4Var.N.a1;
                                }
                                GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                                GLES20.glEnableVertexAttribArray(do4Var.P);
                                GLES20.glVertexAttribPointer(do4Var.P, 2, 5126, false, 8, (Buffer) do4Var.N.Z0);
                                GLES20.glDrawArrays(5, 0, 4);
                                do4Var.b.eglSwapBuffers(do4Var.c, do4Var.e);
                                uo0 uo0Var = do4Var.M;
                                if (uo0Var != null) {
                                    uo0Var.a(g, do4Var.Y, do4Var.Z, null);
                                    break;
                                }
                            }
                        } else {
                            GLES20.glViewport(0, 0, do4Var.n, do4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(do4Var.S);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, do4Var.I[0]);
                            GLES20.glUniform1i(do4Var.W, 0);
                            GLES20.glEnableVertexAttribArray(do4Var.V);
                            int i2 = do4Var.V;
                            FloatBuffer floatBuffer2 = do4Var.c0;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = do4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(do4Var.T);
                            GLES20.glVertexAttribPointer(do4Var.T, 2, 5126, false, 8, (Buffer) do4Var.N.b1);
                            GLES20.glUniformMatrix4fv(do4Var.U, 1, false, do4Var.H, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            do4Var.b.eglSwapBuffers(do4Var.c, do4Var.e);
                            uo0 uo0Var2 = do4Var.M;
                            if (uo0Var2 != null) {
                                uo0Var2.a(do4Var.I[0], do4Var.a0, do4Var.b0, do4Var.H);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                ryb rybVar = do4Var.f0;
                SurfaceTexture surfaceTexture = do4Var.x;
                oje ojeVar = (oje) rybVar.b;
                if (ojeVar.a != null) {
                    ojeVar.a.x0(new Surface(surfaceTexture));
                    break;
                }
                break;
        }
    }
}
