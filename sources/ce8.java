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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ce8 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public nqd D;
    public boolean E;
    public final po0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public c89 a;
    public ai8 b;
    public kva c;
    public kva d;
    public zr9 f;
    public final v5b g;
    public RectF h;
    public p31 i;
    public nqd k;
    public nqd l;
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
    public nqd z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final rr9 e = new rr9();

    public ce8(v5b v5bVar, Bitmap bitmap, int i, po0 po0Var) {
        this.F = po0Var;
        this.g = v5bVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) v5bVar.a) * ((int) v5bVar.b)) << 2);
        this.x = lvg.b(v5bVar.a, v5bVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(v5bVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(v5bVar.b);
        this.m.putFloat(v5bVar.a);
        this.m.putFloat(v5bVar.b);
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
        nqd nqdVar = this.k;
        if (nqdVar != null) {
            nqdVar.a(z);
        }
        nqd nqdVar2 = this.D;
        if (nqdVar2 != null) {
            nqdVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (nqd nqdVar3 : hashMap.values()) {
            if (nqdVar3 != null) {
                nqdVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        nqd nqdVar4 = this.z;
        if (nqdVar4 != null) {
            nqdVar4.a(true);
        }
        nqd nqdVar5 = this.l;
        if (nqdVar5 != null) {
            nqdVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (fva fvaVar : map.values()) {
                if (fvaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    fvaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        uah.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            v5b v5bVar = this.g;
            GLES20.glViewport(0, 0, (int) v5bVar.a, (int) v5bVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        c89 c89Var = this.a;
        if (c89Var != null) {
            c89Var.n2();
        }
        rr9 rr9Var = this.e;
        rr9Var.h = 0;
        rr9Var.g = 0.0d;
        ByteBuffer byteBuffer = rr9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(ai8 ai8Var, int i, boolean z, e26 e26Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new mq3(this, ai8Var, i, z, e26Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rz d(ai8 ai8Var, int i, RectF rectF) {
        rz m;
        c89 c89Var;
        Object obj;
        boolean z;
        p31 p31Var = this.i;
        if (ai8Var != null) {
            p31Var = ai8Var.e;
        }
        p31 p31Var2 = p31Var;
        if (this.F == null || !(((z = p31Var2 instanceof j31)) || (p31Var2 instanceof l31))) {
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
                ((zr9) this.a.b).b.b(UUID.randomUUID(), new np7((Object) this, (Object) rzVar, (Object) new rz(byteBuffer2, 1, rectF), z2, (byte) 6));
                m = rzVar;
            }
            this.E = z;
        }
        this.s++;
        int i2 = (this.F == null || !((p31Var2 instanceof j31) || (p31Var2 instanceof l31))) ? 1 : 2;
        for (int i3 = 0; i3 < i2; i3++) {
            GLES20.glBindFramebuffer(36160, i());
            int j = j();
            if (this.F != null && (((p31Var2 instanceof j31) && i3 == 0) || ((p31Var2 instanceof l31) && i3 == 1))) {
                nqd nqdVar = this.D;
                j = nqdVar != null ? nqdVar.c() : 0;
            }
            if (i3 == 1 && (p31Var2 instanceof j31)) {
                p31Var2 = new l31();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            v5b v5bVar = this.g;
            GLES20.glViewport(0, 0, (int) v5bVar.a, (int) v5bVar.b);
            fva fvaVar = (fva) this.r.get(p31Var2.h(1));
            if (fvaVar == null) {
                return null;
            }
            GLES20.glUseProgram(fvaVar.a);
            GLES20.glUniformMatrix4fv(fvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(fvaVar.d("texture"), 0);
            GLES20.glUniform1i(fvaVar.d("mask"), 1);
            fva.a(fvaVar.d("color"), gr2.p(i, (int) (p31Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (p31Var2 instanceof j31) {
                GLES20.glUniform1i(fvaVar.d("blured"), 2);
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
        if (this.s <= 0 && (c89Var = this.a) != null) {
            c89Var.n2();
        }
        this.s--;
        rr9 rr9Var = this.e;
        rr9Var.h = 0;
        rr9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = rr9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final rz e(kva kvaVar, int i, RectF rectF) {
        p31 p31Var = kvaVar.a;
        if (p31Var == null) {
            p31Var = this.i;
        }
        rz m = m(rectF, this.F != null && (p31Var instanceof j31));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        v5b v5bVar = this.g;
        GLES20.glViewport(0, 0, (int) v5bVar.a, (int) v5bVar.b);
        fva fvaVar = (fva) this.r.get(p31Var.h(1));
        if (fvaVar == null) {
            return null;
        }
        GLES20.glUseProgram(fvaVar.a);
        GLES20.glUniformMatrix4fv(fvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(fvaVar.d("texture"), 0);
        GLES20.glUniform1i(fvaVar.d("mask"), 1);
        fva.a(fvaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((p31Var instanceof j31) && this.z != null) {
            GLES20.glUniform1i(fvaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (p31Var instanceof o31) {
            GLES20.glUniform1i(fvaVar.d(TeXSymbolParser.TYPE_ATTR), kvaVar.a.n());
            GLES20.glUniform2f(fvaVar.d("resolution"), v5bVar.a, v5bVar.b);
            GLES20.glUniform2f(fvaVar.d("center"), kvaVar.b, kvaVar.c);
            GLES20.glUniform2f(fvaVar.d("radius"), kvaVar.d, kvaVar.e);
            GLES20.glUniform1f(fvaVar.d("thickness"), kvaVar.f);
            GLES20.glUniform1f(fvaVar.d("rounding"), kvaVar.g);
            GLES20.glUniform2f(fvaVar.d("middle"), kvaVar.i, kvaVar.j);
            GLES20.glUniform1f(fvaVar.d("rotation"), kvaVar.h);
            GLES20.glUniform1i(fvaVar.d("fill"), kvaVar.l ? 1 : 0);
            GLES20.glUniform1f(fvaVar.d("arrowTriangleLength"), kvaVar.k);
            GLES20.glUniform1i(fvaVar.d("composite"), 1);
            GLES20.glUniform1i(fvaVar.d("clear"), 0);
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
        c89 c89Var = this.a;
        if (c89Var != null && this.s <= 0) {
            c89Var.n2();
        }
        this.s--;
        rr9 rr9Var = this.e;
        rr9Var.h = 0;
        rr9Var.g = 0.0d;
        ByteBuffer byteBuffer = rr9Var.j;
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
        v5b v5bVar = this.g;
        return new RectF(0.0f, 0.0f, v5bVar.a, v5bVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = nqd.b(this.g);
        this.p = b;
        return b;
    }

    public final ti4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        nqd nqdVar;
        ti4 ti4Var;
        fva fvaVar;
        nqd nqdVar2;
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
        v5b v5bVar = this.g;
        GLES20.glViewport(0, 0, (int) v5bVar.a, (int) v5bVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            fva fvaVar2 = (fva) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (fvaVar2 != null) {
                GLES20.glUseProgram(fvaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = lvg.c(this.x, lvg.a(matrix));
                GLES20.glUniformMatrix4fv(fvaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(fvaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (nqdVar = this.D) == null) ? j() : nqdVar.c());
                } else {
                    GLES20.glUniform1i(fvaVar2.d("texture"), 1);
                    GLES20.glUniform1i(fvaVar2.d("mask"), 0);
                    GLES20.glUniform1f(fvaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (nqdVar2 = this.D) == null) ? j() : nqdVar2.c());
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
                if (z3 && !z2 && (fvaVar = (fva) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(fvaVar.a);
                    GLES20.glUniformMatrix4fv(fvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(fvaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(fvaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(fvaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    uo0 uo0Var = this.F.m;
                    GLES20.glBindTexture(3553, uo0Var != null ? uo0Var.s[2] : -1);
                    GLES20.glUniform1f(fvaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(fvaVar.d("mask"), 2);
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
                    ti4Var = new ti4(obj, this.u, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    ti4Var = new ti4(createBitmap, obj, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return ti4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            uah.a();
        }
        return this.o;
    }

    public final int j() {
        nqd nqdVar = this.k;
        if (nqdVar != null) {
            return nqdVar.c();
        }
        return 0;
    }

    public final void k(kva kvaVar) {
        if (kvaVar == null) {
            return;
        }
        this.f.f(new yd8(this, kvaVar, (byte) 0));
    }

    public final void l(ai8 ai8Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        rx8[] rx8VarArr;
        double d2;
        double d3;
        float atan2;
        rx8 rx8Var;
        float f;
        double d4;
        boolean z3;
        rx8 rx8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = ai8Var;
        if (ai8Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            uah.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                v5b v5bVar = this.g;
                GLES20.glViewport(0, 0, (int) v5bVar.a, (int) v5bVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                p31 p31Var = ai8Var.e;
                int i3 = 2;
                fva fvaVar = (fva) map.get(p31Var.h(2));
                if (fvaVar == null) {
                    return;
                }
                GLES20.glUseProgram(fvaVar.a);
                nqd nqdVar = (nqd) this.j.get(Integer.valueOf(p31Var.k()));
                if (nqdVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    nqdVar = new nqd(BitmapFactory.decodeResource(a.b.getResources(), p31Var.k(), options));
                    this.j.put(Integer.valueOf(p31Var.k()), nqdVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, nqdVar.c());
                GLES20.glUniformMatrix4fv(fvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(fvaVar.d("texture"), 0);
                rr9 rr9Var = this.e;
                if (z2) {
                    rr9Var.f = 1.0f;
                } else {
                    rr9Var.f = this.f.getScaleX();
                }
                rr9 rr9Var2 = this.e;
                rr9Var2.a = ai8Var.d;
                rr9Var2.b = ai8Var.e.j();
                rr9Var2.c = z2 ? 1.0f : ai8Var.e.a();
                ai8Var.e.getClass();
                rr9Var2.d = 0.0f;
                rr9Var2.e = ai8Var.e.g();
                Vector vector = ai8Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = ai8Var.b;
                    if (size == 1) {
                        rx8[] rx8VarArr2 = new rx8[vector2.size()];
                        vector2.toArray(rx8VarArr2);
                        rx8 rx8Var3 = rx8VarArr2[0];
                        float f6 = ((rr9Var2.a * rr9Var2.e) * 1.0f) / rr9Var2.f;
                        rx8Var3.getClass();
                        PointF pointF = new PointF((float) rx8Var3.a, (float) rx8Var3.b);
                        float f7 = Math.abs(rr9Var2.d) > 0.0f ? rr9Var2.d : 0.0f;
                        float f8 = rr9Var2.c;
                        rr9Var2.c();
                        rr9Var2.b(1);
                        rr9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        rx8[] rx8VarArr3 = new rx8[size2];
                        vector2.toArray(rx8VarArr3);
                        rr9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            rx8 rx8Var4 = rx8VarArr3[i4];
                            int i5 = i4 + 1;
                            rx8 rx8Var5 = rx8VarArr3[i5];
                            double a = rx8Var4.a(rx8Var5);
                            int i6 = size2;
                            double d6 = rx8Var5.a - rx8Var4.a;
                            int i7 = i3;
                            double d7 = rx8Var5.b - rx8Var4.b;
                            double d8 = rx8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - rx8Var4.c;
                            rx8 rx8Var6 = new rx8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(rr9Var2.d) > f9) {
                                rx8[] rx8VarArr4 = rx8VarArr3;
                                atan2 = rr9Var2.d;
                                rx8VarArr = rx8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                rx8VarArr = rx8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((rr9Var2.a * d3) * rr9Var2.e) * 1.0d) / rr9Var2.f);
                            double max = Math.max(1.0f, rr9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                rx8Var = new rx8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                rx8Var = rx8Var6;
                            }
                            float min = Math.min(1.0f, rr9Var2.c * 1.15f);
                            boolean z4 = rx8Var4.d;
                            boolean z5 = rx8Var5.d;
                            rx8[] rx8VarArr5 = rx8VarArr;
                            int ceil = (int) Math.ceil((a - rr9Var2.g) / max);
                            int i8 = rr9Var2.h;
                            rr9Var2.b(ceil);
                            ByteBuffer byteBuffer = rr9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < rr9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = rr9Var2.g;
                            rx8 rx8Var7 = new rx8(rx8Var4.a + (rx8Var.a * d12), rx8Var4.b + (rx8Var.b * d12), rx8Var4.c + (rx8Var.c * d12));
                            double d13 = d12;
                            rx8 rx8Var8 = rx8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    rx8Var2 = rx8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                rx8Var2 = rx8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                rx8 rx8Var9 = rx8Var8;
                                boolean a2 = rr9Var2.a(new PointF((float) rx8Var8.a, (float) rx8Var8.b), f2, f3, z4 ? min : rr9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                rx8 rx8Var10 = new rx8(rx8Var9.a + (rx8Var.a * max), rx8Var9.b + (rx8Var.b * max), rx8Var9.c + (rx8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                rx8Var8 = rx8Var10;
                                rx8Var5 = rx8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                rr9Var2.b(1);
                                rr9Var2.a(new PointF((float) rx8Var2.a, (float) rx8Var2.b), f2, f3, min, -1);
                            }
                            rr9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            rx8VarArr3 = rx8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    ai8Var.a = rr9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = rr9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = rr9Var2.j;
                        if (byteBuffer2 != null && rr9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = rr9Var2.j.getFloat();
                            float f13 = rr9Var2.j.getFloat();
                            float f14 = rr9Var2.j.getFloat();
                            float f15 = rr9Var2.j.getFloat();
                            float f16 = rr9Var2.j.getFloat();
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
            c89 c89Var = this.a;
            if (c89Var != null) {
                c89Var.n2();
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
        ((zr9) this.a.b).b.b(UUID.randomUUID(), new ae8(this, rzVar, (byte) 1));
        return rzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, ai8 ai8Var, float f) {
        Object obj;
        if (ai8Var != null) {
            p31 p31Var = ai8Var.e;
            if (p31Var == null) {
                p31Var = this.i;
            }
            boolean z = this.G && ((p31Var instanceof n31) || (p31Var instanceof l31));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(p31Var.h(0));
            sb.append(z ? "_masking" : "");
            fva fvaVar = (fva) map.get(sb.toString());
            if (fvaVar == null) {
                return;
            }
            GLES20.glUseProgram(fvaVar.a);
            GLES20.glUniformMatrix4fv(fvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(fvaVar.d("texture"), 0);
            GLES20.glUniform1i(fvaVar.d("mask"), 1);
            fva.a(fvaVar.d("color"), gr2.p(ai8Var.c, (int) (p31Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(fvaVar.d("otexture"), 2);
                GLES20.glUniform1f(fvaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (p31Var instanceof j31) {
                GLES20.glUniform1i(fvaVar.d("blured"), 2);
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
                    uah.a();
                }
                nqd nqdVar = this.z;
                if (nqdVar != null) {
                    GLES20.glBindTexture(3553, nqdVar.c());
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
            uah.a();
        }
    }

    public final void o(int i, int i2, kva kvaVar, float f) {
        fva fvaVar;
        if (kvaVar != null) {
            p31 p31Var = this.i;
            o31 o31Var = kvaVar.a;
            if (o31Var != null && i == this.q) {
                p31Var = o31Var;
            }
            if (p31Var == null || this.f == null || (fvaVar = (fva) this.r.get(p31Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(fvaVar.a);
            GLES20.glUniformMatrix4fv(fvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(fvaVar.d("texture"), 0);
            GLES20.glUniform1i(fvaVar.d("mask"), 1);
            fva.a(fvaVar.d("color"), gr2.p(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (p31Var instanceof o31) {
                GLES20.glUniform1i(fvaVar.d(TeXSymbolParser.TYPE_ATTR), ((o31) p31Var).n());
                int d = fvaVar.d("resolution");
                v5b v5bVar = this.g;
                GLES20.glUniform2f(d, v5bVar.a, v5bVar.b);
                GLES20.glUniform2f(fvaVar.d("center"), kvaVar.b, kvaVar.c);
                GLES20.glUniform2f(fvaVar.d("radius"), kvaVar.d, kvaVar.e);
                GLES20.glUniform1f(fvaVar.d("thickness"), kvaVar.f);
                GLES20.glUniform1f(fvaVar.d("rounding"), kvaVar.g);
                GLES20.glUniform2f(fvaVar.d("middle"), kvaVar.i, kvaVar.j);
                GLES20.glUniform1f(fvaVar.d("rotation"), kvaVar.h);
                GLES20.glUniform1i(fvaVar.d("fill"), kvaVar.l ? 1 : 0);
                GLES20.glUniform1f(fvaVar.d("arrowTriangleLength"), kvaVar.k);
                GLES20.glUniform1i(fvaVar.d("composite"), 0);
                GLES20.glUniform1i(fvaVar.d("clear"), kvaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            uah.a();
        }
    }

    public final void p(rz rzVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        c89 c89Var;
        nqd nqdVar;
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
                mk4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (rzVar.b && (nqdVar = this.D) != null) {
                j = nqdVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) rzVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) rzVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (c89Var = this.a) != null) {
                c89Var.n2();
            }
            if (!z || (file = (File) rzVar.d) == null) {
                return;
            }
            file.delete();
            rzVar.d = null;
        }
    }

    public final void q(p31 p31Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = p31Var;
        if ((p31Var instanceof j31) && (bitmap = this.A) != null && this.F == null) {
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
            zr9 zr9Var = this.f;
            if (zr9Var != null && (c = zr9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            nqd nqdVar = this.z;
            if (nqdVar != null) {
                nqdVar.a(false);
            }
            this.z = new nqd(this.C);
        }
    }
}
