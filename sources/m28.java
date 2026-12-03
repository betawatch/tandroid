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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class m28 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public wsb D;
    public boolean E;
    public final qm0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public yt8 a;
    public j68 b;
    public hia c;
    public hia d;
    public zf9 f;
    public final gsa g;
    public RectF h;
    public t11 i;
    public wsb k;
    public wsb l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public dy w;
    public final float[] x;
    public float[] y;
    public wsb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final rf9 e = new rf9();

    public m28(gsa gsaVar, Bitmap bitmap, int i, qm0 qm0Var) {
        this.F = qm0Var;
        this.g = gsaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) gsaVar.a) * ((int) gsaVar.b)) << 2);
        this.x = fue.b(gsaVar.a, gsaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(gsaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(gsaVar.b);
        this.m.putFloat(gsaVar.a);
        this.m.putFloat(gsaVar.b);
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
        wsb wsbVar = this.k;
        if (wsbVar != null) {
            wsbVar.a(z);
        }
        wsb wsbVar2 = this.D;
        if (wsbVar2 != null) {
            wsbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (wsb wsbVar3 : hashMap.values()) {
            if (wsbVar3 != null) {
                wsbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        wsb wsbVar4 = this.z;
        if (wsbVar4 != null) {
            wsbVar4.a(true);
        }
        wsb wsbVar5 = this.l;
        if (wsbVar5 != null) {
            wsbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (cia ciaVar : map.values()) {
                if (ciaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    ciaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        g9f.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            gsa gsaVar = this.g;
            GLES20.glViewport(0, 0, (int) gsaVar.a, (int) gsaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        yt8 yt8Var = this.a;
        if (yt8Var != null) {
            yt8Var.Z();
        }
        rf9 rf9Var = this.e;
        rf9Var.h = 0;
        rf9Var.g = 0.0d;
        ByteBuffer byteBuffer = rf9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(j68 j68Var, int i, boolean z, st5 st5Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new dm3(this, j68Var, i, z, st5Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dy d(j68 j68Var, int i, RectF rectF) {
        dy m;
        yt8 yt8Var;
        Object obj;
        boolean z;
        t11 t11Var = this.i;
        if (j68Var != null) {
            t11Var = j68Var.e;
        }
        t11 t11Var2 = t11Var;
        if (this.F == null || !(((z = t11Var2 instanceof n11)) || (t11Var2 instanceof p11))) {
            m = m(rectF, false);
        } else {
            boolean z2 = this.E;
            if (rectF == null || !rectF.setIntersect(rectF, f())) {
                m = null;
            } else {
                ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, false, false).c;
                Object obj2 = this.a.b;
                dy dyVar = new dy(byteBuffer, 0, rectF);
                ByteBuffer byteBuffer2 = (ByteBuffer) h(rectF, true, true, false).c;
                Object obj3 = this.a.b;
                ((zf9) this.a.b).b.b(UUID.randomUUID(), new qf7((Object) this, (Object) dyVar, (Object) new dy(byteBuffer2, 1, rectF), z2, (byte) 5));
                m = dyVar;
            }
            this.E = z;
        }
        this.s++;
        int i2 = (this.F == null || !((t11Var2 instanceof n11) || (t11Var2 instanceof p11))) ? 1 : 2;
        for (int i3 = 0; i3 < i2; i3++) {
            GLES20.glBindFramebuffer(36160, i());
            int j = j();
            if (this.F != null && (((t11Var2 instanceof n11) && i3 == 0) || ((t11Var2 instanceof p11) && i3 == 1))) {
                wsb wsbVar = this.D;
                j = wsbVar != null ? wsbVar.c() : 0;
            }
            if (i3 == 1 && (t11Var2 instanceof n11)) {
                t11Var2 = new p11();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            gsa gsaVar = this.g;
            GLES20.glViewport(0, 0, (int) gsaVar.a, (int) gsaVar.b);
            cia ciaVar = (cia) this.r.get(t11Var2.h(1));
            if (ciaVar == null) {
                return null;
            }
            GLES20.glUseProgram(ciaVar.a);
            GLES20.glUniformMatrix4fv(ciaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(ciaVar.d("texture"), 0);
            GLES20.glUniform1i(ciaVar.d("mask"), 1);
            cia.a(ciaVar.d("color"), lo2.o(i, (int) (t11Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (t11Var2 instanceof n11) {
                GLES20.glUniform1i(ciaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                qm0 qm0Var = this.F;
                if (qm0Var != null) {
                    obj = qm0Var.h;
                    vm0 vm0Var = qm0Var.m;
                    GLES20.glBindTexture(3553, vm0Var != null ? vm0Var.s[2] : -1);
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
        if (this.s <= 0 && (yt8Var = this.a) != null) {
            yt8Var.Z();
        }
        this.s--;
        rf9 rf9Var = this.e;
        rf9Var.h = 0;
        rf9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = rf9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final dy e(hia hiaVar, int i, RectF rectF) {
        t11 t11Var = hiaVar.a;
        if (t11Var == null) {
            t11Var = this.i;
        }
        dy m = m(rectF, this.F != null && (t11Var instanceof n11));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        gsa gsaVar = this.g;
        GLES20.glViewport(0, 0, (int) gsaVar.a, (int) gsaVar.b);
        cia ciaVar = (cia) this.r.get(t11Var.h(1));
        if (ciaVar == null) {
            return null;
        }
        GLES20.glUseProgram(ciaVar.a);
        GLES20.glUniformMatrix4fv(ciaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(ciaVar.d("texture"), 0);
        GLES20.glUniform1i(ciaVar.d("mask"), 1);
        cia.a(ciaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((t11Var instanceof n11) && this.z != null) {
            GLES20.glUniform1i(ciaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (t11Var instanceof s11) {
            GLES20.glUniform1i(ciaVar.d(TeXSymbolParser.TYPE_ATTR), hiaVar.a.n());
            GLES20.glUniform2f(ciaVar.d("resolution"), gsaVar.a, gsaVar.b);
            GLES20.glUniform2f(ciaVar.d("center"), hiaVar.b, hiaVar.c);
            GLES20.glUniform2f(ciaVar.d("radius"), hiaVar.d, hiaVar.e);
            GLES20.glUniform1f(ciaVar.d("thickness"), hiaVar.f);
            GLES20.glUniform1f(ciaVar.d("rounding"), hiaVar.g);
            GLES20.glUniform2f(ciaVar.d("middle"), hiaVar.i, hiaVar.j);
            GLES20.glUniform1f(ciaVar.d("rotation"), hiaVar.h);
            GLES20.glUniform1i(ciaVar.d("fill"), hiaVar.l ? 1 : 0);
            GLES20.glUniform1f(ciaVar.d("arrowTriangleLength"), hiaVar.k);
            GLES20.glUniform1i(ciaVar.d("composite"), 1);
            GLES20.glUniform1i(ciaVar.d("clear"), 0);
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
        yt8 yt8Var = this.a;
        if (yt8Var != null && this.s <= 0) {
            yt8Var.Z();
        }
        this.s--;
        rf9 rf9Var = this.e;
        rf9Var.h = 0;
        rf9Var.g = 0.0d;
        ByteBuffer byteBuffer = rf9Var.j;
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
        gsa gsaVar = this.g;
        return new RectF(0.0f, 0.0f, gsaVar.a, gsaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = wsb.b(this.g);
        this.p = b;
        return b;
    }

    public final em4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        wsb wsbVar;
        em4 em4Var;
        cia ciaVar;
        wsb wsbVar2;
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
        gsa gsaVar = this.g;
        GLES20.glViewport(0, 0, (int) gsaVar.a, (int) gsaVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            cia ciaVar2 = (cia) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (ciaVar2 != null) {
                GLES20.glUseProgram(ciaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = fue.c(this.x, fue.a(matrix));
                GLES20.glUniformMatrix4fv(ciaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(ciaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (wsbVar = this.D) == null) ? j() : wsbVar.c());
                } else {
                    GLES20.glUniform1i(ciaVar2.d("texture"), 1);
                    GLES20.glUniform1i(ciaVar2.d("mask"), 0);
                    GLES20.glUniform1f(ciaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (wsbVar2 = this.D) == null) ? j() : wsbVar2.c());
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
                if (z3 && !z2 && (ciaVar = (cia) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(ciaVar.a);
                    GLES20.glUniformMatrix4fv(ciaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(ciaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(ciaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(ciaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    vm0 vm0Var = this.F.m;
                    GLES20.glBindTexture(3553, vm0Var != null ? vm0Var.s[2] : -1);
                    GLES20.glUniform1f(ciaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(ciaVar.d("mask"), 2);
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
                    em4Var = new em4(obj, this.u, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    em4Var = new em4(createBitmap, obj, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return em4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            g9f.a();
        }
        return this.o;
    }

    public final int j() {
        wsb wsbVar = this.k;
        if (wsbVar != null) {
            return wsbVar.c();
        }
        return 0;
    }

    public final void k(hia hiaVar) {
        if (hiaVar == null) {
            return;
        }
        this.f.f(new i28(this, hiaVar, (byte) 0));
    }

    public final void l(j68 j68Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        bm8[] bm8VarArr;
        double d2;
        double d3;
        float atan2;
        bm8 bm8Var;
        float f;
        double d4;
        boolean z3;
        bm8 bm8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = j68Var;
        if (j68Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            g9f.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                gsa gsaVar = this.g;
                GLES20.glViewport(0, 0, (int) gsaVar.a, (int) gsaVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                t11 t11Var = j68Var.e;
                int i3 = 2;
                cia ciaVar = (cia) map.get(t11Var.h(2));
                if (ciaVar == null) {
                    return;
                }
                GLES20.glUseProgram(ciaVar.a);
                wsb wsbVar = (wsb) this.j.get(Integer.valueOf(t11Var.k()));
                if (wsbVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    wsbVar = new wsb(BitmapFactory.decodeResource(a.b.getResources(), t11Var.k(), options));
                    this.j.put(Integer.valueOf(t11Var.k()), wsbVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, wsbVar.c());
                GLES20.glUniformMatrix4fv(ciaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(ciaVar.d("texture"), 0);
                rf9 rf9Var = this.e;
                if (z2) {
                    rf9Var.f = 1.0f;
                } else {
                    rf9Var.f = this.f.getScaleX();
                }
                rf9 rf9Var2 = this.e;
                rf9Var2.a = j68Var.d;
                rf9Var2.b = j68Var.e.j();
                rf9Var2.c = z2 ? 1.0f : j68Var.e.a();
                j68Var.e.getClass();
                rf9Var2.d = 0.0f;
                rf9Var2.e = j68Var.e.g();
                Vector vector = j68Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = j68Var.b;
                    if (size == 1) {
                        bm8[] bm8VarArr2 = new bm8[vector2.size()];
                        vector2.toArray(bm8VarArr2);
                        bm8 bm8Var3 = bm8VarArr2[0];
                        float f6 = ((rf9Var2.a * rf9Var2.e) * 1.0f) / rf9Var2.f;
                        bm8Var3.getClass();
                        PointF pointF = new PointF((float) bm8Var3.a, (float) bm8Var3.b);
                        float f7 = Math.abs(rf9Var2.d) > 0.0f ? rf9Var2.d : 0.0f;
                        float f8 = rf9Var2.c;
                        rf9Var2.c();
                        rf9Var2.b(1);
                        rf9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        bm8[] bm8VarArr3 = new bm8[size2];
                        vector2.toArray(bm8VarArr3);
                        rf9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            bm8 bm8Var4 = bm8VarArr3[i4];
                            int i5 = i4 + 1;
                            bm8 bm8Var5 = bm8VarArr3[i5];
                            double a = bm8Var4.a(bm8Var5);
                            int i6 = size2;
                            double d6 = bm8Var5.a - bm8Var4.a;
                            int i7 = i3;
                            double d7 = bm8Var5.b - bm8Var4.b;
                            double d8 = bm8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - bm8Var4.c;
                            bm8 bm8Var6 = new bm8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(rf9Var2.d) > f9) {
                                bm8[] bm8VarArr4 = bm8VarArr3;
                                atan2 = rf9Var2.d;
                                bm8VarArr = bm8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                bm8VarArr = bm8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((rf9Var2.a * d3) * rf9Var2.e) * 1.0d) / rf9Var2.f);
                            double max = Math.max(1.0f, rf9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                bm8Var = new bm8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                bm8Var = bm8Var6;
                            }
                            float min = Math.min(1.0f, rf9Var2.c * 1.15f);
                            boolean z4 = bm8Var4.d;
                            boolean z5 = bm8Var5.d;
                            bm8[] bm8VarArr5 = bm8VarArr;
                            int ceil = (int) Math.ceil((a - rf9Var2.g) / max);
                            int i8 = rf9Var2.h;
                            rf9Var2.b(ceil);
                            ByteBuffer byteBuffer = rf9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < rf9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = rf9Var2.g;
                            bm8 bm8Var7 = new bm8(bm8Var4.a + (bm8Var.a * d12), bm8Var4.b + (bm8Var.b * d12), bm8Var4.c + (bm8Var.c * d12));
                            double d13 = d12;
                            bm8 bm8Var8 = bm8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    bm8Var2 = bm8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                bm8Var2 = bm8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                bm8 bm8Var9 = bm8Var8;
                                boolean a2 = rf9Var2.a(new PointF((float) bm8Var8.a, (float) bm8Var8.b), f2, f3, z4 ? min : rf9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                bm8 bm8Var10 = new bm8(bm8Var9.a + (bm8Var.a * max), bm8Var9.b + (bm8Var.b * max), bm8Var9.c + (bm8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                bm8Var8 = bm8Var10;
                                bm8Var5 = bm8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                rf9Var2.b(1);
                                rf9Var2.a(new PointF((float) bm8Var2.a, (float) bm8Var2.b), f2, f3, min, -1);
                            }
                            rf9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            bm8VarArr3 = bm8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    j68Var.a = rf9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = rf9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = rf9Var2.j;
                        if (byteBuffer2 != null && rf9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = rf9Var2.j.getFloat();
                            float f13 = rf9Var2.j.getFloat();
                            float f14 = rf9Var2.j.getFloat();
                            float f15 = rf9Var2.j.getFloat();
                            float f16 = rf9Var2.j.getFloat();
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
            yt8 yt8Var = this.a;
            if (yt8Var != null) {
                yt8Var.Z();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final dy m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, z, false).c;
        Object obj = this.a.b;
        dy dyVar = new dy(byteBuffer, z ? 1 : 0, rectF);
        ((zf9) this.a.b).b.b(UUID.randomUUID(), new k28(this, dyVar, (byte) 1));
        return dyVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, j68 j68Var, float f) {
        Object obj;
        if (j68Var != null) {
            t11 t11Var = j68Var.e;
            if (t11Var == null) {
                t11Var = this.i;
            }
            boolean z = this.G && ((t11Var instanceof r11) || (t11Var instanceof p11));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(t11Var.h(0));
            sb.append(z ? "_masking" : "");
            cia ciaVar = (cia) map.get(sb.toString());
            if (ciaVar == null) {
                return;
            }
            GLES20.glUseProgram(ciaVar.a);
            GLES20.glUniformMatrix4fv(ciaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(ciaVar.d("texture"), 0);
            GLES20.glUniform1i(ciaVar.d("mask"), 1);
            cia.a(ciaVar.d("color"), lo2.o(j68Var.c, (int) (t11Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(ciaVar.d("otexture"), 2);
                GLES20.glUniform1f(ciaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (t11Var instanceof n11) {
                GLES20.glUniform1i(ciaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                qm0 qm0Var = this.F;
                if (qm0Var != null) {
                    obj = qm0Var.h;
                    vm0 vm0Var = qm0Var.m;
                    GLES20.glBindTexture(3553, vm0Var != null ? vm0Var.s[2] : -1);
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
                    g9f.a();
                }
                wsb wsbVar = this.z;
                if (wsbVar != null) {
                    GLES20.glBindTexture(3553, wsbVar.c());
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
            g9f.a();
        }
    }

    public final void o(int i, int i2, hia hiaVar, float f) {
        cia ciaVar;
        if (hiaVar != null) {
            t11 t11Var = this.i;
            s11 s11Var = hiaVar.a;
            if (s11Var != null && i == this.q) {
                t11Var = s11Var;
            }
            if (t11Var == null || this.f == null || (ciaVar = (cia) this.r.get(t11Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(ciaVar.a);
            GLES20.glUniformMatrix4fv(ciaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(ciaVar.d("texture"), 0);
            GLES20.glUniform1i(ciaVar.d("mask"), 1);
            cia.a(ciaVar.d("color"), lo2.o(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (t11Var instanceof s11) {
                GLES20.glUniform1i(ciaVar.d(TeXSymbolParser.TYPE_ATTR), ((s11) t11Var).n());
                int d = ciaVar.d("resolution");
                gsa gsaVar = this.g;
                GLES20.glUniform2f(d, gsaVar.a, gsaVar.b);
                GLES20.glUniform2f(ciaVar.d("center"), hiaVar.b, hiaVar.c);
                GLES20.glUniform2f(ciaVar.d("radius"), hiaVar.d, hiaVar.e);
                GLES20.glUniform1f(ciaVar.d("thickness"), hiaVar.f);
                GLES20.glUniform1f(ciaVar.d("rounding"), hiaVar.g);
                GLES20.glUniform2f(ciaVar.d("middle"), hiaVar.i, hiaVar.j);
                GLES20.glUniform1f(ciaVar.d("rotation"), hiaVar.h);
                GLES20.glUniform1i(ciaVar.d("fill"), hiaVar.l ? 1 : 0);
                GLES20.glUniform1f(ciaVar.d("arrowTriangleLength"), hiaVar.k);
                GLES20.glUniform1i(ciaVar.d("composite"), 0);
                GLES20.glUniform1i(ciaVar.d("clear"), hiaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            g9f.a();
        }
    }

    public final void p(dy dyVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        yt8 yt8Var;
        wsb wsbVar;
        if (dyVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) dyVar.d);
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
                ve4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (dyVar.b && (wsbVar = this.D) != null) {
                j = wsbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) dyVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) dyVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (yt8Var = this.a) != null) {
                yt8Var.Z();
            }
            if (!z || (file = (File) dyVar.d) == null) {
                return;
            }
            file.delete();
            dyVar.d = null;
        }
    }

    public final void q(t11 t11Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = t11Var;
        if ((t11Var instanceof n11) && (bitmap = this.A) != null && this.F == null) {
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
            zf9 zf9Var = this.f;
            if (zf9Var != null && (c = zf9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            wsb wsbVar = this.z;
            if (wsbVar != null) {
                wsbVar.a(false);
            }
            this.z = new wsb(this.C);
        }
    }
}
