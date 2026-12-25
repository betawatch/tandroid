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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hd8 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public c6c D;
    public boolean E;
    public final so0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public dv8 a;
    public fh8 b;
    public sua c;
    public sua d;
    public fr9 f;
    public final d5b g;
    public RectF h;
    public t31 i;
    public c6c k;
    public c6c l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public tz w;
    public final float[] x;
    public float[] y;
    public c6c z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final xq9 e = new xq9();

    public hd8(d5b d5bVar, Bitmap bitmap, int i, so0 so0Var) {
        this.F = so0Var;
        this.g = d5bVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) d5bVar.a) * ((int) d5bVar.b)) << 2);
        this.x = waf.b(d5bVar.a, d5bVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(d5bVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(d5bVar.b);
        this.m.putFloat(d5bVar.a);
        this.m.putFloat(d5bVar.b);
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
        c6c c6cVar = this.k;
        if (c6cVar != null) {
            c6cVar.a(z);
        }
        c6c c6cVar2 = this.D;
        if (c6cVar2 != null) {
            c6cVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (c6c c6cVar3 : hashMap.values()) {
            if (c6cVar3 != null) {
                c6cVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        c6c c6cVar4 = this.z;
        if (c6cVar4 != null) {
            c6cVar4.a(true);
        }
        c6c c6cVar5 = this.l;
        if (c6cVar5 != null) {
            c6cVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (nua nuaVar : map.values()) {
                if (nuaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    nuaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        aqf.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            d5b d5bVar = this.g;
            GLES20.glViewport(0, 0, (int) d5bVar.a, (int) d5bVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        dv8 dv8Var = this.a;
        if (dv8Var != null) {
            dv8Var.k2();
        }
        xq9 xq9Var = this.e;
        xq9Var.h = 0;
        xq9Var.g = 0.0d;
        ByteBuffer byteBuffer = xq9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(fh8 fh8Var, int i, boolean z, i26 i26Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new rq3(this, fh8Var, i, z, i26Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tz d(fh8 fh8Var, int i, RectF rectF) {
        tz m;
        dv8 dv8Var;
        Object obj;
        boolean z;
        t31 t31Var = this.i;
        if (fh8Var != null) {
            t31Var = fh8Var.e;
        }
        t31 t31Var2 = t31Var;
        if (this.F == null || !(((z = t31Var2 instanceof n31)) || (t31Var2 instanceof p31))) {
            m = m(rectF, false);
        } else {
            boolean z2 = this.E;
            if (rectF == null || !rectF.setIntersect(rectF, f())) {
                m = null;
            } else {
                ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, false, false).c;
                Object obj2 = this.a.b;
                tz tzVar = new tz(byteBuffer, 0, rectF);
                ByteBuffer byteBuffer2 = (ByteBuffer) h(rectF, true, true, false).c;
                Object obj3 = this.a.b;
                ((fr9) this.a.b).b.b(UUID.randomUUID(), new fp7((Object) this, (Object) tzVar, (Object) new tz(byteBuffer2, 1, rectF), z2, (byte) 6));
                m = tzVar;
            }
            this.E = z;
        }
        this.s++;
        int i2 = (this.F == null || !((t31Var2 instanceof n31) || (t31Var2 instanceof p31))) ? 1 : 2;
        for (int i3 = 0; i3 < i2; i3++) {
            GLES20.glBindFramebuffer(36160, i());
            int j = j();
            if (this.F != null && (((t31Var2 instanceof n31) && i3 == 0) || ((t31Var2 instanceof p31) && i3 == 1))) {
                c6c c6cVar = this.D;
                j = c6cVar != null ? c6cVar.c() : 0;
            }
            if (i3 == 1 && (t31Var2 instanceof n31)) {
                t31Var2 = new p31();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            d5b d5bVar = this.g;
            GLES20.glViewport(0, 0, (int) d5bVar.a, (int) d5bVar.b);
            nua nuaVar = (nua) this.r.get(t31Var2.h(1));
            if (nuaVar == null) {
                return null;
            }
            GLES20.glUseProgram(nuaVar.a);
            GLES20.glUniformMatrix4fv(nuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(nuaVar.d("texture"), 0);
            GLES20.glUniform1i(nuaVar.d("mask"), 1);
            nua.a(nuaVar.d("color"), mr2.p(i, (int) (t31Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (t31Var2 instanceof n31) {
                GLES20.glUniform1i(nuaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                so0 so0Var = this.F;
                if (so0Var != null) {
                    obj = so0Var.h;
                    xo0 xo0Var = so0Var.m;
                    GLES20.glBindTexture(3553, xo0Var != null ? xo0Var.s[2] : -1);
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
        if (this.s <= 0 && (dv8Var = this.a) != null) {
            dv8Var.k2();
        }
        this.s--;
        xq9 xq9Var = this.e;
        xq9Var.h = 0;
        xq9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = xq9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final tz e(sua suaVar, int i, RectF rectF) {
        t31 t31Var = suaVar.a;
        if (t31Var == null) {
            t31Var = this.i;
        }
        tz m = m(rectF, this.F != null && (t31Var instanceof n31));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        d5b d5bVar = this.g;
        GLES20.glViewport(0, 0, (int) d5bVar.a, (int) d5bVar.b);
        nua nuaVar = (nua) this.r.get(t31Var.h(1));
        if (nuaVar == null) {
            return null;
        }
        GLES20.glUseProgram(nuaVar.a);
        GLES20.glUniformMatrix4fv(nuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(nuaVar.d("texture"), 0);
        GLES20.glUniform1i(nuaVar.d("mask"), 1);
        nua.a(nuaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((t31Var instanceof n31) && this.z != null) {
            GLES20.glUniform1i(nuaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (t31Var instanceof s31) {
            GLES20.glUniform1i(nuaVar.d(TeXSymbolParser.TYPE_ATTR), suaVar.a.n());
            GLES20.glUniform2f(nuaVar.d("resolution"), d5bVar.a, d5bVar.b);
            GLES20.glUniform2f(nuaVar.d("center"), suaVar.b, suaVar.c);
            GLES20.glUniform2f(nuaVar.d("radius"), suaVar.d, suaVar.e);
            GLES20.glUniform1f(nuaVar.d("thickness"), suaVar.f);
            GLES20.glUniform1f(nuaVar.d("rounding"), suaVar.g);
            GLES20.glUniform2f(nuaVar.d("middle"), suaVar.i, suaVar.j);
            GLES20.glUniform1f(nuaVar.d("rotation"), suaVar.h);
            GLES20.glUniform1i(nuaVar.d("fill"), suaVar.l ? 1 : 0);
            GLES20.glUniform1f(nuaVar.d("arrowTriangleLength"), suaVar.k);
            GLES20.glUniform1i(nuaVar.d("composite"), 1);
            GLES20.glUniform1i(nuaVar.d("clear"), 0);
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
        dv8 dv8Var = this.a;
        if (dv8Var != null && this.s <= 0) {
            dv8Var.k2();
        }
        this.s--;
        xq9 xq9Var = this.e;
        xq9Var.h = 0;
        xq9Var.g = 0.0d;
        ByteBuffer byteBuffer = xq9Var.j;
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
        d5b d5bVar = this.g;
        return new RectF(0.0f, 0.0f, d5bVar.a, d5bVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = c6c.b(this.g);
        this.p = b;
        return b;
    }

    public final yi4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        c6c c6cVar;
        yi4 yi4Var;
        nua nuaVar;
        c6c c6cVar2;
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
        d5b d5bVar = this.g;
        GLES20.glViewport(0, 0, (int) d5bVar.a, (int) d5bVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            nua nuaVar2 = (nua) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (nuaVar2 != null) {
                GLES20.glUseProgram(nuaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = waf.c(this.x, waf.a(matrix));
                GLES20.glUniformMatrix4fv(nuaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(nuaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (c6cVar = this.D) == null) ? j() : c6cVar.c());
                } else {
                    GLES20.glUniform1i(nuaVar2.d("texture"), 1);
                    GLES20.glUniform1i(nuaVar2.d("mask"), 0);
                    GLES20.glUniform1f(nuaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (c6cVar2 = this.D) == null) ? j() : c6cVar2.c());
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
                if (z3 && !z2 && (nuaVar = (nua) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(nuaVar.a);
                    GLES20.glUniformMatrix4fv(nuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(nuaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(nuaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(nuaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    xo0 xo0Var = this.F.m;
                    GLES20.glBindTexture(3553, xo0Var != null ? xo0Var.s[2] : -1);
                    GLES20.glUniform1f(nuaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(nuaVar.d("mask"), 2);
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
                    yi4Var = new yi4(obj, this.u, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    yi4Var = new yi4(createBitmap, obj, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return yi4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            aqf.a();
        }
        return this.o;
    }

    public final int j() {
        c6c c6cVar = this.k;
        if (c6cVar != null) {
            return c6cVar.c();
        }
        return 0;
    }

    public final void k(sua suaVar) {
        if (suaVar == null) {
            return;
        }
        this.f.f(new dd8(this, suaVar, (byte) 0));
    }

    public final void l(fh8 fh8Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        ww8[] ww8VarArr;
        double d2;
        double d3;
        float atan2;
        ww8 ww8Var;
        float f;
        double d4;
        boolean z3;
        ww8 ww8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = fh8Var;
        if (fh8Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            aqf.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                d5b d5bVar = this.g;
                GLES20.glViewport(0, 0, (int) d5bVar.a, (int) d5bVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                t31 t31Var = fh8Var.e;
                int i3 = 2;
                nua nuaVar = (nua) map.get(t31Var.h(2));
                if (nuaVar == null) {
                    return;
                }
                GLES20.glUseProgram(nuaVar.a);
                c6c c6cVar = (c6c) this.j.get(Integer.valueOf(t31Var.k()));
                if (c6cVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    c6cVar = new c6c(BitmapFactory.decodeResource(a.b.getResources(), t31Var.k(), options));
                    this.j.put(Integer.valueOf(t31Var.k()), c6cVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, c6cVar.c());
                GLES20.glUniformMatrix4fv(nuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(nuaVar.d("texture"), 0);
                xq9 xq9Var = this.e;
                if (z2) {
                    xq9Var.f = 1.0f;
                } else {
                    xq9Var.f = this.f.getScaleX();
                }
                xq9 xq9Var2 = this.e;
                xq9Var2.a = fh8Var.d;
                xq9Var2.b = fh8Var.e.j();
                xq9Var2.c = z2 ? 1.0f : fh8Var.e.a();
                fh8Var.e.getClass();
                xq9Var2.d = 0.0f;
                xq9Var2.e = fh8Var.e.g();
                Vector vector = fh8Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = fh8Var.b;
                    if (size == 1) {
                        ww8[] ww8VarArr2 = new ww8[vector2.size()];
                        vector2.toArray(ww8VarArr2);
                        ww8 ww8Var3 = ww8VarArr2[0];
                        float f6 = ((xq9Var2.a * xq9Var2.e) * 1.0f) / xq9Var2.f;
                        ww8Var3.getClass();
                        PointF pointF = new PointF((float) ww8Var3.a, (float) ww8Var3.b);
                        float f7 = Math.abs(xq9Var2.d) > 0.0f ? xq9Var2.d : 0.0f;
                        float f8 = xq9Var2.c;
                        xq9Var2.c();
                        xq9Var2.b(1);
                        xq9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        ww8[] ww8VarArr3 = new ww8[size2];
                        vector2.toArray(ww8VarArr3);
                        xq9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            ww8 ww8Var4 = ww8VarArr3[i4];
                            int i5 = i4 + 1;
                            ww8 ww8Var5 = ww8VarArr3[i5];
                            double a = ww8Var4.a(ww8Var5);
                            int i6 = size2;
                            double d6 = ww8Var5.a - ww8Var4.a;
                            int i7 = i3;
                            double d7 = ww8Var5.b - ww8Var4.b;
                            double d8 = ww8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - ww8Var4.c;
                            ww8 ww8Var6 = new ww8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(xq9Var2.d) > f9) {
                                ww8[] ww8VarArr4 = ww8VarArr3;
                                atan2 = xq9Var2.d;
                                ww8VarArr = ww8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                ww8VarArr = ww8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((xq9Var2.a * d3) * xq9Var2.e) * 1.0d) / xq9Var2.f);
                            double max = Math.max(1.0f, xq9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                ww8Var = new ww8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                ww8Var = ww8Var6;
                            }
                            float min = Math.min(1.0f, xq9Var2.c * 1.15f);
                            boolean z4 = ww8Var4.d;
                            boolean z5 = ww8Var5.d;
                            ww8[] ww8VarArr5 = ww8VarArr;
                            int ceil = (int) Math.ceil((a - xq9Var2.g) / max);
                            int i8 = xq9Var2.h;
                            xq9Var2.b(ceil);
                            ByteBuffer byteBuffer = xq9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < xq9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = xq9Var2.g;
                            ww8 ww8Var7 = new ww8(ww8Var4.a + (ww8Var.a * d12), ww8Var4.b + (ww8Var.b * d12), ww8Var4.c + (ww8Var.c * d12));
                            double d13 = d12;
                            ww8 ww8Var8 = ww8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    ww8Var2 = ww8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                ww8Var2 = ww8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                ww8 ww8Var9 = ww8Var8;
                                boolean a2 = xq9Var2.a(new PointF((float) ww8Var8.a, (float) ww8Var8.b), f2, f3, z4 ? min : xq9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                ww8 ww8Var10 = new ww8(ww8Var9.a + (ww8Var.a * max), ww8Var9.b + (ww8Var.b * max), ww8Var9.c + (ww8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                ww8Var8 = ww8Var10;
                                ww8Var5 = ww8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                xq9Var2.b(1);
                                xq9Var2.a(new PointF((float) ww8Var2.a, (float) ww8Var2.b), f2, f3, min, -1);
                            }
                            xq9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            ww8VarArr3 = ww8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    fh8Var.a = xq9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = xq9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = xq9Var2.j;
                        if (byteBuffer2 != null && xq9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = xq9Var2.j.getFloat();
                            float f13 = xq9Var2.j.getFloat();
                            float f14 = xq9Var2.j.getFloat();
                            float f15 = xq9Var2.j.getFloat();
                            float f16 = xq9Var2.j.getFloat();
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
            dv8 dv8Var = this.a;
            if (dv8Var != null) {
                dv8Var.k2();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final tz m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, z, false).c;
        Object obj = this.a.b;
        tz tzVar = new tz(byteBuffer, z ? 1 : 0, rectF);
        ((fr9) this.a.b).b.b(UUID.randomUUID(), new fd8(this, tzVar, (byte) 1));
        return tzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, fh8 fh8Var, float f) {
        Object obj;
        if (fh8Var != null) {
            t31 t31Var = fh8Var.e;
            if (t31Var == null) {
                t31Var = this.i;
            }
            boolean z = this.G && ((t31Var instanceof r31) || (t31Var instanceof p31));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(t31Var.h(0));
            sb.append(z ? "_masking" : "");
            nua nuaVar = (nua) map.get(sb.toString());
            if (nuaVar == null) {
                return;
            }
            GLES20.glUseProgram(nuaVar.a);
            GLES20.glUniformMatrix4fv(nuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(nuaVar.d("texture"), 0);
            GLES20.glUniform1i(nuaVar.d("mask"), 1);
            nua.a(nuaVar.d("color"), mr2.p(fh8Var.c, (int) (t31Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(nuaVar.d("otexture"), 2);
                GLES20.glUniform1f(nuaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (t31Var instanceof n31) {
                GLES20.glUniform1i(nuaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                so0 so0Var = this.F;
                if (so0Var != null) {
                    obj = so0Var.h;
                    xo0 xo0Var = so0Var.m;
                    GLES20.glBindTexture(3553, xo0Var != null ? xo0Var.s[2] : -1);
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
                    aqf.a();
                }
                c6c c6cVar = this.z;
                if (c6cVar != null) {
                    GLES20.glBindTexture(3553, c6cVar.c());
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
            aqf.a();
        }
    }

    public final void o(int i, int i2, sua suaVar, float f) {
        nua nuaVar;
        if (suaVar != null) {
            t31 t31Var = this.i;
            s31 s31Var = suaVar.a;
            if (s31Var != null && i == this.q) {
                t31Var = s31Var;
            }
            if (t31Var == null || this.f == null || (nuaVar = (nua) this.r.get(t31Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(nuaVar.a);
            GLES20.glUniformMatrix4fv(nuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(nuaVar.d("texture"), 0);
            GLES20.glUniform1i(nuaVar.d("mask"), 1);
            nua.a(nuaVar.d("color"), mr2.p(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (t31Var instanceof s31) {
                GLES20.glUniform1i(nuaVar.d(TeXSymbolParser.TYPE_ATTR), ((s31) t31Var).n());
                int d = nuaVar.d("resolution");
                d5b d5bVar = this.g;
                GLES20.glUniform2f(d, d5bVar.a, d5bVar.b);
                GLES20.glUniform2f(nuaVar.d("center"), suaVar.b, suaVar.c);
                GLES20.glUniform2f(nuaVar.d("radius"), suaVar.d, suaVar.e);
                GLES20.glUniform1f(nuaVar.d("thickness"), suaVar.f);
                GLES20.glUniform1f(nuaVar.d("rounding"), suaVar.g);
                GLES20.glUniform2f(nuaVar.d("middle"), suaVar.i, suaVar.j);
                GLES20.glUniform1f(nuaVar.d("rotation"), suaVar.h);
                GLES20.glUniform1i(nuaVar.d("fill"), suaVar.l ? 1 : 0);
                GLES20.glUniform1f(nuaVar.d("arrowTriangleLength"), suaVar.k);
                GLES20.glUniform1i(nuaVar.d("composite"), 0);
                GLES20.glUniform1i(nuaVar.d("clear"), suaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            aqf.a();
        }
    }

    public final void p(tz tzVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        dv8 dv8Var;
        c6c c6cVar;
        if (tzVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) tzVar.d);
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
                rk4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (tzVar.b && (c6cVar = this.D) != null) {
                j = c6cVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) tzVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) tzVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (dv8Var = this.a) != null) {
                dv8Var.k2();
            }
            if (!z || (file = (File) tzVar.d) == null) {
                return;
            }
            file.delete();
            tzVar.d = null;
        }
    }

    public final void q(t31 t31Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = t31Var;
        if ((t31Var instanceof n31) && (bitmap = this.A) != null && this.F == null) {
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
            fr9 fr9Var = this.f;
            if (fr9Var != null && (c = fr9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            c6c c6cVar = this.z;
            if (c6cVar != null) {
                c6cVar.a(false);
            }
            this.z = new c6c(this.C);
        }
    }
}
