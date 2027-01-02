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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a18 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public due D;
    public boolean E;
    public final kn0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public i88 a;
    public p48 b;
    public wba c;
    public wba d;
    public jb9 f;
    public final ala g;
    public RectF h;
    public x11 i;
    public due k;
    public due l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public xy w;
    public final float[] x;
    public float[] y;
    public due z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final bb9 e = new bb9();

    public a18(ala alaVar, Bitmap bitmap, int i, kn0 kn0Var) {
        this.F = kn0Var;
        this.g = alaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) alaVar.a) * ((int) alaVar.b)) << 2);
        this.x = iyh.b(alaVar.a, alaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(alaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(alaVar.b);
        this.m.putFloat(alaVar.a);
        this.m.putFloat(alaVar.b);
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
        due dueVar = this.k;
        if (dueVar != null) {
            dueVar.a(z);
        }
        due dueVar2 = this.D;
        if (dueVar2 != null) {
            dueVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (due dueVar3 : hashMap.values()) {
            if (dueVar3 != null) {
                dueVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        due dueVar4 = this.z;
        if (dueVar4 != null) {
            dueVar4.a(true);
        }
        due dueVar5 = this.l;
        if (dueVar5 != null) {
            dueVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (rba rbaVar : map.values()) {
                if (rbaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    rbaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        bfi.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            ala alaVar = this.g;
            GLES20.glViewport(0, 0, (int) alaVar.a, (int) alaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        i88 i88Var = this.a;
        if (i88Var != null) {
            i88Var.O();
        }
        bb9 bb9Var = this.e;
        bb9Var.h = 0;
        bb9Var.g = 0.0d;
        ByteBuffer byteBuffer = bb9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(p48 p48Var, int i, boolean z, ir5 ir5Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new qk3(this, p48Var, i, z, ir5Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xy d(p48 p48Var, int i, RectF rectF) {
        xy m;
        i88 i88Var;
        Object obj;
        boolean z;
        x11 x11Var = this.i;
        if (p48Var != null) {
            x11Var = p48Var.e;
        }
        x11 x11Var2 = x11Var;
        if (this.F == null || !(((z = x11Var2 instanceof r11)) || (x11Var2 instanceof t11))) {
            m = m(rectF, false);
        } else {
            boolean z2 = this.E;
            if (rectF == null || !rectF.setIntersect(rectF, f())) {
                m = null;
            } else {
                ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, false, false).c;
                Object obj2 = this.a.b;
                xy xyVar = new xy(byteBuffer, 0, rectF);
                ByteBuffer byteBuffer2 = (ByteBuffer) h(rectF, true, true, false).c;
                Object obj3 = this.a.b;
                ((jb9) this.a.b).b.b(UUID.randomUUID(), new uc7((Object) this, (Object) xyVar, (Object) new xy(byteBuffer2, 1, rectF), z2, (byte) 6));
                m = xyVar;
            }
            this.E = z;
        }
        this.s++;
        int i2 = (this.F == null || !((x11Var2 instanceof r11) || (x11Var2 instanceof t11))) ? 1 : 2;
        for (int i3 = 0; i3 < i2; i3++) {
            GLES20.glBindFramebuffer(36160, i());
            int j = j();
            if (this.F != null && (((x11Var2 instanceof r11) && i3 == 0) || ((x11Var2 instanceof t11) && i3 == 1))) {
                due dueVar = this.D;
                j = dueVar != null ? dueVar.c() : 0;
            }
            if (i3 == 1 && (x11Var2 instanceof r11)) {
                x11Var2 = new t11();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            ala alaVar = this.g;
            GLES20.glViewport(0, 0, (int) alaVar.a, (int) alaVar.b);
            rba rbaVar = (rba) this.r.get(x11Var2.h(1));
            if (rbaVar == null) {
                return null;
            }
            GLES20.glUseProgram(rbaVar.a);
            GLES20.glUniformMatrix4fv(rbaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(rbaVar.d("texture"), 0);
            GLES20.glUniform1i(rbaVar.d("mask"), 1);
            rba.a(rbaVar.d("color"), im2.p(i, (int) (x11Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (x11Var2 instanceof r11) {
                GLES20.glUniform1i(rbaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                kn0 kn0Var = this.F;
                if (kn0Var != null) {
                    obj = kn0Var.h;
                    pn0 pn0Var = kn0Var.m;
                    GLES20.glBindTexture(3553, pn0Var != null ? pn0Var.s[2] : -1);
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
        if (this.s <= 0 && (i88Var = this.a) != null) {
            i88Var.O();
        }
        this.s--;
        bb9 bb9Var = this.e;
        bb9Var.h = 0;
        bb9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = bb9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final xy e(wba wbaVar, int i, RectF rectF) {
        x11 x11Var = wbaVar.a;
        if (x11Var == null) {
            x11Var = this.i;
        }
        xy m = m(rectF, this.F != null && (x11Var instanceof r11));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        ala alaVar = this.g;
        GLES20.glViewport(0, 0, (int) alaVar.a, (int) alaVar.b);
        rba rbaVar = (rba) this.r.get(x11Var.h(1));
        if (rbaVar == null) {
            return null;
        }
        GLES20.glUseProgram(rbaVar.a);
        GLES20.glUniformMatrix4fv(rbaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(rbaVar.d("texture"), 0);
        GLES20.glUniform1i(rbaVar.d("mask"), 1);
        rba.a(rbaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((x11Var instanceof r11) && this.z != null) {
            GLES20.glUniform1i(rbaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (x11Var instanceof w11) {
            GLES20.glUniform1i(rbaVar.d(TeXSymbolParser.TYPE_ATTR), wbaVar.a.n());
            GLES20.glUniform2f(rbaVar.d("resolution"), alaVar.a, alaVar.b);
            GLES20.glUniform2f(rbaVar.d("center"), wbaVar.b, wbaVar.c);
            GLES20.glUniform2f(rbaVar.d("radius"), wbaVar.d, wbaVar.e);
            GLES20.glUniform1f(rbaVar.d("thickness"), wbaVar.f);
            GLES20.glUniform1f(rbaVar.d("rounding"), wbaVar.g);
            GLES20.glUniform2f(rbaVar.d("middle"), wbaVar.i, wbaVar.j);
            GLES20.glUniform1f(rbaVar.d("rotation"), wbaVar.h);
            GLES20.glUniform1i(rbaVar.d("fill"), wbaVar.l ? 1 : 0);
            GLES20.glUniform1f(rbaVar.d("arrowTriangleLength"), wbaVar.k);
            GLES20.glUniform1i(rbaVar.d("composite"), 1);
            GLES20.glUniform1i(rbaVar.d("clear"), 0);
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
        i88 i88Var = this.a;
        if (i88Var != null && this.s <= 0) {
            i88Var.O();
        }
        this.s--;
        bb9 bb9Var = this.e;
        bb9Var.h = 0;
        bb9Var.g = 0.0d;
        ByteBuffer byteBuffer = bb9Var.j;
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
        ala alaVar = this.g;
        return new RectF(0.0f, 0.0f, alaVar.a, alaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = due.b(this.g);
        this.p = b;
        return b;
    }

    public final cu3 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        due dueVar;
        cu3 cu3Var;
        rba rbaVar;
        due dueVar2;
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int width = (int) rectF.width();
        int height = (int) rectF.height();
        boolean z4 = false;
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
        ala alaVar = this.g;
        GLES20.glViewport(0, 0, (int) alaVar.a, (int) alaVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            rba rbaVar2 = (rba) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (rbaVar2 != null) {
                GLES20.glUseProgram(rbaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = iyh.c(this.x, iyh.a(matrix));
                GLES20.glUniformMatrix4fv(rbaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(rbaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (dueVar = this.D) == null) ? j() : dueVar.c());
                } else {
                    GLES20.glUniform1i(rbaVar2.d("texture"), 1);
                    GLES20.glUniform1i(rbaVar2.d("mask"), 0);
                    GLES20.glUniform1f(rbaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (dueVar2 = this.D) == null) ? j() : dueVar2.c());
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
                if (z3 && !z2 && (rbaVar = (rba) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(rbaVar.a);
                    GLES20.glUniformMatrix4fv(rbaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(rbaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(rbaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(rbaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    pn0 pn0Var = this.F.m;
                    GLES20.glBindTexture(3553, pn0Var != null ? pn0Var.s[2] : -1);
                    GLES20.glUniform1f(rbaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(rbaVar.d("mask"), 2);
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
                byte b = 25;
                if (z) {
                    cu3Var = new cu3(obj, this.u, z4, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    cu3Var = new cu3(createBitmap, obj, z4, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return cu3Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            bfi.a();
        }
        return this.o;
    }

    public final int j() {
        due dueVar = this.k;
        if (dueVar != null) {
            return dueVar.c();
        }
        return 0;
    }

    public final void k(wba wbaVar) {
        if (wbaVar == null) {
            return;
        }
        this.f.f(new w08(this, wbaVar, (byte) 0));
    }

    public final void l(p48 p48Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        lj8[] lj8VarArr;
        double d2;
        double d3;
        float atan2;
        lj8 lj8Var;
        float f;
        double d4;
        boolean z3;
        lj8 lj8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = p48Var;
        if (p48Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            bfi.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                ala alaVar = this.g;
                GLES20.glViewport(0, 0, (int) alaVar.a, (int) alaVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                x11 x11Var = p48Var.e;
                int i3 = 2;
                rba rbaVar = (rba) map.get(x11Var.h(2));
                if (rbaVar == null) {
                    return;
                }
                GLES20.glUseProgram(rbaVar.a);
                due dueVar = (due) this.j.get(Integer.valueOf(x11Var.k()));
                if (dueVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    dueVar = new due(BitmapFactory.decodeResource(a.b.getResources(), x11Var.k(), options));
                    this.j.put(Integer.valueOf(x11Var.k()), dueVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, dueVar.c());
                GLES20.glUniformMatrix4fv(rbaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(rbaVar.d("texture"), 0);
                bb9 bb9Var = this.e;
                if (z2) {
                    bb9Var.f = 1.0f;
                } else {
                    bb9Var.f = this.f.getScaleX();
                }
                bb9 bb9Var2 = this.e;
                bb9Var2.a = p48Var.d;
                bb9Var2.b = p48Var.e.j();
                bb9Var2.c = z2 ? 1.0f : p48Var.e.a();
                p48Var.e.getClass();
                bb9Var2.d = 0.0f;
                bb9Var2.e = p48Var.e.g();
                Vector vector = p48Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = p48Var.b;
                    if (size == 1) {
                        lj8[] lj8VarArr2 = new lj8[vector2.size()];
                        vector2.toArray(lj8VarArr2);
                        lj8 lj8Var3 = lj8VarArr2[0];
                        float f6 = ((bb9Var2.a * bb9Var2.e) * 1.0f) / bb9Var2.f;
                        lj8Var3.getClass();
                        PointF pointF = new PointF((float) lj8Var3.a, (float) lj8Var3.b);
                        float f7 = Math.abs(bb9Var2.d) > 0.0f ? bb9Var2.d : 0.0f;
                        float f8 = bb9Var2.c;
                        bb9Var2.c();
                        bb9Var2.b(1);
                        bb9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        lj8[] lj8VarArr3 = new lj8[size2];
                        vector2.toArray(lj8VarArr3);
                        bb9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            lj8 lj8Var4 = lj8VarArr3[i4];
                            int i5 = i4 + 1;
                            lj8 lj8Var5 = lj8VarArr3[i5];
                            double a = lj8Var4.a(lj8Var5);
                            int i6 = size2;
                            double d6 = lj8Var5.a - lj8Var4.a;
                            int i7 = i3;
                            double d7 = lj8Var5.b - lj8Var4.b;
                            double d8 = lj8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - lj8Var4.c;
                            lj8 lj8Var6 = new lj8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(bb9Var2.d) > f9) {
                                lj8[] lj8VarArr4 = lj8VarArr3;
                                atan2 = bb9Var2.d;
                                lj8VarArr = lj8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                lj8VarArr = lj8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((bb9Var2.a * d3) * bb9Var2.e) * 1.0d) / bb9Var2.f);
                            double max = Math.max(1.0f, bb9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                lj8Var = new lj8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                lj8Var = lj8Var6;
                            }
                            float min = Math.min(1.0f, bb9Var2.c * 1.15f);
                            boolean z4 = lj8Var4.d;
                            boolean z5 = lj8Var5.d;
                            lj8[] lj8VarArr5 = lj8VarArr;
                            int ceil = (int) Math.ceil((a - bb9Var2.g) / max);
                            int i8 = bb9Var2.h;
                            bb9Var2.b(ceil);
                            ByteBuffer byteBuffer = bb9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < bb9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = bb9Var2.g;
                            lj8 lj8Var7 = new lj8(lj8Var4.a + (lj8Var.a * d12), lj8Var4.b + (lj8Var.b * d12), lj8Var4.c + (lj8Var.c * d12));
                            double d13 = d12;
                            lj8 lj8Var8 = lj8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    lj8Var2 = lj8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                lj8Var2 = lj8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                lj8 lj8Var9 = lj8Var8;
                                boolean a2 = bb9Var2.a(new PointF((float) lj8Var8.a, (float) lj8Var8.b), f2, f3, z4 ? min : bb9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                lj8 lj8Var10 = new lj8(lj8Var9.a + (lj8Var.a * max), lj8Var9.b + (lj8Var.b * max), lj8Var9.c + (lj8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                lj8Var8 = lj8Var10;
                                lj8Var5 = lj8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                bb9Var2.b(1);
                                bb9Var2.a(new PointF((float) lj8Var2.a, (float) lj8Var2.b), f2, f3, min, -1);
                            }
                            bb9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            lj8VarArr3 = lj8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    p48Var.a = bb9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = bb9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = bb9Var2.j;
                        if (byteBuffer2 != null && bb9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = bb9Var2.j.getFloat();
                            float f13 = bb9Var2.j.getFloat();
                            float f14 = bb9Var2.j.getFloat();
                            float f15 = bb9Var2.j.getFloat();
                            float f16 = bb9Var2.j.getFloat();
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
            i88 i88Var = this.a;
            if (i88Var != null) {
                i88Var.O();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final xy m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, z, false).c;
        Object obj = this.a.b;
        xy xyVar = new xy(byteBuffer, z ? 1 : 0, rectF);
        ((jb9) this.a.b).b.b(UUID.randomUUID(), new y08(this, xyVar, (byte) 1));
        return xyVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, p48 p48Var, float f) {
        Object obj;
        if (p48Var != null) {
            x11 x11Var = p48Var.e;
            if (x11Var == null) {
                x11Var = this.i;
            }
            boolean z = this.G && ((x11Var instanceof v11) || (x11Var instanceof t11));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(x11Var.h(0));
            sb.append(z ? "_masking" : "");
            rba rbaVar = (rba) map.get(sb.toString());
            if (rbaVar == null) {
                return;
            }
            GLES20.glUseProgram(rbaVar.a);
            GLES20.glUniformMatrix4fv(rbaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(rbaVar.d("texture"), 0);
            GLES20.glUniform1i(rbaVar.d("mask"), 1);
            rba.a(rbaVar.d("color"), im2.p(p48Var.c, (int) (x11Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(rbaVar.d("otexture"), 2);
                GLES20.glUniform1f(rbaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (x11Var instanceof r11) {
                GLES20.glUniform1i(rbaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                kn0 kn0Var = this.F;
                if (kn0Var != null) {
                    obj = kn0Var.h;
                    pn0 pn0Var = kn0Var.m;
                    GLES20.glBindTexture(3553, pn0Var != null ? pn0Var.s[2] : -1);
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
                    bfi.a();
                }
                due dueVar = this.z;
                if (dueVar != null) {
                    GLES20.glBindTexture(3553, dueVar.c());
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
            bfi.a();
        }
    }

    public final void o(int i, int i2, wba wbaVar, float f) {
        rba rbaVar;
        if (wbaVar != null) {
            x11 x11Var = this.i;
            w11 w11Var = wbaVar.a;
            if (w11Var != null && i == this.q) {
                x11Var = w11Var;
            }
            if (x11Var == null || this.f == null || (rbaVar = (rba) this.r.get(x11Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(rbaVar.a);
            GLES20.glUniformMatrix4fv(rbaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(rbaVar.d("texture"), 0);
            GLES20.glUniform1i(rbaVar.d("mask"), 1);
            rba.a(rbaVar.d("color"), im2.p(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (x11Var instanceof w11) {
                GLES20.glUniform1i(rbaVar.d(TeXSymbolParser.TYPE_ATTR), ((w11) x11Var).n());
                int d = rbaVar.d("resolution");
                ala alaVar = this.g;
                GLES20.glUniform2f(d, alaVar.a, alaVar.b);
                GLES20.glUniform2f(rbaVar.d("center"), wbaVar.b, wbaVar.c);
                GLES20.glUniform2f(rbaVar.d("radius"), wbaVar.d, wbaVar.e);
                GLES20.glUniform1f(rbaVar.d("thickness"), wbaVar.f);
                GLES20.glUniform1f(rbaVar.d("rounding"), wbaVar.g);
                GLES20.glUniform2f(rbaVar.d("middle"), wbaVar.i, wbaVar.j);
                GLES20.glUniform1f(rbaVar.d("rotation"), wbaVar.h);
                GLES20.glUniform1i(rbaVar.d("fill"), wbaVar.l ? 1 : 0);
                GLES20.glUniform1f(rbaVar.d("arrowTriangleLength"), wbaVar.k);
                GLES20.glUniform1i(rbaVar.d("composite"), 0);
                GLES20.glUniform1i(rbaVar.d("clear"), wbaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            bfi.a();
        }
    }

    public final void p(xy xyVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        i88 i88Var;
        due dueVar;
        if (xyVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) xyVar.d);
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
                xc4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (xyVar.b && (dueVar = this.D) != null) {
                j = dueVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) xyVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) xyVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (i88Var = this.a) != null) {
                i88Var.O();
            }
            if (!z || (file = (File) xyVar.d) == null) {
                return;
            }
            file.delete();
            xyVar.d = null;
        }
    }

    public final void q(x11 x11Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = x11Var;
        if ((x11Var instanceof r11) && (bitmap = this.A) != null && this.F == null) {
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
            jb9 jb9Var = this.f;
            if (jb9Var != null && (c = jb9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            due dueVar = this.z;
            if (dueVar != null) {
                dueVar.a(false);
            }
            this.z = new due(this.C);
        }
    }
}
