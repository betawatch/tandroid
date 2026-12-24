// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj4 b;

    public /* synthetic */ mj4(oj4 oj4Var, byte b) {
        this.a = b;
        this.b = oj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qj4 qj4Var;
        byte b = this.a;
        oj4 oj4Var = this.b;
        switch (b) {
            case 0:
                oj4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 1:
                if (oj4Var.f) {
                    oj4Var.a();
                    if (oj4Var.y) {
                        oj4Var.x.updateTexImage();
                        oj4Var.x.getTransformMatrix(oj4Var.E);
                        oj4Var.d();
                        oj4Var.y = false;
                        rj4 rj4Var = oj4Var.K;
                        rj4Var.P0 = oj4Var.E;
                        rj4Var.W0 = false;
                        oj4Var.G = true;
                    }
                    if (oj4Var.a0) {
                        if (!oj4Var.h || ((qj4Var = oj4Var.K.f1) != null && !qj4Var.G())) {
                            if (oj4Var.c0 == null || oj4Var.G) {
                                GLES20.glViewport(0, 0, oj4Var.V, oj4Var.W);
                                oj4Var.K.f();
                                oj4Var.K.d();
                                if (oj4Var.c0 == null) {
                                    oj4Var.K.e();
                                }
                                oj4Var.K.c();
                                oj4Var.U = oj4Var.K.b();
                                oj4Var.d0 = true;
                            }
                            if (oj4Var.d0) {
                                GLES20.glViewport(0, 0, oj4Var.n, oj4Var.r);
                                GLES20.glBindFramebuffer(36160, 0);
                                int g = oj4Var.K.g(!oj4Var.U ? 1 : 0);
                                GLES20.glUseProgram(oj4Var.L);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, g);
                                GLES20.glUniform1i(oj4Var.O, 0);
                                GLES20.glEnableVertexAttribArray(oj4Var.N);
                                int i = oj4Var.N;
                                FloatBuffer floatBuffer = oj4Var.Z;
                                if (floatBuffer == null) {
                                    floatBuffer = oj4Var.K.a1;
                                }
                                GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                                GLES20.glEnableVertexAttribArray(oj4Var.M);
                                GLES20.glVertexAttribPointer(oj4Var.M, 2, 5126, false, 8, (Buffer) oj4Var.K.Z0);
                                GLES20.glDrawArrays(5, 0, 4);
                                oj4Var.b.eglSwapBuffers(oj4Var.c, oj4Var.e);
                                fn0 fn0Var = oj4Var.J;
                                if (fn0Var != null) {
                                    fn0Var.a(g, oj4Var.V, oj4Var.W, null);
                                    break;
                                }
                            }
                        } else {
                            GLES20.glViewport(0, 0, oj4Var.n, oj4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(oj4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, oj4Var.F[0]);
                            GLES20.glUniform1i(oj4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(oj4Var.S);
                            int i2 = oj4Var.S;
                            FloatBuffer floatBuffer2 = oj4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = oj4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(oj4Var.Q);
                            GLES20.glVertexAttribPointer(oj4Var.Q, 2, 5126, false, 8, (Buffer) oj4Var.K.b1);
                            GLES20.glUniformMatrix4fv(oj4Var.R, 1, false, oj4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            oj4Var.b.eglSwapBuffers(oj4Var.c, oj4Var.e);
                            fn0 fn0Var2 = oj4Var.J;
                            if (fn0Var2 != null) {
                                fn0Var2.a(oj4Var.F[0], oj4Var.X, oj4Var.Y, oj4Var.E);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                ztb ztbVar = oj4Var.c0;
                SurfaceTexture surfaceTexture = oj4Var.x;
                bsc bscVar = (bsc) ztbVar.b;
                if (bscVar.a != null) {
                    bscVar.a.x0(new Surface(surfaceTexture));
                    break;
                }
                break;
        }
    }
}
