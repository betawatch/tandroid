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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cd8 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public epd D;
    public boolean E;
    public final po0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public d79 a;
    public ah8 b;
    public kua c;
    public kua d;
    public ar9 f;
    public final w4b g;
    public RectF h;
    public o31 i;
    public epd k;
    public epd l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public rz w;
    public final float[] x;
    public float[] y;
    public epd z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final sq9 e = new sq9();

    public cd8(w4b w4bVar, Bitmap bitmap, int i, po0 po0Var) {
        this.F = po0Var;
        this.g = w4bVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) w4bVar.a) * ((int) w4bVar.b)) << 2);
        this.x = xtg.b(w4bVar.a, w4bVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(w4bVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(w4bVar.b);
        this.m.putFloat(w4bVar.a);
        this.m.putFloat(w4bVar.b);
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
        epd epdVar = this.k;
        if (epdVar != null) {
            epdVar.a(z);
        }
        epd epdVar2 = this.D;
        if (epdVar2 != null) {
            epdVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (epd epdVar3 : hashMap.values()) {
            if (epdVar3 != null) {
                epdVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        epd epdVar4 = this.z;
        if (epdVar4 != null) {
            epdVar4.a(true);
        }
        epd epdVar5 = this.l;
        if (epdVar5 != null) {
            epdVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (fua fuaVar : map.values()) {
                if (fuaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    fuaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        g9h.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            w4b w4bVar = this.g;
            GLES20.glViewport(0, 0, (int) w4bVar.a, (int) w4bVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        d79 d79Var = this.a;
        if (d79Var != null) {
            d79Var.n2();
        }
        sq9 sq9Var = this.e;
        sq9Var.h = 0;
        sq9Var.g = 0.0d;
        ByteBuffer byteBuffer = sq9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(ah8 ah8Var, int i, boolean z, c26 c26Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new lq3(this, ah8Var, i, z, c26Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rz d(ah8 ah8Var, int i, RectF rectF) {
        rz m;
        d79 d79Var;
        Object obj;
        boolean z;
        o31 o31Var = this.i;
        if (ah8Var != null) {
            o31Var = ah8Var.e;
        }
        o31 o31Var2 = o31Var;
        if (this.F == null || !(((z = o31Var2 instanceof i31)) || (o31Var2 instanceof k31))) {
            m = m(rectF, false);
        } else {
            boolean z2 = this.E;
            if (rectF == null || !rectF.setIntersect(rectF, f())) {
                m = null;
            } else {
                ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, false, false).c;
                Object obj2 = this.a.b;
                rz rzVar = new rz(byteBuffer, 0, rectF);
                ByteBuffer byteBuffer2 = (ByteBuffer) h(rectF, true, true, false).c;
                Object obj3 = this.a.b;
                ((ar9) this.a.b).b.b(UUID.randomUUID(), new zo7((Object) this, (Object) rzVar, (Object) new rz(byteBuffer2, 1, rectF), z2, (byte) 6));
                m = rzVar;
            }
            this.E = z;
        }
        this.s++;
        int i2 = (this.F == null || !((o31Var2 instanceof i31) || (o31Var2 instanceof k31))) ? 1 : 2;
        for (int i3 = 0; i3 < i2; i3++) {
            GLES20.glBindFramebuffer(36160, i());
            int j = j();
            if (this.F != null && (((o31Var2 instanceof i31) && i3 == 0) || ((o31Var2 instanceof k31) && i3 == 1))) {
                epd epdVar = this.D;
                j = epdVar != null ? epdVar.c() : 0;
            }
            if (i3 == 1 && (o31Var2 instanceof i31)) {
                o31Var2 = new k31();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            w4b w4bVar = this.g;
            GLES20.glViewport(0, 0, (int) w4bVar.a, (int) w4bVar.b);
            fua fuaVar = (fua) this.r.get(o31Var2.h(1));
            if (fuaVar == null) {
                return null;
            }
            GLES20.glUseProgram(fuaVar.a);
            GLES20.glUniformMatrix4fv(fuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(fuaVar.d("texture"), 0);
            GLES20.glUniform1i(fuaVar.d("mask"), 1);
            fua.a(fuaVar.d("color"), fr2.p(i, (int) (o31Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (o31Var2 instanceof i31) {
                GLES20.glUniform1i(fuaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                po0 po0Var = this.F;
                if (po0Var != null) {
                    obj = po0Var.h;
                    uo0 uo0Var = po0Var.m;
                    GLES20.glBindTexture(3553, uo0Var != null ? uo0Var.s[2] : -1);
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
        if (this.s <= 0 && (d79Var = this.a) != null) {
            d79Var.n2();
        }
        this.s--;
        sq9 sq9Var = this.e;
        sq9Var.h = 0;
        sq9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = sq9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final rz e(kua kuaVar, int i, RectF rectF) {
        o31 o31Var = kuaVar.a;
        if (o31Var == null) {
            o31Var = this.i;
        }
        rz m = m(rectF, this.F != null && (o31Var instanceof i31));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        w4b w4bVar = this.g;
        GLES20.glViewport(0, 0, (int) w4bVar.a, (int) w4bVar.b);
        fua fuaVar = (fua) this.r.get(o31Var.h(1));
        if (fuaVar == null) {
            return null;
        }
        GLES20.glUseProgram(fuaVar.a);
        GLES20.glUniformMatrix4fv(fuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(fuaVar.d("texture"), 0);
        GLES20.glUniform1i(fuaVar.d("mask"), 1);
        fua.a(fuaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((o31Var instanceof i31) && this.z != null) {
            GLES20.glUniform1i(fuaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (o31Var instanceof n31) {
            GLES20.glUniform1i(fuaVar.d(TeXSymbolParser.TYPE_ATTR), kuaVar.a.n());
            GLES20.glUniform2f(fuaVar.d("resolution"), w4bVar.a, w4bVar.b);
            GLES20.glUniform2f(fuaVar.d("center"), kuaVar.b, kuaVar.c);
            GLES20.glUniform2f(fuaVar.d("radius"), kuaVar.d, kuaVar.e);
            GLES20.glUniform1f(fuaVar.d("thickness"), kuaVar.f);
            GLES20.glUniform1f(fuaVar.d("rounding"), kuaVar.g);
            GLES20.glUniform2f(fuaVar.d("middle"), kuaVar.i, kuaVar.j);
            GLES20.glUniform1f(fuaVar.d("rotation"), kuaVar.h);
            GLES20.glUniform1i(fuaVar.d("fill"), kuaVar.l ? 1 : 0);
            GLES20.glUniform1f(fuaVar.d("arrowTriangleLength"), kuaVar.k);
            GLES20.glUniform1i(fuaVar.d("composite"), 1);
            GLES20.glUniform1i(fuaVar.d("clear"), 0);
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
        d79 d79Var = this.a;
        if (d79Var != null && this.s <= 0) {
            d79Var.n2();
        }
        this.s--;
        sq9 sq9Var = this.e;
        sq9Var.h = 0;
        sq9Var.g = 0.0d;
        ByteBuffer byteBuffer = sq9Var.j;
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
        w4b w4bVar = this.g;
        return new RectF(0.0f, 0.0f, w4bVar.a, w4bVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = epd.b(this.g);
        this.p = b;
        return b;
    }

    public final si4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        epd epdVar;
        si4 si4Var;
        fua fuaVar;
        epd epdVar2;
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
        w4b w4bVar = this.g;
        GLES20.glViewport(0, 0, (int) w4bVar.a, (int) w4bVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            fua fuaVar2 = (fua) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (fuaVar2 != null) {
                GLES20.glUseProgram(fuaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = xtg.c(this.x, xtg.a(matrix));
                GLES20.glUniformMatrix4fv(fuaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(fuaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (epdVar = this.D) == null) ? j() : epdVar.c());
                } else {
                    GLES20.glUniform1i(fuaVar2.d("texture"), 1);
                    GLES20.glUniform1i(fuaVar2.d("mask"), 0);
                    GLES20.glUniform1f(fuaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (epdVar2 = this.D) == null) ? j() : epdVar2.c());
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
                if (z3 && !z2 && (fuaVar = (fua) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(fuaVar.a);
                    GLES20.glUniformMatrix4fv(fuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(fuaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(fuaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(fuaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    uo0 uo0Var = this.F.m;
                    GLES20.glBindTexture(3553, uo0Var != null ? uo0Var.s[2] : -1);
                    GLES20.glUniform1f(fuaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(fuaVar.d("mask"), 2);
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
                byte b = 17;
                if (z) {
                    si4Var = new si4(obj, this.u, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    si4Var = new si4(createBitmap, obj, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return si4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            g9h.a();
        }
        return this.o;
    }

    public final int j() {
        epd epdVar = this.k;
        if (epdVar != null) {
            return epdVar.c();
        }
        return 0;
    }

    public final void k(kua kuaVar) {
        if (kuaVar == null) {
            return;
        }
        this.f.f(new yc8(this, kuaVar, (byte) 0));
    }

    public final void l(ah8 ah8Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        rw8[] rw8VarArr;
        double d2;
        double d3;
        float atan2;
        rw8 rw8Var;
        float f;
        double d4;
        boolean z3;
        rw8 rw8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = ah8Var;
        if (ah8Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            g9h.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                w4b w4bVar = this.g;
                GLES20.glViewport(0, 0, (int) w4bVar.a, (int) w4bVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                o31 o31Var = ah8Var.e;
                int i3 = 2;
                fua fuaVar = (fua) map.get(o31Var.h(2));
                if (fuaVar == null) {
                    return;
                }
                GLES20.glUseProgram(fuaVar.a);
                epd epdVar = (epd) this.j.get(Integer.valueOf(o31Var.k()));
                if (epdVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    epdVar = new epd(BitmapFactory.decodeResource(a.b.getResources(), o31Var.k(), options));
                    this.j.put(Integer.valueOf(o31Var.k()), epdVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, epdVar.c());
                GLES20.glUniformMatrix4fv(fuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(fuaVar.d("texture"), 0);
                sq9 sq9Var = this.e;
                if (z2) {
                    sq9Var.f = 1.0f;
                } else {
                    sq9Var.f = this.f.getScaleX();
                }
                sq9 sq9Var2 = this.e;
                sq9Var2.a = ah8Var.d;
                sq9Var2.b = ah8Var.e.j();
                sq9Var2.c = z2 ? 1.0f : ah8Var.e.a();
                ah8Var.e.getClass();
                sq9Var2.d = 0.0f;
                sq9Var2.e = ah8Var.e.g();
                Vector vector = ah8Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = ah8Var.b;
                    if (size == 1) {
                        rw8[] rw8VarArr2 = new rw8[vector2.size()];
                        vector2.toArray(rw8VarArr2);
                        rw8 rw8Var3 = rw8VarArr2[0];
                        float f6 = ((sq9Var2.a * sq9Var2.e) * 1.0f) / sq9Var2.f;
                        rw8Var3.getClass();
                        PointF pointF = new PointF((float) rw8Var3.a, (float) rw8Var3.b);
                        float f7 = Math.abs(sq9Var2.d) > 0.0f ? sq9Var2.d : 0.0f;
                        float f8 = sq9Var2.c;
                        sq9Var2.c();
                        sq9Var2.b(1);
                        sq9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        rw8[] rw8VarArr3 = new rw8[size2];
                        vector2.toArray(rw8VarArr3);
                        sq9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            rw8 rw8Var4 = rw8VarArr3[i4];
                            int i5 = i4 + 1;
                            rw8 rw8Var5 = rw8VarArr3[i5];
                            double a = rw8Var4.a(rw8Var5);
                            int i6 = size2;
                            double d6 = rw8Var5.a - rw8Var4.a;
                            int i7 = i3;
                            double d7 = rw8Var5.b - rw8Var4.b;
                            double d8 = rw8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - rw8Var4.c;
                            rw8 rw8Var6 = new rw8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(sq9Var2.d) > f9) {
                                rw8[] rw8VarArr4 = rw8VarArr3;
                                atan2 = sq9Var2.d;
                                rw8VarArr = rw8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                rw8VarArr = rw8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((sq9Var2.a * d3) * sq9Var2.e) * 1.0d) / sq9Var2.f);
                            double max = Math.max(1.0f, sq9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                rw8Var = new rw8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                rw8Var = rw8Var6;
                            }
                            float min = Math.min(1.0f, sq9Var2.c * 1.15f);
                            boolean z4 = rw8Var4.d;
                            boolean z5 = rw8Var5.d;
                            rw8[] rw8VarArr5 = rw8VarArr;
                            int ceil = (int) Math.ceil((a - sq9Var2.g) / max);
                            int i8 = sq9Var2.h;
                            sq9Var2.b(ceil);
                            ByteBuffer byteBuffer = sq9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < sq9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = sq9Var2.g;
                            rw8 rw8Var7 = new rw8(rw8Var4.a + (rw8Var.a * d12), rw8Var4.b + (rw8Var.b * d12), rw8Var4.c + (rw8Var.c * d12));
                            double d13 = d12;
                            rw8 rw8Var8 = rw8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    rw8Var2 = rw8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                rw8Var2 = rw8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                rw8 rw8Var9 = rw8Var8;
                                boolean a2 = sq9Var2.a(new PointF((float) rw8Var8.a, (float) rw8Var8.b), f2, f3, z4 ? min : sq9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                rw8 rw8Var10 = new rw8(rw8Var9.a + (rw8Var.a * max), rw8Var9.b + (rw8Var.b * max), rw8Var9.c + (rw8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                rw8Var8 = rw8Var10;
                                rw8Var5 = rw8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                sq9Var2.b(1);
                                sq9Var2.a(new PointF((float) rw8Var2.a, (float) rw8Var2.b), f2, f3, min, -1);
                            }
                            sq9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            rw8VarArr3 = rw8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    ah8Var.a = sq9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = sq9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = sq9Var2.j;
                        if (byteBuffer2 != null && sq9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = sq9Var2.j.getFloat();
                            float f13 = sq9Var2.j.getFloat();
                            float f14 = sq9Var2.j.getFloat();
                            float f15 = sq9Var2.j.getFloat();
                            float f16 = sq9Var2.j.getFloat();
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
            d79 d79Var = this.a;
            if (d79Var != null) {
                d79Var.n2();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final rz m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, z, false).c;
        Object obj = this.a.b;
        rz rzVar = new rz(byteBuffer, z ? 1 : 0, rectF);
        ((ar9) this.a.b).b.b(UUID.randomUUID(), new ad8(this, rzVar, (byte) 1));
        return rzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, ah8 ah8Var, float f) {
        Object obj;
        if (ah8Var != null) {
            o31 o31Var = ah8Var.e;
            if (o31Var == null) {
                o31Var = this.i;
            }
            boolean z = this.G && ((o31Var instanceof m31) || (o31Var instanceof k31));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(o31Var.h(0));
            sb.append(z ? "_masking" : "");
            fua fuaVar = (fua) map.get(sb.toString());
            if (fuaVar == null) {
                return;
            }
            GLES20.glUseProgram(fuaVar.a);
            GLES20.glUniformMatrix4fv(fuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(fuaVar.d("texture"), 0);
            GLES20.glUniform1i(fuaVar.d("mask"), 1);
            fua.a(fuaVar.d("color"), fr2.p(ah8Var.c, (int) (o31Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(fuaVar.d("otexture"), 2);
                GLES20.glUniform1f(fuaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (o31Var instanceof i31) {
                GLES20.glUniform1i(fuaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                po0 po0Var = this.F;
                if (po0Var != null) {
                    obj = po0Var.h;
                    uo0 uo0Var = po0Var.m;
                    GLES20.glBindTexture(3553, uo0Var != null ? uo0Var.s[2] : -1);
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
                    g9h.a();
                }
                epd epdVar = this.z;
                if (epdVar != null) {
                    GLES20.glBindTexture(3553, epdVar.c());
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
            g9h.a();
        }
    }

    public final void o(int i, int i2, kua kuaVar, float f) {
        fua fuaVar;
        if (kuaVar != null) {
            o31 o31Var = this.i;
            n31 n31Var = kuaVar.a;
            if (n31Var != null && i == this.q) {
                o31Var = n31Var;
            }
            if (o31Var == null || this.f == null || (fuaVar = (fua) this.r.get(o31Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(fuaVar.a);
            GLES20.glUniformMatrix4fv(fuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(fuaVar.d("texture"), 0);
            GLES20.glUniform1i(fuaVar.d("mask"), 1);
            fua.a(fuaVar.d("color"), fr2.p(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (o31Var instanceof n31) {
                GLES20.glUniform1i(fuaVar.d(TeXSymbolParser.TYPE_ATTR), ((n31) o31Var).n());
                int d = fuaVar.d("resolution");
                w4b w4bVar = this.g;
                GLES20.glUniform2f(d, w4bVar.a, w4bVar.b);
                GLES20.glUniform2f(fuaVar.d("center"), kuaVar.b, kuaVar.c);
                GLES20.glUniform2f(fuaVar.d("radius"), kuaVar.d, kuaVar.e);
                GLES20.glUniform1f(fuaVar.d("thickness"), kuaVar.f);
                GLES20.glUniform1f(fuaVar.d("rounding"), kuaVar.g);
                GLES20.glUniform2f(fuaVar.d("middle"), kuaVar.i, kuaVar.j);
                GLES20.glUniform1f(fuaVar.d("rotation"), kuaVar.h);
                GLES20.glUniform1i(fuaVar.d("fill"), kuaVar.l ? 1 : 0);
                GLES20.glUniform1f(fuaVar.d("arrowTriangleLength"), kuaVar.k);
                GLES20.glUniform1i(fuaVar.d("composite"), 0);
                GLES20.glUniform1i(fuaVar.d("clear"), kuaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            g9h.a();
        }
    }

    public final void p(rz rzVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        d79 d79Var;
        epd epdVar;
        if (rzVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) rzVar.d);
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
                lk4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (rzVar.b && (epdVar = this.D) != null) {
                j = epdVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) rzVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) rzVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (d79Var = this.a) != null) {
                d79Var.n2();
            }
            if (!z || (file = (File) rzVar.d) == null) {
                return;
            }
            file.delete();
            rzVar.d = null;
        }
    }

    public final void q(o31 o31Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = o31Var;
        if ((o31Var instanceof i31) && (bitmap = this.A) != null && this.F == null) {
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
            ar9 ar9Var = this.f;
            if (ar9Var != null && (c = ar9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            epd epdVar = this.z;
            if (epdVar != null) {
                epdVar.a(false);
            }
            this.z = new epd(this.C);
        }
    }
}
