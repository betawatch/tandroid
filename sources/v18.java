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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v18 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public bsb D;
    public boolean E;
    public final em0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public ic9 a;
    public r58 b;
    public qha c;
    public qha d;
    public if9 f;
    public final pra g;
    public RectF h;
    public h11 i;
    public bsb k;
    public bsb l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public px w;
    public final float[] x;
    public float[] y;
    public bsb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final af9 e = new af9();

    public v18(pra praVar, Bitmap bitmap, int i, em0 em0Var) {
        this.F = em0Var;
        this.g = praVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) praVar.a) * ((int) praVar.b)) << 2);
        this.x = fte.b(praVar.a, praVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(praVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(praVar.b);
        this.m.putFloat(praVar.a);
        this.m.putFloat(praVar.b);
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
        bsb bsbVar = this.k;
        if (bsbVar != null) {
            bsbVar.a(z);
        }
        bsb bsbVar2 = this.D;
        if (bsbVar2 != null) {
            bsbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (bsb bsbVar3 : hashMap.values()) {
            if (bsbVar3 != null) {
                bsbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        bsb bsbVar4 = this.z;
        if (bsbVar4 != null) {
            bsbVar4.a(true);
        }
        bsb bsbVar5 = this.l;
        if (bsbVar5 != null) {
            bsbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (mha mhaVar : map.values()) {
                if (mhaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    mhaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        f8f.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            pra praVar = this.g;
            GLES20.glViewport(0, 0, (int) praVar.a, (int) praVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        ic9 ic9Var = this.a;
        if (ic9Var != null) {
            ic9Var.f0();
        }
        af9 af9Var = this.e;
        af9Var.h = 0;
        af9Var.g = 0.0d;
        ByteBuffer byteBuffer = af9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(r58 r58Var, int i, boolean z, ys5 ys5Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new kl3(this, r58Var, i, z, ys5Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final px d(r58 r58Var, int i, RectF rectF) {
        px m;
        ic9 ic9Var;
        Object obj;
        boolean z;
        h11 h11Var = this.i;
        if (r58Var != null) {
            h11Var = r58Var.e;
        }
        h11 h11Var2 = h11Var;
        if (this.F == null || !(((z = h11Var2 instanceof b11)) || (h11Var2 instanceof d11))) {
            m = m(rectF, false);
        } else {
            boolean z2 = this.E;
            if (rectF == null || !rectF.setIntersect(rectF, f())) {
                m = null;
            } else {
                ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, false, false).c;
                Object obj2 = this.a.b;
                px pxVar = new px(byteBuffer, 0, rectF);
                ByteBuffer byteBuffer2 = (ByteBuffer) h(rectF, true, true, false).c;
                Object obj3 = this.a.b;
                ((if9) this.a.b).b.b(UUID.randomUUID(), new we7((Object) this, (Object) pxVar, (Object) new px(byteBuffer2, 1, rectF), z2, (byte) 5));
                m = pxVar;
            }
            this.E = z;
        }
        this.s++;
        int i2 = (this.F == null || !((h11Var2 instanceof b11) || (h11Var2 instanceof d11))) ? 1 : 2;
        for (int i3 = 0; i3 < i2; i3++) {
            GLES20.glBindFramebuffer(36160, i());
            int j = j();
            if (this.F != null && (((h11Var2 instanceof b11) && i3 == 0) || ((h11Var2 instanceof d11) && i3 == 1))) {
                bsb bsbVar = this.D;
                j = bsbVar != null ? bsbVar.c() : 0;
            }
            if (i3 == 1 && (h11Var2 instanceof b11)) {
                h11Var2 = new d11();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            pra praVar = this.g;
            GLES20.glViewport(0, 0, (int) praVar.a, (int) praVar.b);
            mha mhaVar = (mha) this.r.get(h11Var2.h(1));
            if (mhaVar == null) {
                return null;
            }
            GLES20.glUseProgram(mhaVar.a);
            GLES20.glUniformMatrix4fv(mhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(mhaVar.d("texture"), 0);
            GLES20.glUniform1i(mhaVar.d("mask"), 1);
            mha.a(mhaVar.d("color"), yn2.o(i, (int) (h11Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (h11Var2 instanceof b11) {
                GLES20.glUniform1i(mhaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                em0 em0Var = this.F;
                if (em0Var != null) {
                    obj = em0Var.h;
                    jm0 jm0Var = em0Var.m;
                    GLES20.glBindTexture(3553, jm0Var != null ? jm0Var.s[2] : -1);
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
        if (this.s <= 0 && (ic9Var = this.a) != null) {
            ic9Var.f0();
        }
        this.s--;
        af9 af9Var = this.e;
        af9Var.h = 0;
        af9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = af9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final px e(qha qhaVar, int i, RectF rectF) {
        h11 h11Var = qhaVar.a;
        if (h11Var == null) {
            h11Var = this.i;
        }
        px m = m(rectF, this.F != null && (h11Var instanceof b11));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        pra praVar = this.g;
        GLES20.glViewport(0, 0, (int) praVar.a, (int) praVar.b);
        mha mhaVar = (mha) this.r.get(h11Var.h(1));
        if (mhaVar == null) {
            return null;
        }
        GLES20.glUseProgram(mhaVar.a);
        GLES20.glUniformMatrix4fv(mhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(mhaVar.d("texture"), 0);
        GLES20.glUniform1i(mhaVar.d("mask"), 1);
        mha.a(mhaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((h11Var instanceof b11) && this.z != null) {
            GLES20.glUniform1i(mhaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (h11Var instanceof g11) {
            GLES20.glUniform1i(mhaVar.d(TeXSymbolParser.TYPE_ATTR), qhaVar.a.n());
            GLES20.glUniform2f(mhaVar.d("resolution"), praVar.a, praVar.b);
            GLES20.glUniform2f(mhaVar.d("center"), qhaVar.b, qhaVar.c);
            GLES20.glUniform2f(mhaVar.d("radius"), qhaVar.d, qhaVar.e);
            GLES20.glUniform1f(mhaVar.d("thickness"), qhaVar.f);
            GLES20.glUniform1f(mhaVar.d("rounding"), qhaVar.g);
            GLES20.glUniform2f(mhaVar.d("middle"), qhaVar.i, qhaVar.j);
            GLES20.glUniform1f(mhaVar.d("rotation"), qhaVar.h);
            GLES20.glUniform1i(mhaVar.d("fill"), qhaVar.l ? 1 : 0);
            GLES20.glUniform1f(mhaVar.d("arrowTriangleLength"), qhaVar.k);
            GLES20.glUniform1i(mhaVar.d("composite"), 1);
            GLES20.glUniform1i(mhaVar.d("clear"), 0);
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
        ic9 ic9Var = this.a;
        if (ic9Var != null && this.s <= 0) {
            ic9Var.f0();
        }
        this.s--;
        af9 af9Var = this.e;
        af9Var.h = 0;
        af9Var.g = 0.0d;
        ByteBuffer byteBuffer = af9Var.j;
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
        pra praVar = this.g;
        return new RectF(0.0f, 0.0f, praVar.a, praVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = bsb.b(this.g);
        this.p = b;
        return b;
    }

    public final jl4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        bsb bsbVar;
        jl4 jl4Var;
        mha mhaVar;
        bsb bsbVar2;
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
        pra praVar = this.g;
        GLES20.glViewport(0, 0, (int) praVar.a, (int) praVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            mha mhaVar2 = (mha) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (mhaVar2 != null) {
                GLES20.glUseProgram(mhaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = fte.c(this.x, fte.a(matrix));
                GLES20.glUniformMatrix4fv(mhaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(mhaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (bsbVar = this.D) == null) ? j() : bsbVar.c());
                } else {
                    GLES20.glUniform1i(mhaVar2.d("texture"), 1);
                    GLES20.glUniform1i(mhaVar2.d("mask"), 0);
                    GLES20.glUniform1f(mhaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (bsbVar2 = this.D) == null) ? j() : bsbVar2.c());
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
                if (z3 && !z2 && (mhaVar = (mha) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(mhaVar.a);
                    GLES20.glUniformMatrix4fv(mhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(mhaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(mhaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(mhaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    jm0 jm0Var = this.F.m;
                    GLES20.glBindTexture(3553, jm0Var != null ? jm0Var.s[2] : -1);
                    GLES20.glUniform1f(mhaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(mhaVar.d("mask"), 2);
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
                byte b = 14;
                if (z) {
                    jl4Var = new jl4(obj, this.u, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    jl4Var = new jl4(createBitmap, obj, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return jl4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            f8f.a();
        }
        return this.o;
    }

    public final int j() {
        bsb bsbVar = this.k;
        if (bsbVar != null) {
            return bsbVar.c();
        }
        return 0;
    }

    public final void k(qha qhaVar) {
        if (qhaVar == null) {
            return;
        }
        this.f.f(new r18(this, qhaVar, (byte) 0));
    }

    public final void l(r58 r58Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        kl8[] kl8VarArr;
        double d2;
        double d3;
        float atan2;
        kl8 kl8Var;
        float f;
        double d4;
        boolean z3;
        kl8 kl8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = r58Var;
        if (r58Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            f8f.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                pra praVar = this.g;
                GLES20.glViewport(0, 0, (int) praVar.a, (int) praVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                h11 h11Var = r58Var.e;
                int i3 = 2;
                mha mhaVar = (mha) map.get(h11Var.h(2));
                if (mhaVar == null) {
                    return;
                }
                GLES20.glUseProgram(mhaVar.a);
                bsb bsbVar = (bsb) this.j.get(Integer.valueOf(h11Var.k()));
                if (bsbVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    bsbVar = new bsb(BitmapFactory.decodeResource(a.b.getResources(), h11Var.k(), options));
                    this.j.put(Integer.valueOf(h11Var.k()), bsbVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, bsbVar.c());
                GLES20.glUniformMatrix4fv(mhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(mhaVar.d("texture"), 0);
                af9 af9Var = this.e;
                if (z2) {
                    af9Var.f = 1.0f;
                } else {
                    af9Var.f = this.f.getScaleX();
                }
                af9 af9Var2 = this.e;
                af9Var2.a = r58Var.d;
                af9Var2.b = r58Var.e.j();
                af9Var2.c = z2 ? 1.0f : r58Var.e.a();
                r58Var.e.getClass();
                af9Var2.d = 0.0f;
                af9Var2.e = r58Var.e.g();
                Vector vector = r58Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = r58Var.b;
                    if (size == 1) {
                        kl8[] kl8VarArr2 = new kl8[vector2.size()];
                        vector2.toArray(kl8VarArr2);
                        kl8 kl8Var3 = kl8VarArr2[0];
                        float f6 = ((af9Var2.a * af9Var2.e) * 1.0f) / af9Var2.f;
                        kl8Var3.getClass();
                        PointF pointF = new PointF((float) kl8Var3.a, (float) kl8Var3.b);
                        float f7 = Math.abs(af9Var2.d) > 0.0f ? af9Var2.d : 0.0f;
                        float f8 = af9Var2.c;
                        af9Var2.c();
                        af9Var2.b(1);
                        af9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        kl8[] kl8VarArr3 = new kl8[size2];
                        vector2.toArray(kl8VarArr3);
                        af9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            kl8 kl8Var4 = kl8VarArr3[i4];
                            int i5 = i4 + 1;
                            kl8 kl8Var5 = kl8VarArr3[i5];
                            double a = kl8Var4.a(kl8Var5);
                            int i6 = size2;
                            double d6 = kl8Var5.a - kl8Var4.a;
                            int i7 = i3;
                            double d7 = kl8Var5.b - kl8Var4.b;
                            double d8 = kl8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - kl8Var4.c;
                            kl8 kl8Var6 = new kl8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(af9Var2.d) > f9) {
                                kl8[] kl8VarArr4 = kl8VarArr3;
                                atan2 = af9Var2.d;
                                kl8VarArr = kl8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                kl8VarArr = kl8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((af9Var2.a * d3) * af9Var2.e) * 1.0d) / af9Var2.f);
                            double max = Math.max(1.0f, af9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                kl8Var = new kl8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                kl8Var = kl8Var6;
                            }
                            float min = Math.min(1.0f, af9Var2.c * 1.15f);
                            boolean z4 = kl8Var4.d;
                            boolean z5 = kl8Var5.d;
                            kl8[] kl8VarArr5 = kl8VarArr;
                            int ceil = (int) Math.ceil((a - af9Var2.g) / max);
                            int i8 = af9Var2.h;
                            af9Var2.b(ceil);
                            ByteBuffer byteBuffer = af9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < af9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = af9Var2.g;
                            kl8 kl8Var7 = new kl8(kl8Var4.a + (kl8Var.a * d12), kl8Var4.b + (kl8Var.b * d12), kl8Var4.c + (kl8Var.c * d12));
                            double d13 = d12;
                            kl8 kl8Var8 = kl8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    kl8Var2 = kl8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                kl8Var2 = kl8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                kl8 kl8Var9 = kl8Var8;
                                boolean a2 = af9Var2.a(new PointF((float) kl8Var8.a, (float) kl8Var8.b), f2, f3, z4 ? min : af9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                kl8 kl8Var10 = new kl8(kl8Var9.a + (kl8Var.a * max), kl8Var9.b + (kl8Var.b * max), kl8Var9.c + (kl8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                kl8Var8 = kl8Var10;
                                kl8Var5 = kl8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                af9Var2.b(1);
                                af9Var2.a(new PointF((float) kl8Var2.a, (float) kl8Var2.b), f2, f3, min, -1);
                            }
                            af9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            kl8VarArr3 = kl8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    r58Var.a = af9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = af9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = af9Var2.j;
                        if (byteBuffer2 != null && af9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = af9Var2.j.getFloat();
                            float f13 = af9Var2.j.getFloat();
                            float f14 = af9Var2.j.getFloat();
                            float f15 = af9Var2.j.getFloat();
                            float f16 = af9Var2.j.getFloat();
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
            ic9 ic9Var = this.a;
            if (ic9Var != null) {
                ic9Var.f0();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final px m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, z, false).c;
        Object obj = this.a.b;
        px pxVar = new px(byteBuffer, z ? 1 : 0, rectF);
        ((if9) this.a.b).b.b(UUID.randomUUID(), new t18(this, pxVar, (byte) 1));
        return pxVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, r58 r58Var, float f) {
        Object obj;
        if (r58Var != null) {
            h11 h11Var = r58Var.e;
            if (h11Var == null) {
                h11Var = this.i;
            }
            boolean z = this.G && ((h11Var instanceof f11) || (h11Var instanceof d11));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(h11Var.h(0));
            sb.append(z ? "_masking" : "");
            mha mhaVar = (mha) map.get(sb.toString());
            if (mhaVar == null) {
                return;
            }
            GLES20.glUseProgram(mhaVar.a);
            GLES20.glUniformMatrix4fv(mhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(mhaVar.d("texture"), 0);
            GLES20.glUniform1i(mhaVar.d("mask"), 1);
            mha.a(mhaVar.d("color"), yn2.o(r58Var.c, (int) (h11Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(mhaVar.d("otexture"), 2);
                GLES20.glUniform1f(mhaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (h11Var instanceof b11) {
                GLES20.glUniform1i(mhaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                em0 em0Var = this.F;
                if (em0Var != null) {
                    obj = em0Var.h;
                    jm0 jm0Var = em0Var.m;
                    GLES20.glBindTexture(3553, jm0Var != null ? jm0Var.s[2] : -1);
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
                    f8f.a();
                }
                bsb bsbVar = this.z;
                if (bsbVar != null) {
                    GLES20.glBindTexture(3553, bsbVar.c());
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
            f8f.a();
        }
    }

    public final void o(int i, int i2, qha qhaVar, float f) {
        mha mhaVar;
        if (qhaVar != null) {
            h11 h11Var = this.i;
            g11 g11Var = qhaVar.a;
            if (g11Var != null && i == this.q) {
                h11Var = g11Var;
            }
            if (h11Var == null || this.f == null || (mhaVar = (mha) this.r.get(h11Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(mhaVar.a);
            GLES20.glUniformMatrix4fv(mhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(mhaVar.d("texture"), 0);
            GLES20.glUniform1i(mhaVar.d("mask"), 1);
            mha.a(mhaVar.d("color"), yn2.o(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (h11Var instanceof g11) {
                GLES20.glUniform1i(mhaVar.d(TeXSymbolParser.TYPE_ATTR), ((g11) h11Var).n());
                int d = mhaVar.d("resolution");
                pra praVar = this.g;
                GLES20.glUniform2f(d, praVar.a, praVar.b);
                GLES20.glUniform2f(mhaVar.d("center"), qhaVar.b, qhaVar.c);
                GLES20.glUniform2f(mhaVar.d("radius"), qhaVar.d, qhaVar.e);
                GLES20.glUniform1f(mhaVar.d("thickness"), qhaVar.f);
                GLES20.glUniform1f(mhaVar.d("rounding"), qhaVar.g);
                GLES20.glUniform2f(mhaVar.d("middle"), qhaVar.i, qhaVar.j);
                GLES20.glUniform1f(mhaVar.d("rotation"), qhaVar.h);
                GLES20.glUniform1i(mhaVar.d("fill"), qhaVar.l ? 1 : 0);
                GLES20.glUniform1f(mhaVar.d("arrowTriangleLength"), qhaVar.k);
                GLES20.glUniform1i(mhaVar.d("composite"), 0);
                GLES20.glUniform1i(mhaVar.d("clear"), qhaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            f8f.a();
        }
    }

    public final void p(px pxVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        ic9 ic9Var;
        bsb bsbVar;
        if (pxVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) pxVar.d);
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
                ae4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (pxVar.b && (bsbVar = this.D) != null) {
                j = bsbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) pxVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) pxVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (ic9Var = this.a) != null) {
                ic9Var.f0();
            }
            if (!z || (file = (File) pxVar.d) == null) {
                return;
            }
            file.delete();
            pxVar.d = null;
        }
    }

    public final void q(h11 h11Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = h11Var;
        if ((h11Var instanceof b11) && (bitmap = this.A) != null && this.F == null) {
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
            if9 if9Var = this.f;
            if (if9Var != null && (c = if9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            bsb bsbVar = this.z;
            if (bsbVar != null) {
                bsbVar.a(false);
            }
            this.z = new bsb(this.C);
        }
    }
}
