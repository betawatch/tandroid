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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i68 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public zhe D;
    public boolean E;
    public final tn0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public p77 a;
    public ca8 b;
    public ala c;
    public ala d;
    public ui9 f;
    public final uua g;
    public RectF h;
    public n21 i;
    public zhe k;
    public zhe l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public cz w;
    public final float[] x;
    public float[] y;
    public zhe z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final mi9 e = new mi9();

    public i68(uua uuaVar, Bitmap bitmap, int i, tn0 tn0Var) {
        this.F = tn0Var;
        this.g = uuaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) uuaVar.a) * ((int) uuaVar.b)) << 2);
        this.x = fmh.b(uuaVar.a, uuaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(uuaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(uuaVar.b);
        this.m.putFloat(uuaVar.a);
        this.m.putFloat(uuaVar.b);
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
        zhe zheVar = this.k;
        if (zheVar != null) {
            zheVar.a(z);
        }
        zhe zheVar2 = this.D;
        if (zheVar2 != null) {
            zheVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (zhe zheVar3 : hashMap.values()) {
            if (zheVar3 != null) {
                zheVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        zhe zheVar4 = this.z;
        if (zheVar4 != null) {
            zheVar4.a(true);
        }
        zhe zheVar5 = this.l;
        if (zheVar5 != null) {
            zheVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (vka vkaVar : map.values()) {
                if (vkaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    vkaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        s1i.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            uua uuaVar = this.g;
            GLES20.glViewport(0, 0, (int) uuaVar.a, (int) uuaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        p77 p77Var = this.a;
        if (p77Var != null) {
            p77Var.e0();
        }
        mi9 mi9Var = this.e;
        mi9Var.h = 0;
        mi9Var.g = 0.0d;
        ByteBuffer byteBuffer = mi9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(ca8 ca8Var, int i, boolean z, ow5 ow5Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new mn3(this, ca8Var, i, z, ow5Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cz d(ca8 ca8Var, int i, RectF rectF) {
        cz m;
        p77 p77Var;
        Object obj;
        boolean z;
        n21 n21Var = this.i;
        if (ca8Var != null) {
            n21Var = ca8Var.e;
        }
        n21 n21Var2 = n21Var;
        if (this.F == null || !(((z = n21Var2 instanceof h21)) || (n21Var2 instanceof j21))) {
            m = m(rectF, false);
        } else {
            boolean z2 = this.E;
            if (rectF == null || !rectF.setIntersect(rectF, f())) {
                m = null;
            } else {
                ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, false, false).c;
                Object obj2 = this.a.b;
                cz czVar = new cz(byteBuffer, 0, rectF);
                ByteBuffer byteBuffer2 = (ByteBuffer) h(rectF, true, true, false).c;
                Object obj3 = this.a.b;
                ((ui9) this.a.b).b.b(UUID.randomUUID(), new ki7((Object) this, (Object) czVar, (Object) new cz(byteBuffer2, 1, rectF), z2, (byte) 6));
                m = czVar;
            }
            this.E = z;
        }
        this.s++;
        int i2 = (this.F == null || !((n21Var2 instanceof h21) || (n21Var2 instanceof j21))) ? 1 : 2;
        for (int i3 = 0; i3 < i2; i3++) {
            GLES20.glBindFramebuffer(36160, i());
            int j = j();
            if (this.F != null && (((n21Var2 instanceof h21) && i3 == 0) || ((n21Var2 instanceof j21) && i3 == 1))) {
                zhe zheVar = this.D;
                j = zheVar != null ? zheVar.c() : 0;
            }
            if (i3 == 1 && (n21Var2 instanceof h21)) {
                n21Var2 = new j21();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            uua uuaVar = this.g;
            GLES20.glViewport(0, 0, (int) uuaVar.a, (int) uuaVar.b);
            vka vkaVar = (vka) this.r.get(n21Var2.h(1));
            if (vkaVar == null) {
                return null;
            }
            GLES20.glUseProgram(vkaVar.a);
            GLES20.glUniformMatrix4fv(vkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(vkaVar.d("texture"), 0);
            GLES20.glUniform1i(vkaVar.d("mask"), 1);
            vka.a(vkaVar.d("color"), ro2.p(i, (int) (n21Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (n21Var2 instanceof h21) {
                GLES20.glUniform1i(vkaVar.d("blured"), 2);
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
        if (this.s <= 0 && (p77Var = this.a) != null) {
            p77Var.e0();
        }
        this.s--;
        mi9 mi9Var = this.e;
        mi9Var.h = 0;
        mi9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = mi9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final cz e(ala alaVar, int i, RectF rectF) {
        n21 n21Var = alaVar.a;
        if (n21Var == null) {
            n21Var = this.i;
        }
        cz m = m(rectF, this.F != null && (n21Var instanceof h21));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        uua uuaVar = this.g;
        GLES20.glViewport(0, 0, (int) uuaVar.a, (int) uuaVar.b);
        vka vkaVar = (vka) this.r.get(n21Var.h(1));
        if (vkaVar == null) {
            return null;
        }
        GLES20.glUseProgram(vkaVar.a);
        GLES20.glUniformMatrix4fv(vkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(vkaVar.d("texture"), 0);
        GLES20.glUniform1i(vkaVar.d("mask"), 1);
        vka.a(vkaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((n21Var instanceof h21) && this.z != null) {
            GLES20.glUniform1i(vkaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (n21Var instanceof m21) {
            GLES20.glUniform1i(vkaVar.d(TeXSymbolParser.TYPE_ATTR), alaVar.a.n());
            GLES20.glUniform2f(vkaVar.d("resolution"), uuaVar.a, uuaVar.b);
            GLES20.glUniform2f(vkaVar.d("center"), alaVar.b, alaVar.c);
            GLES20.glUniform2f(vkaVar.d("radius"), alaVar.d, alaVar.e);
            GLES20.glUniform1f(vkaVar.d("thickness"), alaVar.f);
            GLES20.glUniform1f(vkaVar.d("rounding"), alaVar.g);
            GLES20.glUniform2f(vkaVar.d("middle"), alaVar.i, alaVar.j);
            GLES20.glUniform1f(vkaVar.d("rotation"), alaVar.h);
            GLES20.glUniform1i(vkaVar.d("fill"), alaVar.l ? 1 : 0);
            GLES20.glUniform1f(vkaVar.d("arrowTriangleLength"), alaVar.k);
            GLES20.glUniform1i(vkaVar.d("composite"), 1);
            GLES20.glUniform1i(vkaVar.d("clear"), 0);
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
        p77 p77Var = this.a;
        if (p77Var != null && this.s <= 0) {
            p77Var.e0();
        }
        this.s--;
        mi9 mi9Var = this.e;
        mi9Var.h = 0;
        mi9Var.g = 0.0d;
        ByteBuffer byteBuffer = mi9Var.j;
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
        uua uuaVar = this.g;
        return new RectF(0.0f, 0.0f, uuaVar.a, uuaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = zhe.b(this.g);
        this.p = b;
        return b;
    }

    public final dy3 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        zhe zheVar;
        dy3 dy3Var;
        vka vkaVar;
        zhe zheVar2;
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
        uua uuaVar = this.g;
        GLES20.glViewport(0, 0, (int) uuaVar.a, (int) uuaVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            vka vkaVar2 = (vka) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (vkaVar2 != null) {
                GLES20.glUseProgram(vkaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = fmh.c(this.x, fmh.a(matrix));
                GLES20.glUniformMatrix4fv(vkaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(vkaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (zheVar = this.D) == null) ? j() : zheVar.c());
                } else {
                    GLES20.glUniform1i(vkaVar2.d("texture"), 1);
                    GLES20.glUniform1i(vkaVar2.d("mask"), 0);
                    GLES20.glUniform1f(vkaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (zheVar2 = this.D) == null) ? j() : zheVar2.c());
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
                if (z3 && !z2 && (vkaVar = (vka) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(vkaVar.a);
                    GLES20.glUniformMatrix4fv(vkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(vkaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(vkaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(vkaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    yn0 yn0Var = this.F.m;
                    GLES20.glBindTexture(3553, yn0Var != null ? yn0Var.s[2] : -1);
                    GLES20.glUniform1f(vkaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(vkaVar.d("mask"), 2);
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
                byte b = 22;
                if (z) {
                    dy3Var = new dy3(obj, this.u, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    dy3Var = new dy3(createBitmap, obj, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return dy3Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            s1i.a();
        }
        return this.o;
    }

    public final int j() {
        zhe zheVar = this.k;
        if (zheVar != null) {
            return zheVar.c();
        }
        return 0;
    }

    public final void k(ala alaVar) {
        if (alaVar == null) {
            return;
        }
        this.f.f(new e68(this, alaVar, (byte) 0));
    }

    public final void l(ca8 ca8Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        hp8[] hp8VarArr;
        double d2;
        double d3;
        float atan2;
        hp8 hp8Var;
        float f;
        double d4;
        boolean z3;
        hp8 hp8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = ca8Var;
        if (ca8Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            s1i.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                uua uuaVar = this.g;
                GLES20.glViewport(0, 0, (int) uuaVar.a, (int) uuaVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                n21 n21Var = ca8Var.e;
                int i3 = 2;
                vka vkaVar = (vka) map.get(n21Var.h(2));
                if (vkaVar == null) {
                    return;
                }
                GLES20.glUseProgram(vkaVar.a);
                zhe zheVar = (zhe) this.j.get(Integer.valueOf(n21Var.k()));
                if (zheVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    zheVar = new zhe(BitmapFactory.decodeResource(a.b.getResources(), n21Var.k(), options));
                    this.j.put(Integer.valueOf(n21Var.k()), zheVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, zheVar.c());
                GLES20.glUniformMatrix4fv(vkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(vkaVar.d("texture"), 0);
                mi9 mi9Var = this.e;
                if (z2) {
                    mi9Var.f = 1.0f;
                } else {
                    mi9Var.f = this.f.getScaleX();
                }
                mi9 mi9Var2 = this.e;
                mi9Var2.a = ca8Var.d;
                mi9Var2.b = ca8Var.e.j();
                mi9Var2.c = z2 ? 1.0f : ca8Var.e.a();
                ca8Var.e.getClass();
                mi9Var2.d = 0.0f;
                mi9Var2.e = ca8Var.e.g();
                Vector vector = ca8Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = ca8Var.b;
                    if (size == 1) {
                        hp8[] hp8VarArr2 = new hp8[vector2.size()];
                        vector2.toArray(hp8VarArr2);
                        hp8 hp8Var3 = hp8VarArr2[0];
                        float f6 = ((mi9Var2.a * mi9Var2.e) * 1.0f) / mi9Var2.f;
                        hp8Var3.getClass();
                        PointF pointF = new PointF((float) hp8Var3.a, (float) hp8Var3.b);
                        float f7 = Math.abs(mi9Var2.d) > 0.0f ? mi9Var2.d : 0.0f;
                        float f8 = mi9Var2.c;
                        mi9Var2.c();
                        mi9Var2.b(1);
                        mi9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        hp8[] hp8VarArr3 = new hp8[size2];
                        vector2.toArray(hp8VarArr3);
                        mi9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            hp8 hp8Var4 = hp8VarArr3[i4];
                            int i5 = i4 + 1;
                            hp8 hp8Var5 = hp8VarArr3[i5];
                            double a = hp8Var4.a(hp8Var5);
                            int i6 = size2;
                            double d6 = hp8Var5.a - hp8Var4.a;
                            int i7 = i3;
                            double d7 = hp8Var5.b - hp8Var4.b;
                            double d8 = hp8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - hp8Var4.c;
                            hp8 hp8Var6 = new hp8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(mi9Var2.d) > f9) {
                                hp8[] hp8VarArr4 = hp8VarArr3;
                                atan2 = mi9Var2.d;
                                hp8VarArr = hp8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                hp8VarArr = hp8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((mi9Var2.a * d3) * mi9Var2.e) * 1.0d) / mi9Var2.f);
                            double max = Math.max(1.0f, mi9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                hp8Var = new hp8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                hp8Var = hp8Var6;
                            }
                            float min = Math.min(1.0f, mi9Var2.c * 1.15f);
                            boolean z4 = hp8Var4.d;
                            boolean z5 = hp8Var5.d;
                            hp8[] hp8VarArr5 = hp8VarArr;
                            int ceil = (int) Math.ceil((a - mi9Var2.g) / max);
                            int i8 = mi9Var2.h;
                            mi9Var2.b(ceil);
                            ByteBuffer byteBuffer = mi9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < mi9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = mi9Var2.g;
                            hp8 hp8Var7 = new hp8(hp8Var4.a + (hp8Var.a * d12), hp8Var4.b + (hp8Var.b * d12), hp8Var4.c + (hp8Var.c * d12));
                            double d13 = d12;
                            hp8 hp8Var8 = hp8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    hp8Var2 = hp8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                hp8Var2 = hp8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                hp8 hp8Var9 = hp8Var8;
                                boolean a2 = mi9Var2.a(new PointF((float) hp8Var8.a, (float) hp8Var8.b), f2, f3, z4 ? min : mi9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                hp8 hp8Var10 = new hp8(hp8Var9.a + (hp8Var.a * max), hp8Var9.b + (hp8Var.b * max), hp8Var9.c + (hp8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                hp8Var8 = hp8Var10;
                                hp8Var5 = hp8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                mi9Var2.b(1);
                                mi9Var2.a(new PointF((float) hp8Var2.a, (float) hp8Var2.b), f2, f3, min, -1);
                            }
                            mi9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            hp8VarArr3 = hp8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    ca8Var.a = mi9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = mi9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = mi9Var2.j;
                        if (byteBuffer2 != null && mi9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = mi9Var2.j.getFloat();
                            float f13 = mi9Var2.j.getFloat();
                            float f14 = mi9Var2.j.getFloat();
                            float f15 = mi9Var2.j.getFloat();
                            float f16 = mi9Var2.j.getFloat();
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
            p77 p77Var = this.a;
            if (p77Var != null) {
                p77Var.e0();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final cz m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, z, false).c;
        Object obj = this.a.b;
        cz czVar = new cz(byteBuffer, z ? 1 : 0, rectF);
        ((ui9) this.a.b).b.b(UUID.randomUUID(), new g68(this, czVar, (byte) 1));
        return czVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, ca8 ca8Var, float f) {
        Object obj;
        if (ca8Var != null) {
            n21 n21Var = ca8Var.e;
            if (n21Var == null) {
                n21Var = this.i;
            }
            boolean z = this.G && ((n21Var instanceof l21) || (n21Var instanceof j21));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(n21Var.h(0));
            sb.append(z ? "_masking" : "");
            vka vkaVar = (vka) map.get(sb.toString());
            if (vkaVar == null) {
                return;
            }
            GLES20.glUseProgram(vkaVar.a);
            GLES20.glUniformMatrix4fv(vkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(vkaVar.d("texture"), 0);
            GLES20.glUniform1i(vkaVar.d("mask"), 1);
            vka.a(vkaVar.d("color"), ro2.p(ca8Var.c, (int) (n21Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(vkaVar.d("otexture"), 2);
                GLES20.glUniform1f(vkaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (n21Var instanceof h21) {
                GLES20.glUniform1i(vkaVar.d("blured"), 2);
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
                    s1i.a();
                }
                zhe zheVar = this.z;
                if (zheVar != null) {
                    GLES20.glBindTexture(3553, zheVar.c());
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
            s1i.a();
        }
    }

    public final void o(int i, int i2, ala alaVar, float f) {
        vka vkaVar;
        if (alaVar != null) {
            n21 n21Var = this.i;
            m21 m21Var = alaVar.a;
            if (m21Var != null && i == this.q) {
                n21Var = m21Var;
            }
            if (n21Var == null || this.f == null || (vkaVar = (vka) this.r.get(n21Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(vkaVar.a);
            GLES20.glUniformMatrix4fv(vkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(vkaVar.d("texture"), 0);
            GLES20.glUniform1i(vkaVar.d("mask"), 1);
            vka.a(vkaVar.d("color"), ro2.p(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (n21Var instanceof m21) {
                GLES20.glUniform1i(vkaVar.d(TeXSymbolParser.TYPE_ATTR), ((m21) n21Var).n());
                int d = vkaVar.d("resolution");
                uua uuaVar = this.g;
                GLES20.glUniform2f(d, uuaVar.a, uuaVar.b);
                GLES20.glUniform2f(vkaVar.d("center"), alaVar.b, alaVar.c);
                GLES20.glUniform2f(vkaVar.d("radius"), alaVar.d, alaVar.e);
                GLES20.glUniform1f(vkaVar.d("thickness"), alaVar.f);
                GLES20.glUniform1f(vkaVar.d("rounding"), alaVar.g);
                GLES20.glUniform2f(vkaVar.d("middle"), alaVar.i, alaVar.j);
                GLES20.glUniform1f(vkaVar.d("rotation"), alaVar.h);
                GLES20.glUniform1i(vkaVar.d("fill"), alaVar.l ? 1 : 0);
                GLES20.glUniform1f(vkaVar.d("arrowTriangleLength"), alaVar.k);
                GLES20.glUniform1i(vkaVar.d("composite"), 0);
                GLES20.glUniform1i(vkaVar.d("clear"), alaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            s1i.a();
        }
    }

    public final void p(cz czVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        p77 p77Var;
        zhe zheVar;
        if (czVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) czVar.d);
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
                tg4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (czVar.b && (zheVar = this.D) != null) {
                j = zheVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) czVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) czVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (p77Var = this.a) != null) {
                p77Var.e0();
            }
            if (!z || (file = (File) czVar.d) == null) {
                return;
            }
            file.delete();
            czVar.d = null;
        }
    }

    public final void q(n21 n21Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = n21Var;
        if ((n21Var instanceof h21) && (bitmap = this.A) != null && this.F == null) {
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
            ui9 ui9Var = this.f;
            if (ui9Var != null && (c = ui9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            zhe zheVar = this.z;
            if (zheVar != null) {
                zheVar.a(false);
            }
            this.z = new zhe(this.C);
        }
    }
}
