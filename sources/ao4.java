// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co4 b;

    public /* synthetic */ ao4(co4 co4Var, byte b) {
        this.a = b;
        this.b = co4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        eo4 eo4Var;
        byte b = this.a;
        co4 co4Var = this.b;
        switch (b) {
            case 0:
                co4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 1:
                if (co4Var.f) {
                    co4Var.a();
                    if (co4Var.y) {
                        co4Var.x.updateTexImage();
                        co4Var.x.getTransformMatrix(co4Var.H);
                        co4Var.d();
                        co4Var.y = false;
                        fo4 fo4Var = co4Var.N;
                        fo4Var.P0 = co4Var.H;
                        fo4Var.W0 = false;
                        co4Var.J = true;
                    }
                    if (co4Var.d0) {
                        if (!co4Var.h || ((eo4Var = co4Var.N.f1) != null && !eo4Var.x())) {
                            if (co4Var.f0 == null || co4Var.J) {
                                GLES20.glViewport(0, 0, co4Var.Y, co4Var.Z);
                                co4Var.N.f();
                                co4Var.N.d();
                                if (co4Var.f0 == null) {
                                    co4Var.N.e();
                                }
                                co4Var.N.c();
                                co4Var.X = co4Var.N.b();
                                co4Var.g0 = true;
                            }
                            if (co4Var.g0) {
                                GLES20.glViewport(0, 0, co4Var.n, co4Var.r);
                                GLES20.glBindFramebuffer(36160, 0);
                                int g = co4Var.N.g(!co4Var.X ? 1 : 0);
                                GLES20.glUseProgram(co4Var.O);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, g);
                                GLES20.glUniform1i(co4Var.R, 0);
                                GLES20.glEnableVertexAttribArray(co4Var.Q);
                                int i = co4Var.Q;
                                FloatBuffer floatBuffer = co4Var.c0;
                                if (floatBuffer == null) {
                                    floatBuffer = co4Var.N.a1;
                                }
                                GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                                GLES20.glEnableVertexAttribArray(co4Var.P);
                                GLES20.glVertexAttribPointer(co4Var.P, 2, 5126, false, 8, (Buffer) co4Var.N.Z0);
                                GLES20.glDrawArrays(5, 0, 4);
                                co4Var.b.eglSwapBuffers(co4Var.c, co4Var.e);
                                uo0 uo0Var = co4Var.M;
                                if (uo0Var != null) {
                                    uo0Var.a(g, co4Var.Y, co4Var.Z, null);
                                    break;
                                }
                            }
                        } else {
                            GLES20.glViewport(0, 0, co4Var.n, co4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(co4Var.S);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, co4Var.I[0]);
                            GLES20.glUniform1i(co4Var.W, 0);
                            GLES20.glEnableVertexAttribArray(co4Var.V);
                            int i2 = co4Var.V;
                            FloatBuffer floatBuffer2 = co4Var.c0;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = co4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(co4Var.T);
                            GLES20.glVertexAttribPointer(co4Var.T, 2, 5126, false, 8, (Buffer) co4Var.N.b1);
                            GLES20.glUniformMatrix4fv(co4Var.U, 1, false, co4Var.H, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            co4Var.b.eglSwapBuffers(co4Var.c, co4Var.e);
                            uo0 uo0Var2 = co4Var.M;
                            if (uo0Var2 != null) {
                                uo0Var2.a(co4Var.I[0], co4Var.a0, co4Var.b0, co4Var.H);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                tjd tjdVar = co4Var.f0;
                SurfaceTexture surfaceTexture = co4Var.x;
                zhe zheVar = (zhe) tjdVar.b;
                if (zheVar.a != null) {
                    zheVar.a.x0(new Surface(surfaceTexture));
                    break;
                }
                break;
        }
    }
}
