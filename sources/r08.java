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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r08 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public wqb D;
    public boolean E;
    public final tl0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public es8 a;
    public o48 b;
    public mga c;
    public mga d;
    public ee9 f;
    public final jqa g;
    public RectF h;
    public w01 i;
    public wqb k;
    public wqb l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public qx w;
    public final float[] x;
    public float[] y;
    public wqb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final wd9 e = new wd9();

    public r08(jqa jqaVar, Bitmap bitmap, int i, tl0 tl0Var) {
        this.F = tl0Var;
        this.g = jqaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) jqaVar.a) * ((int) jqaVar.b)) << 2);
        this.x = cse.b(jqaVar.a, jqaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(jqaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(jqaVar.b);
        this.m.putFloat(jqaVar.a);
        this.m.putFloat(jqaVar.b);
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
        wqb wqbVar = this.k;
        if (wqbVar != null) {
            wqbVar.a(z);
        }
        wqb wqbVar2 = this.D;
        if (wqbVar2 != null) {
            wqbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (wqb wqbVar3 : hashMap.values()) {
            if (wqbVar3 != null) {
                wqbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        wqb wqbVar4 = this.z;
        if (wqbVar4 != null) {
            wqbVar4.a(true);
        }
        wqb wqbVar5 = this.l;
        if (wqbVar5 != null) {
            wqbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (iga igaVar : map.values()) {
                if (igaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    igaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        c7f.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            jqa jqaVar = this.g;
            GLES20.glViewport(0, 0, (int) jqaVar.a, (int) jqaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        es8 es8Var = this.a;
        if (es8Var != null) {
            es8Var.a0();
        }
        wd9 wd9Var = this.e;
        wd9Var.h = 0;
        wd9Var.g = 0.0d;
        ByteBuffer byteBuffer = wd9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(o48 o48Var, int i, boolean z, bs5 bs5Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new sk3(this, o48Var, i, z, bs5Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qx d(o48 o48Var, int i, RectF rectF) {
        qx m;
        es8 es8Var;
        Object obj;
        boolean z;
        w01 w01Var = this.i;
        if (o48Var != null) {
            w01Var = o48Var.e;
        }
        w01 w01Var2 = w01Var;
        if (this.F == null || !(((z = w01Var2 instanceof q01)) || (w01Var2 instanceof s01))) {
            m = m(rectF, false);
        } else {
            boolean z2 = this.E;
            if (rectF == null || !rectF.setIntersect(rectF, f())) {
                m = null;
            } else {
                ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, false, false).c;
                Object obj2 = this.a.b;
                qx qxVar = new qx(byteBuffer, 0, rectF);
                ByteBuffer byteBuffer2 = (ByteBuffer) h(rectF, true, true, false).c;
                Object obj3 = this.a.b;
                ((ee9) this.a.b).b.b(UUID.randomUUID(), new vd7((Object) this, (Object) qxVar, (Object) new qx(byteBuffer2, 1, rectF), z2, (byte) 5));
                m = qxVar;
            }
            this.E = z;
        }
        this.s++;
        int i2 = (this.F == null || !((w01Var2 instanceof q01) || (w01Var2 instanceof s01))) ? 1 : 2;
        for (int i3 = 0; i3 < i2; i3++) {
            GLES20.glBindFramebuffer(36160, i());
            int j = j();
            if (this.F != null && (((w01Var2 instanceof q01) && i3 == 0) || ((w01Var2 instanceof s01) && i3 == 1))) {
                wqb wqbVar = this.D;
                j = wqbVar != null ? wqbVar.c() : 0;
            }
            if (i3 == 1 && (w01Var2 instanceof q01)) {
                w01Var2 = new s01();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            jqa jqaVar = this.g;
            GLES20.glViewport(0, 0, (int) jqaVar.a, (int) jqaVar.b);
            iga igaVar = (iga) this.r.get(w01Var2.h(1));
            if (igaVar == null) {
                return null;
            }
            GLES20.glUseProgram(igaVar.a);
            GLES20.glUniformMatrix4fv(igaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(igaVar.d("texture"), 0);
            GLES20.glUniform1i(igaVar.d("mask"), 1);
            iga.a(igaVar.d("color"), fn2.o(i, (int) (w01Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (w01Var2 instanceof q01) {
                GLES20.glUniform1i(igaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                tl0 tl0Var = this.F;
                if (tl0Var != null) {
                    obj = tl0Var.h;
                    yl0 yl0Var = tl0Var.m;
                    GLES20.glBindTexture(3553, yl0Var != null ? yl0Var.s[2] : -1);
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
        if (this.s <= 0 && (es8Var = this.a) != null) {
            es8Var.a0();
        }
        this.s--;
        wd9 wd9Var = this.e;
        wd9Var.h = 0;
        wd9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = wd9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final qx e(mga mgaVar, int i, RectF rectF) {
        w01 w01Var = mgaVar.a;
        if (w01Var == null) {
            w01Var = this.i;
        }
        qx m = m(rectF, this.F != null && (w01Var instanceof q01));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        jqa jqaVar = this.g;
        GLES20.glViewport(0, 0, (int) jqaVar.a, (int) jqaVar.b);
        iga igaVar = (iga) this.r.get(w01Var.h(1));
        if (igaVar == null) {
            return null;
        }
        GLES20.glUseProgram(igaVar.a);
        GLES20.glUniformMatrix4fv(igaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(igaVar.d("texture"), 0);
        GLES20.glUniform1i(igaVar.d("mask"), 1);
        iga.a(igaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((w01Var instanceof q01) && this.z != null) {
            GLES20.glUniform1i(igaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (w01Var instanceof v01) {
            GLES20.glUniform1i(igaVar.d(TeXSymbolParser.TYPE_ATTR), mgaVar.a.n());
            GLES20.glUniform2f(igaVar.d("resolution"), jqaVar.a, jqaVar.b);
            GLES20.glUniform2f(igaVar.d("center"), mgaVar.b, mgaVar.c);
            GLES20.glUniform2f(igaVar.d("radius"), mgaVar.d, mgaVar.e);
            GLES20.glUniform1f(igaVar.d("thickness"), mgaVar.f);
            GLES20.glUniform1f(igaVar.d("rounding"), mgaVar.g);
            GLES20.glUniform2f(igaVar.d("middle"), mgaVar.i, mgaVar.j);
            GLES20.glUniform1f(igaVar.d("rotation"), mgaVar.h);
            GLES20.glUniform1i(igaVar.d("fill"), mgaVar.l ? 1 : 0);
            GLES20.glUniform1f(igaVar.d("arrowTriangleLength"), mgaVar.k);
            GLES20.glUniform1i(igaVar.d("composite"), 1);
            GLES20.glUniform1i(igaVar.d("clear"), 0);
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
        es8 es8Var = this.a;
        if (es8Var != null && this.s <= 0) {
            es8Var.a0();
        }
        this.s--;
        wd9 wd9Var = this.e;
        wd9Var.h = 0;
        wd9Var.g = 0.0d;
        ByteBuffer byteBuffer = wd9Var.j;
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
        jqa jqaVar = this.g;
        return new RectF(0.0f, 0.0f, jqaVar.a, jqaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = wqb.b(this.g);
        this.p = b;
        return b;
    }

    public final ao4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        wqb wqbVar;
        ao4 ao4Var;
        iga igaVar;
        wqb wqbVar2;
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
        jqa jqaVar = this.g;
        GLES20.glViewport(0, 0, (int) jqaVar.a, (int) jqaVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            iga igaVar2 = (iga) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (igaVar2 != null) {
                GLES20.glUseProgram(igaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = cse.c(this.x, cse.a(matrix));
                GLES20.glUniformMatrix4fv(igaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(igaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (wqbVar = this.D) == null) ? j() : wqbVar.c());
                } else {
                    GLES20.glUniform1i(igaVar2.d("texture"), 1);
                    GLES20.glUniform1i(igaVar2.d("mask"), 0);
                    GLES20.glUniform1f(igaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (wqbVar2 = this.D) == null) ? j() : wqbVar2.c());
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
                if (z3 && !z2 && (igaVar = (iga) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(igaVar.a);
                    GLES20.glUniformMatrix4fv(igaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(igaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(igaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(igaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    yl0 yl0Var = this.F.m;
                    GLES20.glBindTexture(3553, yl0Var != null ? yl0Var.s[2] : -1);
                    GLES20.glUniform1f(igaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(igaVar.d("mask"), 2);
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
                byte b = 12;
                if (z) {
                    ao4Var = new ao4(obj, this.u, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    ao4Var = new ao4(createBitmap, obj, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return ao4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            c7f.a();
        }
        return this.o;
    }

    public final int j() {
        wqb wqbVar = this.k;
        if (wqbVar != null) {
            return wqbVar.c();
        }
        return 0;
    }

    public final void k(mga mgaVar) {
        if (mgaVar == null) {
            return;
        }
        this.f.f(new n08(this, mgaVar, (byte) 0));
    }

    public final void l(o48 o48Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        fk8[] fk8VarArr;
        double d2;
        double d3;
        float atan2;
        fk8 fk8Var;
        float f;
        double d4;
        boolean z3;
        fk8 fk8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = o48Var;
        if (o48Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            c7f.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                jqa jqaVar = this.g;
                GLES20.glViewport(0, 0, (int) jqaVar.a, (int) jqaVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                w01 w01Var = o48Var.e;
                int i3 = 2;
                iga igaVar = (iga) map.get(w01Var.h(2));
                if (igaVar == null) {
                    return;
                }
                GLES20.glUseProgram(igaVar.a);
                wqb wqbVar = (wqb) this.j.get(Integer.valueOf(w01Var.k()));
                if (wqbVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    wqbVar = new wqb(BitmapFactory.decodeResource(a.b.getResources(), w01Var.k(), options));
                    this.j.put(Integer.valueOf(w01Var.k()), wqbVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, wqbVar.c());
                GLES20.glUniformMatrix4fv(igaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(igaVar.d("texture"), 0);
                wd9 wd9Var = this.e;
                if (z2) {
                    wd9Var.f = 1.0f;
                } else {
                    wd9Var.f = this.f.getScaleX();
                }
                wd9 wd9Var2 = this.e;
                wd9Var2.a = o48Var.d;
                wd9Var2.b = o48Var.e.j();
                wd9Var2.c = z2 ? 1.0f : o48Var.e.a();
                o48Var.e.getClass();
                wd9Var2.d = 0.0f;
                wd9Var2.e = o48Var.e.g();
                Vector vector = o48Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = o48Var.b;
                    if (size == 1) {
                        fk8[] fk8VarArr2 = new fk8[vector2.size()];
                        vector2.toArray(fk8VarArr2);
                        fk8 fk8Var3 = fk8VarArr2[0];
                        float f6 = ((wd9Var2.a * wd9Var2.e) * 1.0f) / wd9Var2.f;
                        fk8Var3.getClass();
                        PointF pointF = new PointF((float) fk8Var3.a, (float) fk8Var3.b);
                        float f7 = Math.abs(wd9Var2.d) > 0.0f ? wd9Var2.d : 0.0f;
                        float f8 = wd9Var2.c;
                        wd9Var2.c();
                        wd9Var2.b(1);
                        wd9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        fk8[] fk8VarArr3 = new fk8[size2];
                        vector2.toArray(fk8VarArr3);
                        wd9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            fk8 fk8Var4 = fk8VarArr3[i4];
                            int i5 = i4 + 1;
                            fk8 fk8Var5 = fk8VarArr3[i5];
                            double a = fk8Var4.a(fk8Var5);
                            int i6 = size2;
                            double d6 = fk8Var5.a - fk8Var4.a;
                            int i7 = i3;
                            double d7 = fk8Var5.b - fk8Var4.b;
                            double d8 = fk8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - fk8Var4.c;
                            fk8 fk8Var6 = new fk8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(wd9Var2.d) > f9) {
                                fk8[] fk8VarArr4 = fk8VarArr3;
                                atan2 = wd9Var2.d;
                                fk8VarArr = fk8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                fk8VarArr = fk8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((wd9Var2.a * d3) * wd9Var2.e) * 1.0d) / wd9Var2.f);
                            double max = Math.max(1.0f, wd9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                fk8Var = new fk8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                fk8Var = fk8Var6;
                            }
                            float min = Math.min(1.0f, wd9Var2.c * 1.15f);
                            boolean z4 = fk8Var4.d;
                            boolean z5 = fk8Var5.d;
                            fk8[] fk8VarArr5 = fk8VarArr;
                            int ceil = (int) Math.ceil((a - wd9Var2.g) / max);
                            int i8 = wd9Var2.h;
                            wd9Var2.b(ceil);
                            ByteBuffer byteBuffer = wd9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < wd9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = wd9Var2.g;
                            fk8 fk8Var7 = new fk8(fk8Var4.a + (fk8Var.a * d12), fk8Var4.b + (fk8Var.b * d12), fk8Var4.c + (fk8Var.c * d12));
                            double d13 = d12;
                            fk8 fk8Var8 = fk8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    fk8Var2 = fk8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                fk8Var2 = fk8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                fk8 fk8Var9 = fk8Var8;
                                boolean a2 = wd9Var2.a(new PointF((float) fk8Var8.a, (float) fk8Var8.b), f2, f3, z4 ? min : wd9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                fk8 fk8Var10 = new fk8(fk8Var9.a + (fk8Var.a * max), fk8Var9.b + (fk8Var.b * max), fk8Var9.c + (fk8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                fk8Var8 = fk8Var10;
                                fk8Var5 = fk8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                wd9Var2.b(1);
                                wd9Var2.a(new PointF((float) fk8Var2.a, (float) fk8Var2.b), f2, f3, min, -1);
                            }
                            wd9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            fk8VarArr3 = fk8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    o48Var.a = wd9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = wd9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = wd9Var2.j;
                        if (byteBuffer2 != null && wd9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = wd9Var2.j.getFloat();
                            float f13 = wd9Var2.j.getFloat();
                            float f14 = wd9Var2.j.getFloat();
                            float f15 = wd9Var2.j.getFloat();
                            float f16 = wd9Var2.j.getFloat();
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
            es8 es8Var = this.a;
            if (es8Var != null) {
                es8Var.a0();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final qx m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, z, false).c;
        Object obj = this.a.b;
        qx qxVar = new qx(byteBuffer, z ? 1 : 0, rectF);
        ((ee9) this.a.b).b.b(UUID.randomUUID(), new p08(this, qxVar, (byte) 1));
        return qxVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, o48 o48Var, float f) {
        Object obj;
        if (o48Var != null) {
            w01 w01Var = o48Var.e;
            if (w01Var == null) {
                w01Var = this.i;
            }
            boolean z = this.G && ((w01Var instanceof u01) || (w01Var instanceof s01));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(w01Var.h(0));
            sb.append(z ? "_masking" : "");
            iga igaVar = (iga) map.get(sb.toString());
            if (igaVar == null) {
                return;
            }
            GLES20.glUseProgram(igaVar.a);
            GLES20.glUniformMatrix4fv(igaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(igaVar.d("texture"), 0);
            GLES20.glUniform1i(igaVar.d("mask"), 1);
            iga.a(igaVar.d("color"), fn2.o(o48Var.c, (int) (w01Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(igaVar.d("otexture"), 2);
                GLES20.glUniform1f(igaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (w01Var instanceof q01) {
                GLES20.glUniform1i(igaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                tl0 tl0Var = this.F;
                if (tl0Var != null) {
                    obj = tl0Var.h;
                    yl0 yl0Var = tl0Var.m;
                    GLES20.glBindTexture(3553, yl0Var != null ? yl0Var.s[2] : -1);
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
                    c7f.a();
                }
                wqb wqbVar = this.z;
                if (wqbVar != null) {
                    GLES20.glBindTexture(3553, wqbVar.c());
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
            c7f.a();
        }
    }

    public final void o(int i, int i2, mga mgaVar, float f) {
        iga igaVar;
        if (mgaVar != null) {
            w01 w01Var = this.i;
            v01 v01Var = mgaVar.a;
            if (v01Var != null && i == this.q) {
                w01Var = v01Var;
            }
            if (w01Var == null || this.f == null || (igaVar = (iga) this.r.get(w01Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(igaVar.a);
            GLES20.glUniformMatrix4fv(igaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(igaVar.d("texture"), 0);
            GLES20.glUniform1i(igaVar.d("mask"), 1);
            iga.a(igaVar.d("color"), fn2.o(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (w01Var instanceof v01) {
                GLES20.glUniform1i(igaVar.d(TeXSymbolParser.TYPE_ATTR), ((v01) w01Var).n());
                int d = igaVar.d("resolution");
                jqa jqaVar = this.g;
                GLES20.glUniform2f(d, jqaVar.a, jqaVar.b);
                GLES20.glUniform2f(igaVar.d("center"), mgaVar.b, mgaVar.c);
                GLES20.glUniform2f(igaVar.d("radius"), mgaVar.d, mgaVar.e);
                GLES20.glUniform1f(igaVar.d("thickness"), mgaVar.f);
                GLES20.glUniform1f(igaVar.d("rounding"), mgaVar.g);
                GLES20.glUniform2f(igaVar.d("middle"), mgaVar.i, mgaVar.j);
                GLES20.glUniform1f(igaVar.d("rotation"), mgaVar.h);
                GLES20.glUniform1i(igaVar.d("fill"), mgaVar.l ? 1 : 0);
                GLES20.glUniform1f(igaVar.d("arrowTriangleLength"), mgaVar.k);
                GLES20.glUniform1i(igaVar.d("composite"), 0);
                GLES20.glUniform1i(igaVar.d("clear"), mgaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            c7f.a();
        }
    }

    public final void p(qx qxVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        es8 es8Var;
        wqb wqbVar;
        if (qxVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) qxVar.d);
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
                ed4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (qxVar.b && (wqbVar = this.D) != null) {
                j = wqbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) qxVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) qxVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (es8Var = this.a) != null) {
                es8Var.a0();
            }
            if (!z || (file = (File) qxVar.d) == null) {
                return;
            }
            file.delete();
            qxVar.d = null;
        }
    }

    public final void q(w01 w01Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = w01Var;
        if ((w01Var instanceof q01) && (bitmap = this.A) != null && this.F == null) {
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
            ee9 ee9Var = this.f;
            if (ee9Var != null && (c = ee9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            wqb wqbVar = this.z;
            if (wqbVar != null) {
                wqbVar.a(false);
            }
            this.z = new wqb(this.C);
        }
    }
}
