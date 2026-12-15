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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c68 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public exb D;
    public boolean E;
    public final cn0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public jv8 a;
    public aa8 b;
    public cma c;
    public cma d;
    public pj9 f;
    public final iwa g;
    public RectF h;
    public e21 i;
    public exb k;
    public exb l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public oy w;
    public final float[] x;
    public float[] y;
    public exb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final hj9 e = new hj9();

    public c68(iwa iwaVar, Bitmap bitmap, int i, cn0 cn0Var) {
        this.F = cn0Var;
        this.g = iwaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) iwaVar.a) * ((int) iwaVar.b)) << 2);
        this.x = sye.b(iwaVar.a, iwaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(iwaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(iwaVar.b);
        this.m.putFloat(iwaVar.a);
        this.m.putFloat(iwaVar.b);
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
        exb exbVar = this.k;
        if (exbVar != null) {
            exbVar.a(z);
        }
        exb exbVar2 = this.D;
        if (exbVar2 != null) {
            exbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (exb exbVar3 : hashMap.values()) {
            if (exbVar3 != null) {
                exbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        exb exbVar4 = this.z;
        if (exbVar4 != null) {
            exbVar4.a(true);
        }
        exb exbVar5 = this.l;
        if (exbVar5 != null) {
            exbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (xla xlaVar : map.values()) {
                if (xlaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    xlaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        wdf.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            iwa iwaVar = this.g;
            GLES20.glViewport(0, 0, (int) iwaVar.a, (int) iwaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        jv8 jv8Var = this.a;
        if (jv8Var != null) {
            jv8Var.o2();
        }
        hj9 hj9Var = this.e;
        hj9Var.h = 0;
        hj9Var.g = 0.0d;
        ByteBuffer byteBuffer = hj9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(aa8 aa8Var, int i, boolean z, iw5 iw5Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new zm3(this, aa8Var, i, z, iw5Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oy d(aa8 aa8Var, int i, RectF rectF) {
        oy m;
        jv8 jv8Var;
        Object obj;
        boolean z;
        e21 e21Var = this.i;
        if (aa8Var != null) {
            e21Var = aa8Var.e;
        }
        e21 e21Var2 = e21Var;
        if (this.F == null || !(((z = e21Var2 instanceof y11)) || (e21Var2 instanceof a21))) {
            m = m(rectF, false);
        } else {
            boolean z2 = this.E;
            if (rectF == null || !rectF.setIntersect(rectF, f())) {
                m = null;
            } else {
                ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, false, false).c;
                Object obj2 = this.a.b;
                oy oyVar = new oy(byteBuffer, 0, rectF);
                ByteBuffer byteBuffer2 = (ByteBuffer) h(rectF, true, true, false).c;
                Object obj3 = this.a.b;
                ((pj9) this.a.b).b.b(UUID.randomUUID(), new oi7((Object) this, (Object) oyVar, (Object) new oy(byteBuffer2, 1, rectF), z2, (byte) 6));
                m = oyVar;
            }
            this.E = z;
        }
        this.s++;
        int i2 = (this.F == null || !((e21Var2 instanceof y11) || (e21Var2 instanceof a21))) ? 1 : 2;
        for (int i3 = 0; i3 < i2; i3++) {
            GLES20.glBindFramebuffer(36160, i());
            int j = j();
            if (this.F != null && (((e21Var2 instanceof y11) && i3 == 0) || ((e21Var2 instanceof a21) && i3 == 1))) {
                exb exbVar = this.D;
                j = exbVar != null ? exbVar.c() : 0;
            }
            if (i3 == 1 && (e21Var2 instanceof y11)) {
                e21Var2 = new a21();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            iwa iwaVar = this.g;
            GLES20.glViewport(0, 0, (int) iwaVar.a, (int) iwaVar.b);
            xla xlaVar = (xla) this.r.get(e21Var2.h(1));
            if (xlaVar == null) {
                return null;
            }
            GLES20.glUseProgram(xlaVar.a);
            GLES20.glUniformMatrix4fv(xlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(xlaVar.d("texture"), 0);
            GLES20.glUniform1i(xlaVar.d("mask"), 1);
            xla.a(xlaVar.d("color"), hp2.o(i, (int) (e21Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (e21Var2 instanceof y11) {
                GLES20.glUniform1i(xlaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                cn0 cn0Var = this.F;
                if (cn0Var != null) {
                    obj = cn0Var.h;
                    hn0 hn0Var = cn0Var.m;
                    GLES20.glBindTexture(3553, hn0Var != null ? hn0Var.s[2] : -1);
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
        if (this.s <= 0 && (jv8Var = this.a) != null) {
            jv8Var.o2();
        }
        this.s--;
        hj9 hj9Var = this.e;
        hj9Var.h = 0;
        hj9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = hj9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final oy e(cma cmaVar, int i, RectF rectF) {
        e21 e21Var = cmaVar.a;
        if (e21Var == null) {
            e21Var = this.i;
        }
        oy m = m(rectF, this.F != null && (e21Var instanceof y11));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        iwa iwaVar = this.g;
        GLES20.glViewport(0, 0, (int) iwaVar.a, (int) iwaVar.b);
        xla xlaVar = (xla) this.r.get(e21Var.h(1));
        if (xlaVar == null) {
            return null;
        }
        GLES20.glUseProgram(xlaVar.a);
        GLES20.glUniformMatrix4fv(xlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(xlaVar.d("texture"), 0);
        GLES20.glUniform1i(xlaVar.d("mask"), 1);
        xla.a(xlaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((e21Var instanceof y11) && this.z != null) {
            GLES20.glUniform1i(xlaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (e21Var instanceof d21) {
            GLES20.glUniform1i(xlaVar.d(TeXSymbolParser.TYPE_ATTR), cmaVar.a.n());
            GLES20.glUniform2f(xlaVar.d("resolution"), iwaVar.a, iwaVar.b);
            GLES20.glUniform2f(xlaVar.d("center"), cmaVar.b, cmaVar.c);
            GLES20.glUniform2f(xlaVar.d("radius"), cmaVar.d, cmaVar.e);
            GLES20.glUniform1f(xlaVar.d("thickness"), cmaVar.f);
            GLES20.glUniform1f(xlaVar.d("rounding"), cmaVar.g);
            GLES20.glUniform2f(xlaVar.d("middle"), cmaVar.i, cmaVar.j);
            GLES20.glUniform1f(xlaVar.d("rotation"), cmaVar.h);
            GLES20.glUniform1i(xlaVar.d("fill"), cmaVar.l ? 1 : 0);
            GLES20.glUniform1f(xlaVar.d("arrowTriangleLength"), cmaVar.k);
            GLES20.glUniform1i(xlaVar.d("composite"), 1);
            GLES20.glUniform1i(xlaVar.d("clear"), 0);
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
        jv8 jv8Var = this.a;
        if (jv8Var != null && this.s <= 0) {
            jv8Var.o2();
        }
        this.s--;
        hj9 hj9Var = this.e;
        hj9Var.h = 0;
        hj9Var.g = 0.0d;
        ByteBuffer byteBuffer = hj9Var.j;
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
        iwa iwaVar = this.g;
        return new RectF(0.0f, 0.0f, iwaVar.a, iwaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = exb.b(this.g);
        this.p = b;
        return b;
    }

    public final rq4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        exb exbVar;
        rq4 rq4Var;
        xla xlaVar;
        exb exbVar2;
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
        iwa iwaVar = this.g;
        GLES20.glViewport(0, 0, (int) iwaVar.a, (int) iwaVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            xla xlaVar2 = (xla) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (xlaVar2 != null) {
                GLES20.glUseProgram(xlaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = sye.c(this.x, sye.a(matrix));
                GLES20.glUniformMatrix4fv(xlaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(xlaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (exbVar = this.D) == null) ? j() : exbVar.c());
                } else {
                    GLES20.glUniform1i(xlaVar2.d("texture"), 1);
                    GLES20.glUniform1i(xlaVar2.d("mask"), 0);
                    GLES20.glUniform1f(xlaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (exbVar2 = this.D) == null) ? j() : exbVar2.c());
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
                if (z3 && !z2 && (xlaVar = (xla) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(xlaVar.a);
                    GLES20.glUniformMatrix4fv(xlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(xlaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(xlaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(xlaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    hn0 hn0Var = this.F.m;
                    GLES20.glBindTexture(3553, hn0Var != null ? hn0Var.s[2] : -1);
                    GLES20.glUniform1f(xlaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(xlaVar.d("mask"), 2);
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
                byte b = 13;
                if (z) {
                    rq4Var = new rq4(obj, this.u, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    rq4Var = new rq4(createBitmap, obj, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return rq4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            wdf.a();
        }
        return this.o;
    }

    public final int j() {
        exb exbVar = this.k;
        if (exbVar != null) {
            return exbVar.c();
        }
        return 0;
    }

    public final void k(cma cmaVar) {
        if (cmaVar == null) {
            return;
        }
        this.f.f(new y58(this, cmaVar, (byte) 0));
    }

    public final void l(aa8 aa8Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        qp8[] qp8VarArr;
        double d2;
        double d3;
        float atan2;
        qp8 qp8Var;
        float f;
        double d4;
        boolean z3;
        qp8 qp8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = aa8Var;
        if (aa8Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            wdf.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                iwa iwaVar = this.g;
                GLES20.glViewport(0, 0, (int) iwaVar.a, (int) iwaVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                e21 e21Var = aa8Var.e;
                int i3 = 2;
                xla xlaVar = (xla) map.get(e21Var.h(2));
                if (xlaVar == null) {
                    return;
                }
                GLES20.glUseProgram(xlaVar.a);
                exb exbVar = (exb) this.j.get(Integer.valueOf(e21Var.k()));
                if (exbVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    exbVar = new exb(BitmapFactory.decodeResource(a.b.getResources(), e21Var.k(), options));
                    this.j.put(Integer.valueOf(e21Var.k()), exbVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, exbVar.c());
                GLES20.glUniformMatrix4fv(xlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(xlaVar.d("texture"), 0);
                hj9 hj9Var = this.e;
                if (z2) {
                    hj9Var.f = 1.0f;
                } else {
                    hj9Var.f = this.f.getScaleX();
                }
                hj9 hj9Var2 = this.e;
                hj9Var2.a = aa8Var.d;
                hj9Var2.b = aa8Var.e.j();
                hj9Var2.c = z2 ? 1.0f : aa8Var.e.a();
                aa8Var.e.getClass();
                hj9Var2.d = 0.0f;
                hj9Var2.e = aa8Var.e.g();
                Vector vector = aa8Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = aa8Var.b;
                    if (size == 1) {
                        qp8[] qp8VarArr2 = new qp8[vector2.size()];
                        vector2.toArray(qp8VarArr2);
                        qp8 qp8Var3 = qp8VarArr2[0];
                        float f6 = ((hj9Var2.a * hj9Var2.e) * 1.0f) / hj9Var2.f;
                        qp8Var3.getClass();
                        PointF pointF = new PointF((float) qp8Var3.a, (float) qp8Var3.b);
                        float f7 = Math.abs(hj9Var2.d) > 0.0f ? hj9Var2.d : 0.0f;
                        float f8 = hj9Var2.c;
                        hj9Var2.c();
                        hj9Var2.b(1);
                        hj9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        qp8[] qp8VarArr3 = new qp8[size2];
                        vector2.toArray(qp8VarArr3);
                        hj9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            qp8 qp8Var4 = qp8VarArr3[i4];
                            int i5 = i4 + 1;
                            qp8 qp8Var5 = qp8VarArr3[i5];
                            double a = qp8Var4.a(qp8Var5);
                            int i6 = size2;
                            double d6 = qp8Var5.a - qp8Var4.a;
                            int i7 = i3;
                            double d7 = qp8Var5.b - qp8Var4.b;
                            double d8 = qp8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - qp8Var4.c;
                            qp8 qp8Var6 = new qp8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(hj9Var2.d) > f9) {
                                qp8[] qp8VarArr4 = qp8VarArr3;
                                atan2 = hj9Var2.d;
                                qp8VarArr = qp8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                qp8VarArr = qp8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((hj9Var2.a * d3) * hj9Var2.e) * 1.0d) / hj9Var2.f);
                            double max = Math.max(1.0f, hj9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                qp8Var = new qp8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                qp8Var = qp8Var6;
                            }
                            float min = Math.min(1.0f, hj9Var2.c * 1.15f);
                            boolean z4 = qp8Var4.d;
                            boolean z5 = qp8Var5.d;
                            qp8[] qp8VarArr5 = qp8VarArr;
                            int ceil = (int) Math.ceil((a - hj9Var2.g) / max);
                            int i8 = hj9Var2.h;
                            hj9Var2.b(ceil);
                            ByteBuffer byteBuffer = hj9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < hj9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = hj9Var2.g;
                            qp8 qp8Var7 = new qp8(qp8Var4.a + (qp8Var.a * d12), qp8Var4.b + (qp8Var.b * d12), qp8Var4.c + (qp8Var.c * d12));
                            double d13 = d12;
                            qp8 qp8Var8 = qp8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    qp8Var2 = qp8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                qp8Var2 = qp8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                qp8 qp8Var9 = qp8Var8;
                                boolean a2 = hj9Var2.a(new PointF((float) qp8Var8.a, (float) qp8Var8.b), f2, f3, z4 ? min : hj9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                qp8 qp8Var10 = new qp8(qp8Var9.a + (qp8Var.a * max), qp8Var9.b + (qp8Var.b * max), qp8Var9.c + (qp8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                qp8Var8 = qp8Var10;
                                qp8Var5 = qp8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                hj9Var2.b(1);
                                hj9Var2.a(new PointF((float) qp8Var2.a, (float) qp8Var2.b), f2, f3, min, -1);
                            }
                            hj9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            qp8VarArr3 = qp8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    aa8Var.a = hj9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = hj9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = hj9Var2.j;
                        if (byteBuffer2 != null && hj9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = hj9Var2.j.getFloat();
                            float f13 = hj9Var2.j.getFloat();
                            float f14 = hj9Var2.j.getFloat();
                            float f15 = hj9Var2.j.getFloat();
                            float f16 = hj9Var2.j.getFloat();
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
            jv8 jv8Var = this.a;
            if (jv8Var != null) {
                jv8Var.o2();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final oy m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, z, false).c;
        Object obj = this.a.b;
        oy oyVar = new oy(byteBuffer, z ? 1 : 0, rectF);
        ((pj9) this.a.b).b.b(UUID.randomUUID(), new a68(this, oyVar, (byte) 1));
        return oyVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, aa8 aa8Var, float f) {
        Object obj;
        if (aa8Var != null) {
            e21 e21Var = aa8Var.e;
            if (e21Var == null) {
                e21Var = this.i;
            }
            boolean z = this.G && ((e21Var instanceof c21) || (e21Var instanceof a21));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(e21Var.h(0));
            sb.append(z ? "_masking" : "");
            xla xlaVar = (xla) map.get(sb.toString());
            if (xlaVar == null) {
                return;
            }
            GLES20.glUseProgram(xlaVar.a);
            GLES20.glUniformMatrix4fv(xlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(xlaVar.d("texture"), 0);
            GLES20.glUniform1i(xlaVar.d("mask"), 1);
            xla.a(xlaVar.d("color"), hp2.o(aa8Var.c, (int) (e21Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(xlaVar.d("otexture"), 2);
                GLES20.glUniform1f(xlaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (e21Var instanceof y11) {
                GLES20.glUniform1i(xlaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                cn0 cn0Var = this.F;
                if (cn0Var != null) {
                    obj = cn0Var.h;
                    hn0 hn0Var = cn0Var.m;
                    GLES20.glBindTexture(3553, hn0Var != null ? hn0Var.s[2] : -1);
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
                    wdf.a();
                }
                exb exbVar = this.z;
                if (exbVar != null) {
                    GLES20.glBindTexture(3553, exbVar.c());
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
            wdf.a();
        }
    }

    public final void o(int i, int i2, cma cmaVar, float f) {
        xla xlaVar;
        if (cmaVar != null) {
            e21 e21Var = this.i;
            d21 d21Var = cmaVar.a;
            if (d21Var != null && i == this.q) {
                e21Var = d21Var;
            }
            if (e21Var == null || this.f == null || (xlaVar = (xla) this.r.get(e21Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(xlaVar.a);
            GLES20.glUniformMatrix4fv(xlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(xlaVar.d("texture"), 0);
            GLES20.glUniform1i(xlaVar.d("mask"), 1);
            xla.a(xlaVar.d("color"), hp2.o(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (e21Var instanceof d21) {
                GLES20.glUniform1i(xlaVar.d(TeXSymbolParser.TYPE_ATTR), ((d21) e21Var).n());
                int d = xlaVar.d("resolution");
                iwa iwaVar = this.g;
                GLES20.glUniform2f(d, iwaVar.a, iwaVar.b);
                GLES20.glUniform2f(xlaVar.d("center"), cmaVar.b, cmaVar.c);
                GLES20.glUniform2f(xlaVar.d("radius"), cmaVar.d, cmaVar.e);
                GLES20.glUniform1f(xlaVar.d("thickness"), cmaVar.f);
                GLES20.glUniform1f(xlaVar.d("rounding"), cmaVar.g);
                GLES20.glUniform2f(xlaVar.d("middle"), cmaVar.i, cmaVar.j);
                GLES20.glUniform1f(xlaVar.d("rotation"), cmaVar.h);
                GLES20.glUniform1i(xlaVar.d("fill"), cmaVar.l ? 1 : 0);
                GLES20.glUniform1f(xlaVar.d("arrowTriangleLength"), cmaVar.k);
                GLES20.glUniform1i(xlaVar.d("composite"), 0);
                GLES20.glUniform1i(xlaVar.d("clear"), cmaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            wdf.a();
        }
    }

    public final void p(oy oyVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        jv8 jv8Var;
        exb exbVar;
        if (oyVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) oyVar.d);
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
                cg4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (oyVar.b && (exbVar = this.D) != null) {
                j = exbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) oyVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) oyVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (jv8Var = this.a) != null) {
                jv8Var.o2();
            }
            if (!z || (file = (File) oyVar.d) == null) {
                return;
            }
            file.delete();
            oyVar.d = null;
        }
    }

    public final void q(e21 e21Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = e21Var;
        if ((e21Var instanceof y11) && (bitmap = this.A) != null && this.F == null) {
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
            pj9 pj9Var = this.f;
            if (pj9Var != null && (c = pj9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            exb exbVar = this.z;
            if (exbVar != null) {
                exbVar.a(false);
            }
            this.z = new exb(this.C);
        }
    }
}
