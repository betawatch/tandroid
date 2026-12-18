// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.opengl.GLES20;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import java.util.zip.Inflater;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sc8 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public h5c D;
    public boolean E;
    public final tn0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public it8 a;
    public tg8 b;
    public cua c;
    public cua d;
    public nq9 f;
    public final g4b g;
    public RectF h;
    public v21 i;
    public h5c k;
    public h5c l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public ty w;
    public final float[] x;
    public float[] y;
    public h5c z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final fq9 e = new fq9();

    public sc8(g4b g4bVar, Bitmap bitmap, int i, tn0 tn0Var) {
        this.F = tn0Var;
        this.g = g4bVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) g4bVar.a) * ((int) g4bVar.b)) << 2);
        this.x = r9f.b(g4bVar.a, g4bVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(g4bVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(g4bVar.b);
        this.m.putFloat(g4bVar.a);
        this.m.putFloat(g4bVar.b);
        this.m.rewind();
        if (this.n == null) {
            ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(32);
            this.n = allocateDirect2;
            allocateDirect2.order(ByteOrder.nativeOrder());
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.rewind();
        }
    }

    public final void a(boolean z) {
        int i = this.o;
        int[] iArr = this.t;
        if (i != 0) {
            iArr[0] = i;
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.o = 0;
        }
        h5c h5cVar = this.k;
        if (h5cVar != null) {
            h5cVar.a(z);
        }
        h5c h5cVar2 = this.D;
        if (h5cVar2 != null) {
            h5cVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (h5c h5cVar3 : hashMap.values()) {
            if (h5cVar3 != null) {
                h5cVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        h5c h5cVar4 = this.z;
        if (h5cVar4 != null) {
            h5cVar4.a(true);
        }
        h5c h5cVar5 = this.l;
        if (h5cVar5 != null) {
            h5cVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (xta xtaVar : map.values()) {
                if (xtaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    xtaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        uof.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            g4b g4bVar = this.g;
            GLES20.glViewport(0, 0, (int) g4bVar.a, (int) g4bVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        it8 it8Var = this.a;
        if (it8Var != null) {
            it8Var.B1();
        }
        fq9 fq9Var = this.e;
        fq9Var.h = 0;
        fq9Var.g = 0.0d;
        ByteBuffer byteBuffer = fq9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(tg8 tg8Var, int i, boolean z, f16 f16Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new np3(this, tg8Var, i, z, f16Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ty d(tg8 tg8Var, int i, RectF rectF) {
        ty m;
        it8 it8Var;
        Object obj;
        boolean z;
        v21 v21Var = this.i;
        if (tg8Var != null) {
            v21Var = tg8Var.e;
        }
        v21 v21Var2 = v21Var;
        if (this.F == null || !(((z = v21Var2 instanceof p21)) || (v21Var2 instanceof r21))) {
            m = m(rectF, false);
        } else {
            boolean z2 = this.E;
            if (rectF == null || !rectF.setIntersect(rectF, f())) {
                m = null;
            } else {
                ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, false, false).c;
                Object obj2 = this.a.b;
                ty tyVar = new ty(byteBuffer, 0, rectF);
                ByteBuffer byteBuffer2 = (ByteBuffer) h(rectF, true, true, false).c;
                Object obj3 = this.a.b;
                ((nq9) this.a.b).b.b(UUID.randomUUID(), new ho7((Object) this, (Object) tyVar, (Object) new ty(byteBuffer2, 1, rectF), z2, (byte) 6));
                m = tyVar;
            }
            this.E = z;
        }
        this.s++;
        int i2 = (this.F == null || !((v21Var2 instanceof p21) || (v21Var2 instanceof r21))) ? 1 : 2;
        for (int i3 = 0; i3 < i2; i3++) {
            GLES20.glBindFramebuffer(36160, i());
            int j = j();
            if (this.F != null && (((v21Var2 instanceof p21) && i3 == 0) || ((v21Var2 instanceof r21) && i3 == 1))) {
                h5c h5cVar = this.D;
                j = h5cVar != null ? h5cVar.c() : 0;
            }
            if (i3 == 1 && (v21Var2 instanceof p21)) {
                v21Var2 = new r21();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            g4b g4bVar = this.g;
            GLES20.glViewport(0, 0, (int) g4bVar.a, (int) g4bVar.b);
            xta xtaVar = (xta) this.r.get(v21Var2.h(1));
            if (xtaVar == null) {
                return null;
            }
            GLES20.glUseProgram(xtaVar.a);
            GLES20.glUniformMatrix4fv(xtaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(xtaVar.d("texture"), 0);
            GLES20.glUniform1i(xtaVar.d("mask"), 1);
            xta.a(xtaVar.d("color"), lq2.o(i, (int) (v21Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (v21Var2 instanceof p21) {
                GLES20.glUniform1i(xtaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                tn0 tn0Var = this.F;
                if (tn0Var != null) {
                    obj = tn0Var.h;
                    yn0 yn0Var = tn0Var.m;
                    GLES20.glBindTexture(3553, yn0Var != null ? yn0Var.s[2] : -1);
                    GLES20.glBlendFunc(1, 0);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                    GLES20.glEnableVertexAttribArray(1);
                    if (obj == null) {
                        synchronized (obj) {
                            GLES20.glDrawArrays(5, 0, 4);
                        }
                    } else {
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                    GLES20.glBindTexture(3553, j());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                } else {
                    GLES20.glBindTexture(3553, this.z.c());
                }
            }
            obj = null;
            GLES20.glBlendFunc(1, 0);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            if (obj == null) {
            }
            GLES20.glBindTexture(3553, j());
            GLES20.glTexParameteri(3553, 10241, 9729);
        }
        GLES20.glBindFramebuffer(36160, 0);
        if (this.s <= 0 && (it8Var = this.a) != null) {
            it8Var.B1();
        }
        this.s--;
        fq9 fq9Var = this.e;
        fq9Var.h = 0;
        fq9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = fq9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final ty e(cua cuaVar, int i, RectF rectF) {
        v21 v21Var = cuaVar.a;
        if (v21Var == null) {
            v21Var = this.i;
        }
        ty m = m(rectF, this.F != null && (v21Var instanceof p21));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        g4b g4bVar = this.g;
        GLES20.glViewport(0, 0, (int) g4bVar.a, (int) g4bVar.b);
        xta xtaVar = (xta) this.r.get(v21Var.h(1));
        if (xtaVar == null) {
            return null;
        }
        GLES20.glUseProgram(xtaVar.a);
        GLES20.glUniformMatrix4fv(xtaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(xtaVar.d("texture"), 0);
        GLES20.glUniform1i(xtaVar.d("mask"), 1);
        xta.a(xtaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((v21Var instanceof p21) && this.z != null) {
            GLES20.glUniform1i(xtaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (v21Var instanceof u21) {
            GLES20.glUniform1i(xtaVar.d(TeXSymbolParser.TYPE_ATTR), cuaVar.a.n());
            GLES20.glUniform2f(xtaVar.d("resolution"), g4bVar.a, g4bVar.b);
            GLES20.glUniform2f(xtaVar.d("center"), cuaVar.b, cuaVar.c);
            GLES20.glUniform2f(xtaVar.d("radius"), cuaVar.d, cuaVar.e);
            GLES20.glUniform1f(xtaVar.d("thickness"), cuaVar.f);
            GLES20.glUniform1f(xtaVar.d("rounding"), cuaVar.g);
            GLES20.glUniform2f(xtaVar.d("middle"), cuaVar.i, cuaVar.j);
            GLES20.glUniform1f(xtaVar.d("rotation"), cuaVar.h);
            GLES20.glUniform1i(xtaVar.d("fill"), cuaVar.l ? 1 : 0);
            GLES20.glUniform1f(xtaVar.d("arrowTriangleLength"), cuaVar.k);
            GLES20.glUniform1i(xtaVar.d("composite"), 1);
            GLES20.glUniform1i(xtaVar.d("clear"), 0);
        }
        GLES20.glBlendFunc(1, 0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
        GLES20.glEnableVertexAttribArray(1);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glBindFramebuffer(36160, 0);
        it8 it8Var = this.a;
        if (it8Var != null && this.s <= 0) {
            it8Var.B1();
        }
        this.s--;
        fq9 fq9Var = this.e;
        fq9Var.h = 0;
        fq9Var.g = 0.0d;
        ByteBuffer byteBuffer = fq9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.J = 0.0f;
        this.H = false;
        this.I = 0.0f;
        this.d = null;
        this.b = null;
        this.c = null;
        return m;
    }

    public final RectF f() {
        g4b g4bVar = this.g;
        return new RectF(0.0f, 0.0f, g4bVar.a, g4bVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = h5c.b(this.g);
        this.p = b;
        return b;
    }

    public final bb4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        h5c h5cVar;
        bb4 bb4Var;
        xta xtaVar;
        h5c h5cVar2;
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int width = (int) rectF.width();
        int height = (int) rectF.height();
        GLES20.glGenFramebuffers(1, this.t, 0);
        int i3 = this.t[0];
        GLES20.glBindFramebuffer(36160, i3);
        GLES20.glGenTextures(1, this.t, 0);
        int i4 = this.t[0];
        GLES20.glBindTexture(3553, i4);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9728);
        GLES20.glTexImage2D(3553, 0, 6408, width, height, 0, 6408, 5121, null);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i4, 0);
        g4b g4bVar = this.g;
        GLES20.glViewport(0, 0, (int) g4bVar.a, (int) g4bVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            xta xtaVar2 = (xta) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (xtaVar2 != null) {
                GLES20.glUseProgram(xtaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = r9f.c(this.x, r9f.a(matrix));
                GLES20.glUniformMatrix4fv(xtaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(xtaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (h5cVar = this.D) == null) ? j() : h5cVar.c());
                } else {
                    GLES20.glUniform1i(xtaVar2.d("texture"), 1);
                    GLES20.glUniform1i(xtaVar2.d("mask"), 0);
                    GLES20.glUniform1f(xtaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (h5cVar2 = this.D) == null) ? j() : h5cVar2.c());
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                }
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                GLES20.glBlendFunc(1, 0);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glDrawArrays(5, 0, 4);
                if (z3 && !z2 && (xtaVar = (xta) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(xtaVar.a);
                    GLES20.glUniformMatrix4fv(xtaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(xtaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(xtaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(xtaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    yn0 yn0Var = this.F.m;
                    GLES20.glBindTexture(3553, yn0Var != null ? yn0Var.s[2] : -1);
                    GLES20.glUniform1f(xtaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(xtaVar.d("mask"), 2);
                    GLES20.glActiveTexture(33986);
                    GLES20.glBindTexture(3553, j());
                    GLES20.glBlendFunc(1, 771);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                    GLES20.glEnableVertexAttribArray(1);
                    synchronized (this.F.h) {
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                }
                this.u.limit((width * height) << 2);
                GLES20.glReadPixels(0, 0, width, height, 6408, 5121, this.u);
                byte b = 18;
                if (z) {
                    bb4Var = new bb4(obj, this.u, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    bb4Var = new bb4(createBitmap, obj, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return bb4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            uof.a();
        }
        return this.o;
    }

    public final int j() {
        h5c h5cVar = this.k;
        if (h5cVar != null) {
            return h5cVar.c();
        }
        return 0;
    }

    public final void k(cua cuaVar) {
        if (cuaVar == null) {
            return;
        }
        this.f.f(new oc8(this, cuaVar, (byte) 0));
    }

    public final void l(tg8 tg8Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        jw8[] jw8VarArr;
        double d2;
        double d3;
        float atan2;
        jw8 jw8Var;
        float f;
        double d4;
        boolean z3;
        jw8 jw8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = tg8Var;
        if (tg8Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            uof.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                g4b g4bVar = this.g;
                GLES20.glViewport(0, 0, (int) g4bVar.a, (int) g4bVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                v21 v21Var = tg8Var.e;
                int i3 = 2;
                xta xtaVar = (xta) map.get(v21Var.h(2));
                if (xtaVar == null) {
                    return;
                }
                GLES20.glUseProgram(xtaVar.a);
                h5c h5cVar = (h5c) this.j.get(Integer.valueOf(v21Var.k()));
                if (h5cVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    h5cVar = new h5c(BitmapFactory.decodeResource(a.b.getResources(), v21Var.k(), options));
                    this.j.put(Integer.valueOf(v21Var.k()), h5cVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, h5cVar.c());
                GLES20.glUniformMatrix4fv(xtaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(xtaVar.d("texture"), 0);
                fq9 fq9Var = this.e;
                if (z2) {
                    fq9Var.f = 1.0f;
                } else {
                    fq9Var.f = this.f.getScaleX();
                }
                fq9 fq9Var2 = this.e;
                fq9Var2.a = tg8Var.d;
                fq9Var2.b = tg8Var.e.j();
                fq9Var2.c = z2 ? 1.0f : tg8Var.e.a();
                tg8Var.e.getClass();
                fq9Var2.d = 0.0f;
                fq9Var2.e = tg8Var.e.g();
                Vector vector = tg8Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = tg8Var.b;
                    if (size == 1) {
                        jw8[] jw8VarArr2 = new jw8[vector2.size()];
                        vector2.toArray(jw8VarArr2);
                        jw8 jw8Var3 = jw8VarArr2[0];
                        float f6 = ((fq9Var2.a * fq9Var2.e) * 1.0f) / fq9Var2.f;
                        jw8Var3.getClass();
                        PointF pointF = new PointF((float) jw8Var3.a, (float) jw8Var3.b);
                        float f7 = Math.abs(fq9Var2.d) > 0.0f ? fq9Var2.d : 0.0f;
                        float f8 = fq9Var2.c;
                        fq9Var2.c();
                        fq9Var2.b(1);
                        fq9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        jw8[] jw8VarArr3 = new jw8[size2];
                        vector2.toArray(jw8VarArr3);
                        fq9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            jw8 jw8Var4 = jw8VarArr3[i4];
                            int i5 = i4 + 1;
                            jw8 jw8Var5 = jw8VarArr3[i5];
                            double a = jw8Var4.a(jw8Var5);
                            int i6 = size2;
                            double d6 = jw8Var5.a - jw8Var4.a;
                            int i7 = i3;
                            double d7 = jw8Var5.b - jw8Var4.b;
                            double d8 = jw8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - jw8Var4.c;
                            jw8 jw8Var6 = new jw8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(fq9Var2.d) > f9) {
                                jw8[] jw8VarArr4 = jw8VarArr3;
                                atan2 = fq9Var2.d;
                                jw8VarArr = jw8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                jw8VarArr = jw8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((fq9Var2.a * d3) * fq9Var2.e) * 1.0d) / fq9Var2.f);
                            double max = Math.max(1.0f, fq9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                jw8Var = new jw8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                jw8Var = jw8Var6;
                            }
                            float min = Math.min(1.0f, fq9Var2.c * 1.15f);
                            boolean z4 = jw8Var4.d;
                            boolean z5 = jw8Var5.d;
                            jw8[] jw8VarArr5 = jw8VarArr;
                            int ceil = (int) Math.ceil((a - fq9Var2.g) / max);
                            int i8 = fq9Var2.h;
                            fq9Var2.b(ceil);
                            ByteBuffer byteBuffer = fq9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < fq9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = fq9Var2.g;
                            jw8 jw8Var7 = new jw8(jw8Var4.a + (jw8Var.a * d12), jw8Var4.b + (jw8Var.b * d12), jw8Var4.c + (jw8Var.c * d12));
                            double d13 = d12;
                            jw8 jw8Var8 = jw8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    jw8Var2 = jw8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                jw8Var2 = jw8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                jw8 jw8Var9 = jw8Var8;
                                boolean a2 = fq9Var2.a(new PointF((float) jw8Var8.a, (float) jw8Var8.b), f2, f3, z4 ? min : fq9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                jw8 jw8Var10 = new jw8(jw8Var9.a + (jw8Var.a * max), jw8Var9.b + (jw8Var.b * max), jw8Var9.c + (jw8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                jw8Var8 = jw8Var10;
                                jw8Var5 = jw8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                fq9Var2.b(1);
                                fq9Var2.a(new PointF((float) jw8Var2.a, (float) jw8Var2.b), f2, f3, min, -1);
                            }
                            fq9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            jw8VarArr3 = jw8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    tg8Var.a = fq9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = fq9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = fq9Var2.j;
                        if (byteBuffer2 != null && fq9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = fq9Var2.j.getFloat();
                            float f13 = fq9Var2.j.getFloat();
                            float f14 = fq9Var2.j.getFloat();
                            float f15 = fq9Var2.j.getFloat();
                            float f16 = fq9Var2.j.getFloat();
                            RectF rectF2 = new RectF(f12 - f14, f13 - f14, f12 + f14, f13 + f14);
                            float f17 = rectF2.left;
                            float f18 = rectF2.top;
                            float f19 = rectF2.right;
                            float f20 = rectF2.bottom;
                            float[] fArr = new float[8];
                            fArr[0] = f17;
                            fArr[1] = f18;
                            fArr[i9] = f19;
                            fArr[3] = f18;
                            fArr[4] = f17;
                            fArr[5] = f20;
                            fArr[6] = f19;
                            fArr[7] = f20;
                            float centerX = rectF2.centerX();
                            float centerY = rectF2.centerY();
                            Matrix matrix = new Matrix();
                            matrix.setRotate((float) Math.toDegrees(f15), centerX, centerY);
                            matrix.mapPoints(fArr);
                            matrix.mapRect(rectF2);
                            rectF2.left = (int) Math.floor(rectF2.left);
                            rectF2.top = (int) Math.floor(rectF2.top);
                            rectF2.right = (int) Math.ceil(rectF2.right);
                            rectF2.bottom = (int) Math.ceil(rectF2.bottom);
                            rectF.union(rectF2);
                            if (i12 != 0) {
                                c = 0;
                                asFloatBuffer.put(fArr[0]);
                                c2 = 1;
                                asFloatBuffer.put(fArr[1]);
                                f4 = 0.0f;
                                asFloatBuffer.put(0.0f);
                                asFloatBuffer.put(0.0f);
                                asFloatBuffer.put(f16);
                                i12++;
                            } else {
                                f4 = 0.0f;
                                c = 0;
                                c2 = 1;
                            }
                            asFloatBuffer.put(fArr[c]);
                            asFloatBuffer.put(fArr[c2]);
                            asFloatBuffer.put(f4);
                            asFloatBuffer.put(f4);
                            asFloatBuffer.put(f16);
                            asFloatBuffer.put(fArr[i9]);
                            asFloatBuffer.put(fArr[3]);
                            asFloatBuffer.put(1.0f);
                            asFloatBuffer.put(f4);
                            asFloatBuffer.put(f16);
                            asFloatBuffer.put(fArr[4]);
                            asFloatBuffer.put(fArr[5]);
                            asFloatBuffer.put(f4);
                            asFloatBuffer.put(1.0f);
                            asFloatBuffer.put(f16);
                            asFloatBuffer.put(fArr[6]);
                            asFloatBuffer.put(fArr[7]);
                            asFloatBuffer.put(1.0f);
                            asFloatBuffer.put(1.0f);
                            asFloatBuffer.put(f16);
                            int i14 = i12 + 4;
                            if (i13 != i11) {
                                asFloatBuffer.put(fArr[6]);
                                asFloatBuffer.put(fArr[7]);
                                asFloatBuffer.put(1.0f);
                                asFloatBuffer.put(1.0f);
                                asFloatBuffer.put(f16);
                                i12 += 5;
                            } else {
                                i12 = i14;
                            }
                        }
                        asFloatBuffer.position(0);
                        GLES20.glVertexAttribPointer(0, 2, 5126, false, 20, (Buffer) asFloatBuffer.slice());
                        GLES20.glEnableVertexAttribArray(0);
                        asFloatBuffer.position(i9);
                        GLES20.glVertexAttribPointer(1, 2, 5126, true, 20, (Buffer) asFloatBuffer.slice());
                        GLES20.glEnableVertexAttribArray(1);
                        asFloatBuffer.position(4);
                        GLES20.glVertexAttribPointer(2, 1, 5126, true, 20, (Buffer) asFloatBuffer.slice());
                        GLES20.glEnableVertexAttribArray(2);
                        i = 0;
                        GLES20.glDrawArrays(5, 0, i12);
                    }
                }
                i2 = 36160;
            } else {
                i = 0;
                i2 = 36160;
            }
            GLES20.glBindFramebuffer(i2, i);
            it8 it8Var = this.a;
            if (it8Var != null) {
                it8Var.B1();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final ty m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, z, false).c;
        Object obj = this.a.b;
        ty tyVar = new ty(byteBuffer, z ? 1 : 0, rectF);
        ((nq9) this.a.b).b.b(UUID.randomUUID(), new qc8(this, tyVar, (byte) 1));
        return tyVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, tg8 tg8Var, float f) {
        Object obj;
        if (tg8Var != null) {
            v21 v21Var = tg8Var.e;
            if (v21Var == null) {
                v21Var = this.i;
            }
            boolean z = this.G && ((v21Var instanceof t21) || (v21Var instanceof r21));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(v21Var.h(0));
            sb.append(z ? "_masking" : "");
            xta xtaVar = (xta) map.get(sb.toString());
            if (xtaVar == null) {
                return;
            }
            GLES20.glUseProgram(xtaVar.a);
            GLES20.glUniformMatrix4fv(xtaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(xtaVar.d("texture"), 0);
            GLES20.glUniform1i(xtaVar.d("mask"), 1);
            xta.a(xtaVar.d("color"), lq2.o(tg8Var.c, (int) (v21Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(xtaVar.d("otexture"), 2);
                GLES20.glUniform1f(xtaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (v21Var instanceof p21) {
                GLES20.glUniform1i(xtaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                tn0 tn0Var = this.F;
                if (tn0Var != null) {
                    obj = tn0Var.h;
                    yn0 yn0Var = tn0Var.m;
                    GLES20.glBindTexture(3553, yn0Var != null ? yn0Var.s[2] : -1);
                    GLES20.glBlendFunc(1, 771);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                    GLES20.glEnableVertexAttribArray(1);
                    if (obj == null) {
                        synchronized (obj) {
                            GLES20.glDrawArrays(5, 0, 4);
                        }
                    } else {
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                    uof.a();
                }
                h5c h5cVar = this.z;
                if (h5cVar != null) {
                    GLES20.glBindTexture(3553, h5cVar.c());
                }
            }
            obj = null;
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            if (obj == null) {
            }
            uof.a();
        }
    }

    public final void o(int i, int i2, cua cuaVar, float f) {
        xta xtaVar;
        if (cuaVar != null) {
            v21 v21Var = this.i;
            u21 u21Var = cuaVar.a;
            if (u21Var != null && i == this.q) {
                v21Var = u21Var;
            }
            if (v21Var == null || this.f == null || (xtaVar = (xta) this.r.get(v21Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(xtaVar.a);
            GLES20.glUniformMatrix4fv(xtaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(xtaVar.d("texture"), 0);
            GLES20.glUniform1i(xtaVar.d("mask"), 1);
            xta.a(xtaVar.d("color"), lq2.o(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (v21Var instanceof u21) {
                GLES20.glUniform1i(xtaVar.d(TeXSymbolParser.TYPE_ATTR), ((u21) v21Var).n());
                int d = xtaVar.d("resolution");
                g4b g4bVar = this.g;
                GLES20.glUniform2f(d, g4bVar.a, g4bVar.b);
                GLES20.glUniform2f(xtaVar.d("center"), cuaVar.b, cuaVar.c);
                GLES20.glUniform2f(xtaVar.d("radius"), cuaVar.d, cuaVar.e);
                GLES20.glUniform1f(xtaVar.d("thickness"), cuaVar.f);
                GLES20.glUniform1f(xtaVar.d("rounding"), cuaVar.g);
                GLES20.glUniform2f(xtaVar.d("middle"), cuaVar.i, cuaVar.j);
                GLES20.glUniform1f(xtaVar.d("rotation"), cuaVar.h);
                GLES20.glUniform1i(xtaVar.d("fill"), cuaVar.l ? 1 : 0);
                GLES20.glUniform1f(xtaVar.d("arrowTriangleLength"), cuaVar.k);
                GLES20.glUniform1i(xtaVar.d("composite"), 0);
                GLES20.glUniform1i(xtaVar.d("clear"), cuaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            uof.a();
        }
    }

    public final void p(ty tyVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        it8 it8Var;
        h5c h5cVar;
        if (tyVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) tyVar.d);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Inflater inflater = new Inflater(true);
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read != -1) {
                        inflater.setInput(bArr, 0, read);
                    }
                    while (true) {
                        int inflate = inflater.inflate(bArr2, 0, 1024);
                        if (inflate == 0) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr2, 0, inflate);
                        }
                    }
                    if (inflater.finished()) {
                        break;
                    } else {
                        inflater.needsInput();
                    }
                }
                inflater.end();
                ByteBuffer wrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                byteArrayOutputStream.close();
                fileInputStream.close();
                byteBuffer = wrap;
            } catch (Exception e) {
                pj4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (tyVar.b && (h5cVar = this.D) != null) {
                j = h5cVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) tyVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) tyVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (it8Var = this.a) != null) {
                it8Var.B1();
            }
            if (!z || (file = (File) tyVar.d) == null) {
                return;
            }
            file.delete();
            tyVar.d = null;
        }
    }

    public final void q(v21 v21Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = v21Var;
        if ((v21Var instanceof p21) && (bitmap = this.A) != null && this.F == null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = this.B;
            if (i == 90 || i == 270 || i == -90) {
                height = width;
                width = height;
            }
            if (this.C == null) {
                this.C = Bitmap.createBitmap((int) (width / 8.0f), (int) (height / 8.0f), Bitmap.Config.ARGB_8888);
            }
            Canvas canvas = new Canvas(this.C);
            canvas.save();
            canvas.scale(0.125f, 0.125f);
            if (this.M != null) {
                this.M = new Paint(1);
            }
            canvas.save();
            canvas.rotate(i);
            if (i == 90) {
                canvas.translate(0.0f, -width);
            } else if (i == 180) {
                canvas.translate(-width, -height);
            } else if (i == 270) {
                canvas.translate(-height, 0.0f);
            }
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.M);
            canvas.restore();
            nq9 nq9Var = this.f;
            if (nq9Var != null && (c = nq9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            h5c h5cVar = this.z;
            if (h5cVar != null) {
                h5cVar.a(false);
            }
            this.z = new h5c(this.C);
        }
    }
}
