// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug4 b;

    public /* synthetic */ sg4(ug4 ug4Var, byte b) {
        this.a = b;
        this.b = ug4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wg4 wg4Var;
        byte b = this.a;
        ug4 ug4Var = this.b;
        switch (b) {
            case 0:
                ug4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 1:
                if (ug4Var.f) {
                    ug4Var.a();
                    if (ug4Var.y) {
                        ug4Var.x.updateTexImage();
                        ug4Var.x.getTransformMatrix(ug4Var.E);
                        ug4Var.d();
                        ug4Var.y = false;
                        xg4 xg4Var = ug4Var.K;
                        xg4Var.P0 = ug4Var.E;
                        xg4Var.W0 = false;
                        ug4Var.G = true;
                    }
                    if (ug4Var.a0) {
                        if (!ug4Var.h || ((wg4Var = ug4Var.K.f1) != null && !wg4Var.g())) {
                            if (ug4Var.c0 == null || ug4Var.G) {
                                GLES20.glViewport(0, 0, ug4Var.V, ug4Var.W);
                                ug4Var.K.f();
                                ug4Var.K.d();
                                if (ug4Var.c0 == null) {
                                    ug4Var.K.e();
                                }
                                ug4Var.K.c();
                                ug4Var.U = ug4Var.K.b();
                                ug4Var.d0 = true;
                            }
                            if (ug4Var.d0) {
                                GLES20.glViewport(0, 0, ug4Var.n, ug4Var.r);
                                GLES20.glBindFramebuffer(36160, 0);
                                int g = ug4Var.K.g(!ug4Var.U ? 1 : 0);
                                GLES20.glUseProgram(ug4Var.L);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, g);
                                GLES20.glUniform1i(ug4Var.O, 0);
                                GLES20.glEnableVertexAttribArray(ug4Var.N);
                                int i = ug4Var.N;
                                FloatBuffer floatBuffer = ug4Var.Z;
                                if (floatBuffer == null) {
                                    floatBuffer = ug4Var.K.a1;
                                }
                                GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                                GLES20.glEnableVertexAttribArray(ug4Var.M);
                                GLES20.glVertexAttribPointer(ug4Var.M, 2, 5126, false, 8, (Buffer) ug4Var.K.Z0);
                                GLES20.glDrawArrays(5, 0, 4);
                                ug4Var.b.eglSwapBuffers(ug4Var.c, ug4Var.e);
                                yl0 yl0Var = ug4Var.J;
                                if (yl0Var != null) {
                                    yl0Var.a(g, ug4Var.V, ug4Var.W, null);
                                    break;
                                }
                            }
                        } else {
                            GLES20.glViewport(0, 0, ug4Var.n, ug4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(ug4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, ug4Var.F[0]);
                            GLES20.glUniform1i(ug4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(ug4Var.S);
                            int i2 = ug4Var.S;
                            FloatBuffer floatBuffer2 = ug4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = ug4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(ug4Var.Q);
                            GLES20.glVertexAttribPointer(ug4Var.Q, 2, 5126, false, 8, (Buffer) ug4Var.K.b1);
                            GLES20.glUniformMatrix4fv(ug4Var.R, 1, false, ug4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            ug4Var.b.eglSwapBuffers(ug4Var.c, ug4Var.e);
                            yl0 yl0Var2 = ug4Var.J;
                            if (yl0Var2 != null) {
                                yl0Var2.a(ug4Var.F[0], ug4Var.X, ug4Var.Y, ug4Var.E);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                dxb dxbVar = ug4Var.c0;
                SurfaceTexture surfaceTexture = ug4Var.x;
                jic jicVar = (jic) dxbVar.b;
                if (jicVar.a != null) {
                    jicVar.a.x0(new Surface(surfaceTexture));
                    break;
                }
                break;
        }
    }
}
