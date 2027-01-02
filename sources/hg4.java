// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg4 b;

    public /* synthetic */ hg4(jg4 jg4Var, byte b) {
        this.a = b;
        this.b = jg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mg4 mg4Var;
        byte b = this.a;
        jg4 jg4Var = this.b;
        switch (b) {
            case 0:
                jg4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 1:
                if (jg4Var.f) {
                    jg4Var.a();
                    if (jg4Var.y) {
                        jg4Var.x.updateTexImage();
                        jg4Var.x.getTransformMatrix(jg4Var.H);
                        jg4Var.d();
                        jg4Var.y = false;
                        ng4 ng4Var = jg4Var.N;
                        ng4Var.P0 = jg4Var.H;
                        ng4Var.W0 = false;
                        jg4Var.J = true;
                    }
                    if (jg4Var.d0) {
                        if (!jg4Var.h || ((mg4Var = jg4Var.N.f1) != null && !mg4Var.P())) {
                            if (jg4Var.f0 == null || jg4Var.J) {
                                GLES20.glViewport(0, 0, jg4Var.Y, jg4Var.Z);
                                jg4Var.N.f();
                                jg4Var.N.d();
                                if (jg4Var.f0 == null) {
                                    jg4Var.N.e();
                                }
                                jg4Var.N.c();
                                jg4Var.X = jg4Var.N.b();
                                jg4Var.g0 = true;
                            }
                            if (jg4Var.g0) {
                                GLES20.glViewport(0, 0, jg4Var.n, jg4Var.r);
                                GLES20.glBindFramebuffer(36160, 0);
                                int g = jg4Var.N.g(!jg4Var.X ? 1 : 0);
                                GLES20.glUseProgram(jg4Var.O);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, g);
                                GLES20.glUniform1i(jg4Var.R, 0);
                                GLES20.glEnableVertexAttribArray(jg4Var.Q);
                                int i = jg4Var.Q;
                                FloatBuffer floatBuffer = jg4Var.c0;
                                if (floatBuffer == null) {
                                    floatBuffer = jg4Var.N.a1;
                                }
                                GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                                GLES20.glEnableVertexAttribArray(jg4Var.P);
                                GLES20.glVertexAttribPointer(jg4Var.P, 2, 5126, false, 8, (Buffer) jg4Var.N.Z0);
                                GLES20.glDrawArrays(5, 0, 4);
                                jg4Var.b.eglSwapBuffers(jg4Var.c, jg4Var.e);
                                pn0 pn0Var = jg4Var.M;
                                if (pn0Var != null) {
                                    pn0Var.a(g, jg4Var.Y, jg4Var.Z, null);
                                    break;
                                }
                            }
                        } else {
                            GLES20.glViewport(0, 0, jg4Var.n, jg4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(jg4Var.S);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, jg4Var.I[0]);
                            GLES20.glUniform1i(jg4Var.W, 0);
                            GLES20.glEnableVertexAttribArray(jg4Var.V);
                            int i2 = jg4Var.V;
                            FloatBuffer floatBuffer2 = jg4Var.c0;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = jg4Var.N.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(jg4Var.T);
                            GLES20.glVertexAttribPointer(jg4Var.T, 2, 5126, false, 8, (Buffer) jg4Var.N.b1);
                            GLES20.glUniformMatrix4fv(jg4Var.U, 1, false, jg4Var.H, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            jg4Var.b.eglSwapBuffers(jg4Var.c, jg4Var.e);
                            pn0 pn0Var2 = jg4Var.M;
                            if (pn0Var2 != null) {
                                pn0Var2.a(jg4Var.I[0], jg4Var.a0, jg4Var.b0, jg4Var.H);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                d4b d4bVar = jg4Var.f0;
                SurfaceTexture surfaceTexture = jg4Var.x;
                xlf xlfVar = (xlf) d4bVar.b;
                if (xlfVar.a != null) {
                    xlfVar.a.x0(new Surface(surfaceTexture));
                    break;
                }
                break;
        }
    }
}
