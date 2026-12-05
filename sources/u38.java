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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u38 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public jub D;
    public boolean E;
    public final rm0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public vp8 a;
    public s78 b;
    public oja c;
    public oja d;
    public eh9 f;
    public final sta g;
    public RectF h;
    public u11 i;
    public jub k;
    public jub l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public ey w;
    public final float[] x;
    public float[] y;
    public jub z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final wg9 e = new wg9();

    public u38(sta staVar, Bitmap bitmap, int i, rm0 rm0Var) {
        this.F = rm0Var;
        this.g = staVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) staVar.a) * ((int) staVar.b)) << 2);
        this.x = uve.b(staVar.a, staVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(staVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(staVar.b);
        this.m.putFloat(staVar.a);
        this.m.putFloat(staVar.b);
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
        jub jubVar = this.k;
        if (jubVar != null) {
            jubVar.a(z);
        }
        jub jubVar2 = this.D;
        if (jubVar2 != null) {
            jubVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (jub jubVar3 : hashMap.values()) {
            if (jubVar3 != null) {
                jubVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        jub jubVar4 = this.z;
        if (jubVar4 != null) {
            jubVar4.a(true);
        }
        jub jubVar5 = this.l;
        if (jubVar5 != null) {
            jubVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (jja jjaVar : map.values()) {
                if (jjaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    jjaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        yaf.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            sta staVar = this.g;
            GLES20.glViewport(0, 0, (int) staVar.a, (int) staVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        vp8 vp8Var = this.a;
        if (vp8Var != null) {
            vp8Var.c0();
        }
        wg9 wg9Var = this.e;
        wg9Var.h = 0;
        wg9Var.g = 0.0d;
        ByteBuffer byteBuffer = wg9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(s78 s78Var, int i, boolean z, au5 au5Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new dm3(this, s78Var, i, z, au5Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ey d(s78 s78Var, int i, RectF rectF) {
        ey m;
        vp8 vp8Var;
        Object obj;
        boolean z;
        u11 u11Var = this.i;
        if (s78Var != null) {
            u11Var = s78Var.e;
        }
        u11 u11Var2 = u11Var;
        if (this.F == null || !(((z = u11Var2 instanceof o11)) || (u11Var2 instanceof q11))) {
            m = m(rectF, false);
        } else {
            boolean z2 = this.E;
            if (rectF == null || !rectF.setIntersect(rectF, f())) {
                m = null;
            } else {
                ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, false, false).c;
                Object obj2 = this.a.b;
                ey eyVar = new ey(byteBuffer, 0, rectF);
                ByteBuffer byteBuffer2 = (ByteBuffer) h(rectF, true, true, false).c;
                Object obj3 = this.a.b;
                ((eh9) this.a.b).b.b(UUID.randomUUID(), new ag7((Object) this, (Object) eyVar, (Object) new ey(byteBuffer2, 1, rectF), z2, (byte) 7));
                m = eyVar;
            }
            this.E = z;
        }
        this.s++;
        int i2 = (this.F == null || !((u11Var2 instanceof o11) || (u11Var2 instanceof q11))) ? 1 : 2;
        for (int i3 = 0; i3 < i2; i3++) {
            GLES20.glBindFramebuffer(36160, i());
            int j = j();
            if (this.F != null && (((u11Var2 instanceof o11) && i3 == 0) || ((u11Var2 instanceof q11) && i3 == 1))) {
                jub jubVar = this.D;
                j = jubVar != null ? jubVar.c() : 0;
            }
            if (i3 == 1 && (u11Var2 instanceof o11)) {
                u11Var2 = new q11();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            sta staVar = this.g;
            GLES20.glViewport(0, 0, (int) staVar.a, (int) staVar.b);
            jja jjaVar = (jja) this.r.get(u11Var2.h(1));
            if (jjaVar == null) {
                return null;
            }
            GLES20.glUseProgram(jjaVar.a);
            GLES20.glUniformMatrix4fv(jjaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(jjaVar.d("texture"), 0);
            GLES20.glUniform1i(jjaVar.d("mask"), 1);
            jja.a(jjaVar.d("color"), mo2.o(i, (int) (u11Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (u11Var2 instanceof o11) {
                GLES20.glUniform1i(jjaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                rm0 rm0Var = this.F;
                if (rm0Var != null) {
                    obj = rm0Var.h;
                    wm0 wm0Var = rm0Var.m;
                    GLES20.glBindTexture(3553, wm0Var != null ? wm0Var.s[2] : -1);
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
        if (this.s <= 0 && (vp8Var = this.a) != null) {
            vp8Var.c0();
        }
        this.s--;
        wg9 wg9Var = this.e;
        wg9Var.h = 0;
        wg9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = wg9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final ey e(oja ojaVar, int i, RectF rectF) {
        u11 u11Var = ojaVar.a;
        if (u11Var == null) {
            u11Var = this.i;
        }
        ey m = m(rectF, this.F != null && (u11Var instanceof o11));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        sta staVar = this.g;
        GLES20.glViewport(0, 0, (int) staVar.a, (int) staVar.b);
        jja jjaVar = (jja) this.r.get(u11Var.h(1));
        if (jjaVar == null) {
            return null;
        }
        GLES20.glUseProgram(jjaVar.a);
        GLES20.glUniformMatrix4fv(jjaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(jjaVar.d("texture"), 0);
        GLES20.glUniform1i(jjaVar.d("mask"), 1);
        jja.a(jjaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((u11Var instanceof o11) && this.z != null) {
            GLES20.glUniform1i(jjaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (u11Var instanceof t11) {
            GLES20.glUniform1i(jjaVar.d(TeXSymbolParser.TYPE_ATTR), ojaVar.a.n());
            GLES20.glUniform2f(jjaVar.d("resolution"), staVar.a, staVar.b);
            GLES20.glUniform2f(jjaVar.d("center"), ojaVar.b, ojaVar.c);
            GLES20.glUniform2f(jjaVar.d("radius"), ojaVar.d, ojaVar.e);
            GLES20.glUniform1f(jjaVar.d("thickness"), ojaVar.f);
            GLES20.glUniform1f(jjaVar.d("rounding"), ojaVar.g);
            GLES20.glUniform2f(jjaVar.d("middle"), ojaVar.i, ojaVar.j);
            GLES20.glUniform1f(jjaVar.d("rotation"), ojaVar.h);
            GLES20.glUniform1i(jjaVar.d("fill"), ojaVar.l ? 1 : 0);
            GLES20.glUniform1f(jjaVar.d("arrowTriangleLength"), ojaVar.k);
            GLES20.glUniform1i(jjaVar.d("composite"), 1);
            GLES20.glUniform1i(jjaVar.d("clear"), 0);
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
        vp8 vp8Var = this.a;
        if (vp8Var != null && this.s <= 0) {
            vp8Var.c0();
        }
        this.s--;
        wg9 wg9Var = this.e;
        wg9Var.h = 0;
        wg9Var.g = 0.0d;
        ByteBuffer byteBuffer = wg9Var.j;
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
        sta staVar = this.g;
        return new RectF(0.0f, 0.0f, staVar.a, staVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = jub.b(this.g);
        this.p = b;
        return b;
    }

    public final nm4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        jub jubVar;
        nm4 nm4Var;
        jja jjaVar;
        jub jubVar2;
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
        sta staVar = this.g;
        GLES20.glViewport(0, 0, (int) staVar.a, (int) staVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            jja jjaVar2 = (jja) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (jjaVar2 != null) {
                GLES20.glUseProgram(jjaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = uve.c(this.x, uve.a(matrix));
                GLES20.glUniformMatrix4fv(jjaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(jjaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (jubVar = this.D) == null) ? j() : jubVar.c());
                } else {
                    GLES20.glUniform1i(jjaVar2.d("texture"), 1);
                    GLES20.glUniform1i(jjaVar2.d("mask"), 0);
                    GLES20.glUniform1f(jjaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (jubVar2 = this.D) == null) ? j() : jubVar2.c());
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
                if (z3 && !z2 && (jjaVar = (jja) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(jjaVar.a);
                    GLES20.glUniformMatrix4fv(jjaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(jjaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(jjaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(jjaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    wm0 wm0Var = this.F.m;
                    GLES20.glBindTexture(3553, wm0Var != null ? wm0Var.s[2] : -1);
                    GLES20.glUniform1f(jjaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(jjaVar.d("mask"), 2);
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
                    nm4Var = new nm4(obj, this.u, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    nm4Var = new nm4(createBitmap, obj, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return nm4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            yaf.a();
        }
        return this.o;
    }

    public final int j() {
        jub jubVar = this.k;
        if (jubVar != null) {
            return jubVar.c();
        }
        return 0;
    }

    public final void k(oja ojaVar) {
        if (ojaVar == null) {
            return;
        }
        this.f.f(new p38(this, ojaVar, (byte) 0));
    }

    public final void l(s78 s78Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        in8[] in8VarArr;
        double d2;
        double d3;
        float atan2;
        in8 in8Var;
        float f;
        double d4;
        boolean z3;
        in8 in8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = s78Var;
        if (s78Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            yaf.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                sta staVar = this.g;
                GLES20.glViewport(0, 0, (int) staVar.a, (int) staVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                u11 u11Var = s78Var.e;
                int i3 = 2;
                jja jjaVar = (jja) map.get(u11Var.h(2));
                if (jjaVar == null) {
                    return;
                }
                GLES20.glUseProgram(jjaVar.a);
                jub jubVar = (jub) this.j.get(Integer.valueOf(u11Var.k()));
                if (jubVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    jubVar = new jub(BitmapFactory.decodeResource(a.b.getResources(), u11Var.k(), options));
                    this.j.put(Integer.valueOf(u11Var.k()), jubVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, jubVar.c());
                GLES20.glUniformMatrix4fv(jjaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(jjaVar.d("texture"), 0);
                wg9 wg9Var = this.e;
                if (z2) {
                    wg9Var.f = 1.0f;
                } else {
                    wg9Var.f = this.f.getScaleX();
                }
                wg9 wg9Var2 = this.e;
                wg9Var2.a = s78Var.d;
                wg9Var2.b = s78Var.e.j();
                wg9Var2.c = z2 ? 1.0f : s78Var.e.a();
                s78Var.e.getClass();
                wg9Var2.d = 0.0f;
                wg9Var2.e = s78Var.e.g();
                Vector vector = s78Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = s78Var.b;
                    if (size == 1) {
                        in8[] in8VarArr2 = new in8[vector2.size()];
                        vector2.toArray(in8VarArr2);
                        in8 in8Var3 = in8VarArr2[0];
                        float f6 = ((wg9Var2.a * wg9Var2.e) * 1.0f) / wg9Var2.f;
                        in8Var3.getClass();
                        PointF pointF = new PointF((float) in8Var3.a, (float) in8Var3.b);
                        float f7 = Math.abs(wg9Var2.d) > 0.0f ? wg9Var2.d : 0.0f;
                        float f8 = wg9Var2.c;
                        wg9Var2.c();
                        wg9Var2.b(1);
                        wg9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        in8[] in8VarArr3 = new in8[size2];
                        vector2.toArray(in8VarArr3);
                        wg9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            in8 in8Var4 = in8VarArr3[i4];
                            int i5 = i4 + 1;
                            in8 in8Var5 = in8VarArr3[i5];
                            double a = in8Var4.a(in8Var5);
                            int i6 = size2;
                            double d6 = in8Var5.a - in8Var4.a;
                            int i7 = i3;
                            double d7 = in8Var5.b - in8Var4.b;
                            double d8 = in8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - in8Var4.c;
                            in8 in8Var6 = new in8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(wg9Var2.d) > f9) {
                                in8[] in8VarArr4 = in8VarArr3;
                                atan2 = wg9Var2.d;
                                in8VarArr = in8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                in8VarArr = in8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((wg9Var2.a * d3) * wg9Var2.e) * 1.0d) / wg9Var2.f);
                            double max = Math.max(1.0f, wg9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                in8Var = new in8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                in8Var = in8Var6;
                            }
                            float min = Math.min(1.0f, wg9Var2.c * 1.15f);
                            boolean z4 = in8Var4.d;
                            boolean z5 = in8Var5.d;
                            in8[] in8VarArr5 = in8VarArr;
                            int ceil = (int) Math.ceil((a - wg9Var2.g) / max);
                            int i8 = wg9Var2.h;
                            wg9Var2.b(ceil);
                            ByteBuffer byteBuffer = wg9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < wg9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = wg9Var2.g;
                            in8 in8Var7 = new in8(in8Var4.a + (in8Var.a * d12), in8Var4.b + (in8Var.b * d12), in8Var4.c + (in8Var.c * d12));
                            double d13 = d12;
                            in8 in8Var8 = in8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    in8Var2 = in8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                in8Var2 = in8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                in8 in8Var9 = in8Var8;
                                boolean a2 = wg9Var2.a(new PointF((float) in8Var8.a, (float) in8Var8.b), f2, f3, z4 ? min : wg9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                in8 in8Var10 = new in8(in8Var9.a + (in8Var.a * max), in8Var9.b + (in8Var.b * max), in8Var9.c + (in8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                in8Var8 = in8Var10;
                                in8Var5 = in8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                wg9Var2.b(1);
                                wg9Var2.a(new PointF((float) in8Var2.a, (float) in8Var2.b), f2, f3, min, -1);
                            }
                            wg9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            in8VarArr3 = in8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    s78Var.a = wg9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = wg9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = wg9Var2.j;
                        if (byteBuffer2 != null && wg9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = wg9Var2.j.getFloat();
                            float f13 = wg9Var2.j.getFloat();
                            float f14 = wg9Var2.j.getFloat();
                            float f15 = wg9Var2.j.getFloat();
                            float f16 = wg9Var2.j.getFloat();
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
            vp8 vp8Var = this.a;
            if (vp8Var != null) {
                vp8Var.c0();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final ey m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, z, false).c;
        Object obj = this.a.b;
        ey eyVar = new ey(byteBuffer, z ? 1 : 0, rectF);
        ((eh9) this.a.b).b.b(UUID.randomUUID(), new r38(this, eyVar, (byte) 1));
        return eyVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, s78 s78Var, float f) {
        Object obj;
        if (s78Var != null) {
            u11 u11Var = s78Var.e;
            if (u11Var == null) {
                u11Var = this.i;
            }
            boolean z = this.G && ((u11Var instanceof s11) || (u11Var instanceof q11));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(u11Var.h(0));
            sb.append(z ? "_masking" : "");
            jja jjaVar = (jja) map.get(sb.toString());
            if (jjaVar == null) {
                return;
            }
            GLES20.glUseProgram(jjaVar.a);
            GLES20.glUniformMatrix4fv(jjaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(jjaVar.d("texture"), 0);
            GLES20.glUniform1i(jjaVar.d("mask"), 1);
            jja.a(jjaVar.d("color"), mo2.o(s78Var.c, (int) (u11Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(jjaVar.d("otexture"), 2);
                GLES20.glUniform1f(jjaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (u11Var instanceof o11) {
                GLES20.glUniform1i(jjaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                rm0 rm0Var = this.F;
                if (rm0Var != null) {
                    obj = rm0Var.h;
                    wm0 wm0Var = rm0Var.m;
                    GLES20.glBindTexture(3553, wm0Var != null ? wm0Var.s[2] : -1);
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
                    yaf.a();
                }
                jub jubVar = this.z;
                if (jubVar != null) {
                    GLES20.glBindTexture(3553, jubVar.c());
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
            yaf.a();
        }
    }

    public final void o(int i, int i2, oja ojaVar, float f) {
        jja jjaVar;
        if (ojaVar != null) {
            u11 u11Var = this.i;
            t11 t11Var = ojaVar.a;
            if (t11Var != null && i == this.q) {
                u11Var = t11Var;
            }
            if (u11Var == null || this.f == null || (jjaVar = (jja) this.r.get(u11Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(jjaVar.a);
            GLES20.glUniformMatrix4fv(jjaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(jjaVar.d("texture"), 0);
            GLES20.glUniform1i(jjaVar.d("mask"), 1);
            jja.a(jjaVar.d("color"), mo2.o(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (u11Var instanceof t11) {
                GLES20.glUniform1i(jjaVar.d(TeXSymbolParser.TYPE_ATTR), ((t11) u11Var).n());
                int d = jjaVar.d("resolution");
                sta staVar = this.g;
                GLES20.glUniform2f(d, staVar.a, staVar.b);
                GLES20.glUniform2f(jjaVar.d("center"), ojaVar.b, ojaVar.c);
                GLES20.glUniform2f(jjaVar.d("radius"), ojaVar.d, ojaVar.e);
                GLES20.glUniform1f(jjaVar.d("thickness"), ojaVar.f);
                GLES20.glUniform1f(jjaVar.d("rounding"), ojaVar.g);
                GLES20.glUniform2f(jjaVar.d("middle"), ojaVar.i, ojaVar.j);
                GLES20.glUniform1f(jjaVar.d("rotation"), ojaVar.h);
                GLES20.glUniform1i(jjaVar.d("fill"), ojaVar.l ? 1 : 0);
                GLES20.glUniform1f(jjaVar.d("arrowTriangleLength"), ojaVar.k);
                GLES20.glUniform1i(jjaVar.d("composite"), 0);
                GLES20.glUniform1i(jjaVar.d("clear"), ojaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            yaf.a();
        }
    }

    public final void p(ey eyVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        vp8 vp8Var;
        jub jubVar;
        if (eyVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) eyVar.d);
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
                ef4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (eyVar.b && (jubVar = this.D) != null) {
                j = jubVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) eyVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) eyVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (vp8Var = this.a) != null) {
                vp8Var.c0();
            }
            if (!z || (file = (File) eyVar.d) == null) {
                return;
            }
            file.delete();
            eyVar.d = null;
        }
    }

    public final void q(u11 u11Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = u11Var;
        if ((u11Var instanceof o11) && (bitmap = this.A) != null && this.F == null) {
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
            eh9 eh9Var = this.f;
            if (eh9Var != null && (c = eh9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            jub jubVar = this.z;
            if (jubVar != null) {
                jubVar.a(false);
            }
            this.z = new jub(this.C);
        }
    }
}
