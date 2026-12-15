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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b68 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public cxb D;
    public boolean E;
    public final cn0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public iv8 a;
    public z98 b;
    public bma c;
    public bma d;
    public oj9 f;
    public final hwa g;
    public RectF h;
    public e21 i;
    public cxb k;
    public cxb l;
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
    public cxb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final gj9 e = new gj9();

    public b68(hwa hwaVar, Bitmap bitmap, int i, cn0 cn0Var) {
        this.F = cn0Var;
        this.g = hwaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) hwaVar.a) * ((int) hwaVar.b)) << 2);
        this.x = qye.b(hwaVar.a, hwaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(hwaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(hwaVar.b);
        this.m.putFloat(hwaVar.a);
        this.m.putFloat(hwaVar.b);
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
        cxb cxbVar = this.k;
        if (cxbVar != null) {
            cxbVar.a(z);
        }
        cxb cxbVar2 = this.D;
        if (cxbVar2 != null) {
            cxbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (cxb cxbVar3 : hashMap.values()) {
            if (cxbVar3 != null) {
                cxbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        cxb cxbVar4 = this.z;
        if (cxbVar4 != null) {
            cxbVar4.a(true);
        }
        cxb cxbVar5 = this.l;
        if (cxbVar5 != null) {
            cxbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (wla wlaVar : map.values()) {
                if (wlaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    wlaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        udf.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            hwa hwaVar = this.g;
            GLES20.glViewport(0, 0, (int) hwaVar.a, (int) hwaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        iv8 iv8Var = this.a;
        if (iv8Var != null) {
            iv8Var.o2();
        }
        gj9 gj9Var = this.e;
        gj9Var.h = 0;
        gj9Var.g = 0.0d;
        ByteBuffer byteBuffer = gj9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(z98 z98Var, int i, boolean z, hw5 hw5Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new zm3(this, z98Var, i, z, hw5Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oy d(z98 z98Var, int i, RectF rectF) {
        oy m;
        iv8 iv8Var;
        Object obj;
        boolean z;
        e21 e21Var = this.i;
        if (z98Var != null) {
            e21Var = z98Var.e;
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
                ((oj9) this.a.b).b.b(UUID.randomUUID(), new ni7((Object) this, (Object) oyVar, (Object) new oy(byteBuffer2, 1, rectF), z2, (byte) 6));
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
                cxb cxbVar = this.D;
                j = cxbVar != null ? cxbVar.c() : 0;
            }
            if (i3 == 1 && (e21Var2 instanceof y11)) {
                e21Var2 = new a21();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            hwa hwaVar = this.g;
            GLES20.glViewport(0, 0, (int) hwaVar.a, (int) hwaVar.b);
            wla wlaVar = (wla) this.r.get(e21Var2.h(1));
            if (wlaVar == null) {
                return null;
            }
            GLES20.glUseProgram(wlaVar.a);
            GLES20.glUniformMatrix4fv(wlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(wlaVar.d("texture"), 0);
            GLES20.glUniform1i(wlaVar.d("mask"), 1);
            wla.a(wlaVar.d("color"), hp2.o(i, (int) (e21Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (e21Var2 instanceof y11) {
                GLES20.glUniform1i(wlaVar.d("blured"), 2);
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
        if (this.s <= 0 && (iv8Var = this.a) != null) {
            iv8Var.o2();
        }
        this.s--;
        gj9 gj9Var = this.e;
        gj9Var.h = 0;
        gj9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = gj9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final oy e(bma bmaVar, int i, RectF rectF) {
        e21 e21Var = bmaVar.a;
        if (e21Var == null) {
            e21Var = this.i;
        }
        oy m = m(rectF, this.F != null && (e21Var instanceof y11));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        hwa hwaVar = this.g;
        GLES20.glViewport(0, 0, (int) hwaVar.a, (int) hwaVar.b);
        wla wlaVar = (wla) this.r.get(e21Var.h(1));
        if (wlaVar == null) {
            return null;
        }
        GLES20.glUseProgram(wlaVar.a);
        GLES20.glUniformMatrix4fv(wlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(wlaVar.d("texture"), 0);
        GLES20.glUniform1i(wlaVar.d("mask"), 1);
        wla.a(wlaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((e21Var instanceof y11) && this.z != null) {
            GLES20.glUniform1i(wlaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (e21Var instanceof d21) {
            GLES20.glUniform1i(wlaVar.d(TeXSymbolParser.TYPE_ATTR), bmaVar.a.n());
            GLES20.glUniform2f(wlaVar.d("resolution"), hwaVar.a, hwaVar.b);
            GLES20.glUniform2f(wlaVar.d("center"), bmaVar.b, bmaVar.c);
            GLES20.glUniform2f(wlaVar.d("radius"), bmaVar.d, bmaVar.e);
            GLES20.glUniform1f(wlaVar.d("thickness"), bmaVar.f);
            GLES20.glUniform1f(wlaVar.d("rounding"), bmaVar.g);
            GLES20.glUniform2f(wlaVar.d("middle"), bmaVar.i, bmaVar.j);
            GLES20.glUniform1f(wlaVar.d("rotation"), bmaVar.h);
            GLES20.glUniform1i(wlaVar.d("fill"), bmaVar.l ? 1 : 0);
            GLES20.glUniform1f(wlaVar.d("arrowTriangleLength"), bmaVar.k);
            GLES20.glUniform1i(wlaVar.d("composite"), 1);
            GLES20.glUniform1i(wlaVar.d("clear"), 0);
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
        iv8 iv8Var = this.a;
        if (iv8Var != null && this.s <= 0) {
            iv8Var.o2();
        }
        this.s--;
        gj9 gj9Var = this.e;
        gj9Var.h = 0;
        gj9Var.g = 0.0d;
        ByteBuffer byteBuffer = gj9Var.j;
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
        hwa hwaVar = this.g;
        return new RectF(0.0f, 0.0f, hwaVar.a, hwaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = cxb.b(this.g);
        this.p = b;
        return b;
    }

    public final qq4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        cxb cxbVar;
        qq4 qq4Var;
        wla wlaVar;
        cxb cxbVar2;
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
        hwa hwaVar = this.g;
        GLES20.glViewport(0, 0, (int) hwaVar.a, (int) hwaVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            wla wlaVar2 = (wla) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (wlaVar2 != null) {
                GLES20.glUseProgram(wlaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = qye.c(this.x, qye.a(matrix));
                GLES20.glUniformMatrix4fv(wlaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(wlaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (cxbVar = this.D) == null) ? j() : cxbVar.c());
                } else {
                    GLES20.glUniform1i(wlaVar2.d("texture"), 1);
                    GLES20.glUniform1i(wlaVar2.d("mask"), 0);
                    GLES20.glUniform1f(wlaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (cxbVar2 = this.D) == null) ? j() : cxbVar2.c());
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
                if (z3 && !z2 && (wlaVar = (wla) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(wlaVar.a);
                    GLES20.glUniformMatrix4fv(wlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(wlaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(wlaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(wlaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    hn0 hn0Var = this.F.m;
                    GLES20.glBindTexture(3553, hn0Var != null ? hn0Var.s[2] : -1);
                    GLES20.glUniform1f(wlaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(wlaVar.d("mask"), 2);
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
                    qq4Var = new qq4(obj, this.u, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    qq4Var = new qq4(createBitmap, obj, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return qq4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            udf.a();
        }
        return this.o;
    }

    public final int j() {
        cxb cxbVar = this.k;
        if (cxbVar != null) {
            return cxbVar.c();
        }
        return 0;
    }

    public final void k(bma bmaVar) {
        if (bmaVar == null) {
            return;
        }
        this.f.f(new x58(this, bmaVar, (byte) 0));
    }

    public final void l(z98 z98Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        pp8[] pp8VarArr;
        double d2;
        double d3;
        float atan2;
        pp8 pp8Var;
        float f;
        double d4;
        boolean z3;
        pp8 pp8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = z98Var;
        if (z98Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            udf.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                hwa hwaVar = this.g;
                GLES20.glViewport(0, 0, (int) hwaVar.a, (int) hwaVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                e21 e21Var = z98Var.e;
                int i3 = 2;
                wla wlaVar = (wla) map.get(e21Var.h(2));
                if (wlaVar == null) {
                    return;
                }
                GLES20.glUseProgram(wlaVar.a);
                cxb cxbVar = (cxb) this.j.get(Integer.valueOf(e21Var.k()));
                if (cxbVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    cxbVar = new cxb(BitmapFactory.decodeResource(a.b.getResources(), e21Var.k(), options));
                    this.j.put(Integer.valueOf(e21Var.k()), cxbVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, cxbVar.c());
                GLES20.glUniformMatrix4fv(wlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(wlaVar.d("texture"), 0);
                gj9 gj9Var = this.e;
                if (z2) {
                    gj9Var.f = 1.0f;
                } else {
                    gj9Var.f = this.f.getScaleX();
                }
                gj9 gj9Var2 = this.e;
                gj9Var2.a = z98Var.d;
                gj9Var2.b = z98Var.e.j();
                gj9Var2.c = z2 ? 1.0f : z98Var.e.a();
                z98Var.e.getClass();
                gj9Var2.d = 0.0f;
                gj9Var2.e = z98Var.e.g();
                Vector vector = z98Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = z98Var.b;
                    if (size == 1) {
                        pp8[] pp8VarArr2 = new pp8[vector2.size()];
                        vector2.toArray(pp8VarArr2);
                        pp8 pp8Var3 = pp8VarArr2[0];
                        float f6 = ((gj9Var2.a * gj9Var2.e) * 1.0f) / gj9Var2.f;
                        pp8Var3.getClass();
                        PointF pointF = new PointF((float) pp8Var3.a, (float) pp8Var3.b);
                        float f7 = Math.abs(gj9Var2.d) > 0.0f ? gj9Var2.d : 0.0f;
                        float f8 = gj9Var2.c;
                        gj9Var2.c();
                        gj9Var2.b(1);
                        gj9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        pp8[] pp8VarArr3 = new pp8[size2];
                        vector2.toArray(pp8VarArr3);
                        gj9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            pp8 pp8Var4 = pp8VarArr3[i4];
                            int i5 = i4 + 1;
                            pp8 pp8Var5 = pp8VarArr3[i5];
                            double a = pp8Var4.a(pp8Var5);
                            int i6 = size2;
                            double d6 = pp8Var5.a - pp8Var4.a;
                            int i7 = i3;
                            double d7 = pp8Var5.b - pp8Var4.b;
                            double d8 = pp8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - pp8Var4.c;
                            pp8 pp8Var6 = new pp8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(gj9Var2.d) > f9) {
                                pp8[] pp8VarArr4 = pp8VarArr3;
                                atan2 = gj9Var2.d;
                                pp8VarArr = pp8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                pp8VarArr = pp8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((gj9Var2.a * d3) * gj9Var2.e) * 1.0d) / gj9Var2.f);
                            double max = Math.max(1.0f, gj9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                pp8Var = new pp8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                pp8Var = pp8Var6;
                            }
                            float min = Math.min(1.0f, gj9Var2.c * 1.15f);
                            boolean z4 = pp8Var4.d;
                            boolean z5 = pp8Var5.d;
                            pp8[] pp8VarArr5 = pp8VarArr;
                            int ceil = (int) Math.ceil((a - gj9Var2.g) / max);
                            int i8 = gj9Var2.h;
                            gj9Var2.b(ceil);
                            ByteBuffer byteBuffer = gj9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < gj9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = gj9Var2.g;
                            pp8 pp8Var7 = new pp8(pp8Var4.a + (pp8Var.a * d12), pp8Var4.b + (pp8Var.b * d12), pp8Var4.c + (pp8Var.c * d12));
                            double d13 = d12;
                            pp8 pp8Var8 = pp8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    pp8Var2 = pp8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                pp8Var2 = pp8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                pp8 pp8Var9 = pp8Var8;
                                boolean a2 = gj9Var2.a(new PointF((float) pp8Var8.a, (float) pp8Var8.b), f2, f3, z4 ? min : gj9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                pp8 pp8Var10 = new pp8(pp8Var9.a + (pp8Var.a * max), pp8Var9.b + (pp8Var.b * max), pp8Var9.c + (pp8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                pp8Var8 = pp8Var10;
                                pp8Var5 = pp8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                gj9Var2.b(1);
                                gj9Var2.a(new PointF((float) pp8Var2.a, (float) pp8Var2.b), f2, f3, min, -1);
                            }
                            gj9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            pp8VarArr3 = pp8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    z98Var.a = gj9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = gj9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = gj9Var2.j;
                        if (byteBuffer2 != null && gj9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = gj9Var2.j.getFloat();
                            float f13 = gj9Var2.j.getFloat();
                            float f14 = gj9Var2.j.getFloat();
                            float f15 = gj9Var2.j.getFloat();
                            float f16 = gj9Var2.j.getFloat();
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
            iv8 iv8Var = this.a;
            if (iv8Var != null) {
                iv8Var.o2();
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
        ((oj9) this.a.b).b.b(UUID.randomUUID(), new z58(this, oyVar, (byte) 1));
        return oyVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, z98 z98Var, float f) {
        Object obj;
        if (z98Var != null) {
            e21 e21Var = z98Var.e;
            if (e21Var == null) {
                e21Var = this.i;
            }
            boolean z = this.G && ((e21Var instanceof c21) || (e21Var instanceof a21));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(e21Var.h(0));
            sb.append(z ? "_masking" : "");
            wla wlaVar = (wla) map.get(sb.toString());
            if (wlaVar == null) {
                return;
            }
            GLES20.glUseProgram(wlaVar.a);
            GLES20.glUniformMatrix4fv(wlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(wlaVar.d("texture"), 0);
            GLES20.glUniform1i(wlaVar.d("mask"), 1);
            wla.a(wlaVar.d("color"), hp2.o(z98Var.c, (int) (e21Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(wlaVar.d("otexture"), 2);
                GLES20.glUniform1f(wlaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (e21Var instanceof y11) {
                GLES20.glUniform1i(wlaVar.d("blured"), 2);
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
                    udf.a();
                }
                cxb cxbVar = this.z;
                if (cxbVar != null) {
                    GLES20.glBindTexture(3553, cxbVar.c());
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
            udf.a();
        }
    }

    public final void o(int i, int i2, bma bmaVar, float f) {
        wla wlaVar;
        if (bmaVar != null) {
            e21 e21Var = this.i;
            d21 d21Var = bmaVar.a;
            if (d21Var != null && i == this.q) {
                e21Var = d21Var;
            }
            if (e21Var == null || this.f == null || (wlaVar = (wla) this.r.get(e21Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(wlaVar.a);
            GLES20.glUniformMatrix4fv(wlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(wlaVar.d("texture"), 0);
            GLES20.glUniform1i(wlaVar.d("mask"), 1);
            wla.a(wlaVar.d("color"), hp2.o(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (e21Var instanceof d21) {
                GLES20.glUniform1i(wlaVar.d(TeXSymbolParser.TYPE_ATTR), ((d21) e21Var).n());
                int d = wlaVar.d("resolution");
                hwa hwaVar = this.g;
                GLES20.glUniform2f(d, hwaVar.a, hwaVar.b);
                GLES20.glUniform2f(wlaVar.d("center"), bmaVar.b, bmaVar.c);
                GLES20.glUniform2f(wlaVar.d("radius"), bmaVar.d, bmaVar.e);
                GLES20.glUniform1f(wlaVar.d("thickness"), bmaVar.f);
                GLES20.glUniform1f(wlaVar.d("rounding"), bmaVar.g);
                GLES20.glUniform2f(wlaVar.d("middle"), bmaVar.i, bmaVar.j);
                GLES20.glUniform1f(wlaVar.d("rotation"), bmaVar.h);
                GLES20.glUniform1i(wlaVar.d("fill"), bmaVar.l ? 1 : 0);
                GLES20.glUniform1f(wlaVar.d("arrowTriangleLength"), bmaVar.k);
                GLES20.glUniform1i(wlaVar.d("composite"), 0);
                GLES20.glUniform1i(wlaVar.d("clear"), bmaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            udf.a();
        }
    }

    public final void p(oy oyVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        iv8 iv8Var;
        cxb cxbVar;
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
                bg4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (oyVar.b && (cxbVar = this.D) != null) {
                j = cxbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) oyVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) oyVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (iv8Var = this.a) != null) {
                iv8Var.o2();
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
            oj9 oj9Var = this.f;
            if (oj9Var != null && (c = oj9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            cxb cxbVar = this.z;
            if (cxbVar != null) {
                cxbVar.a(false);
            }
            this.z = new cxb(this.C);
        }
    }
}
