// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj4 b;

    public /* synthetic */ bj4(dj4 dj4Var, byte b) {
        this.a = b;
        this.b = dj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fj4 fj4Var;
        byte b = this.a;
        dj4 dj4Var = this.b;
        switch (b) {
            case 0:
                dj4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 1:
                if (dj4Var.f) {
                    dj4Var.a();
                    if (dj4Var.y) {
                        dj4Var.x.updateTexImage();
                        dj4Var.x.getTransformMatrix(dj4Var.E);
                        dj4Var.d();
                        dj4Var.y = false;
                        gj4 gj4Var = dj4Var.K;
                        gj4Var.P0 = dj4Var.E;
                        gj4Var.W0 = false;
                        dj4Var.G = true;
                    }
                    if (dj4Var.a0) {
                        if (!dj4Var.h || ((fj4Var = dj4Var.K.f1) != null && !fj4Var.g())) {
                            if (dj4Var.c0 == null || dj4Var.G) {
                                GLES20.glViewport(0, 0, dj4Var.V, dj4Var.W);
                                dj4Var.K.f();
                                dj4Var.K.d();
                                if (dj4Var.c0 == null) {
                                    dj4Var.K.e();
                                }
                                dj4Var.K.c();
                                dj4Var.U = dj4Var.K.b();
                                dj4Var.d0 = true;
                            }
                            if (dj4Var.d0) {
                                GLES20.glViewport(0, 0, dj4Var.n, dj4Var.r);
                                GLES20.glBindFramebuffer(36160, 0);
                                int g = dj4Var.K.g(!dj4Var.U ? 1 : 0);
                                GLES20.glUseProgram(dj4Var.L);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, g);
                                GLES20.glUniform1i(dj4Var.O, 0);
                                GLES20.glEnableVertexAttribArray(dj4Var.N);
                                int i = dj4Var.N;
                                FloatBuffer floatBuffer = dj4Var.Z;
                                if (floatBuffer == null) {
                                    floatBuffer = dj4Var.K.a1;
                                }
                                GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                                GLES20.glEnableVertexAttribArray(dj4Var.M);
                                GLES20.glVertexAttribPointer(dj4Var.M, 2, 5126, false, 8, (Buffer) dj4Var.K.Z0);
                                GLES20.glDrawArrays(5, 0, 4);
                                dj4Var.b.eglSwapBuffers(dj4Var.c, dj4Var.e);
                                gn0 gn0Var = dj4Var.J;
                                if (gn0Var != null) {
                                    gn0Var.a(g, dj4Var.V, dj4Var.W, null);
                                    break;
                                }
                            }
                        } else {
                            GLES20.glViewport(0, 0, dj4Var.n, dj4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(dj4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, dj4Var.F[0]);
                            GLES20.glUniform1i(dj4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(dj4Var.S);
                            int i2 = dj4Var.S;
                            FloatBuffer floatBuffer2 = dj4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = dj4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(dj4Var.Q);
                            GLES20.glVertexAttribPointer(dj4Var.Q, 2, 5126, false, 8, (Buffer) dj4Var.K.b1);
                            GLES20.glUniformMatrix4fv(dj4Var.R, 1, false, dj4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            dj4Var.b.eglSwapBuffers(dj4Var.c, dj4Var.e);
                            gn0 gn0Var2 = dj4Var.J;
                            if (gn0Var2 != null) {
                                gn0Var2.a(dj4Var.F[0], dj4Var.X, dj4Var.Y, dj4Var.E);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                j1c j1cVar = dj4Var.c0;
                SurfaceTexture surfaceTexture = dj4Var.x;
                cnc cncVar = (cnc) j1cVar.b;
                if (cncVar.a != null) {
                    cncVar.a.x0(new Surface(surfaceTexture));
                    break;
                }
                break;
        }
    }
}
