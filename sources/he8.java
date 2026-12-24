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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class he8 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public j7c D;
    public boolean E;
    public final to0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public dw8 a;
    public fi8 b;
    public sva c;
    public sva d;
    public fs9 f;
    public final c6b g;
    public RectF h;
    public v31 i;
    public j7c k;
    public j7c l;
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
    public j7c z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final xr9 e = new xr9();

    public he8(c6b c6bVar, Bitmap bitmap, int i, to0 to0Var) {
        this.F = to0Var;
        this.g = c6bVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) c6bVar.a) * ((int) c6bVar.b)) << 2);
        this.x = ecf.b(c6bVar.a, c6bVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(c6bVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(c6bVar.b);
        this.m.putFloat(c6bVar.a);
        this.m.putFloat(c6bVar.b);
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
        j7c j7cVar = this.k;
        if (j7cVar != null) {
            j7cVar.a(z);
        }
        j7c j7cVar2 = this.D;
        if (j7cVar2 != null) {
            j7cVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (j7c j7cVar3 : hashMap.values()) {
            if (j7cVar3 != null) {
                j7cVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        j7c j7cVar4 = this.z;
        if (j7cVar4 != null) {
            j7cVar4.a(true);
        }
        j7c j7cVar5 = this.l;
        if (j7cVar5 != null) {
            j7cVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (nva nvaVar : map.values()) {
                if (nvaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    nvaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        hrf.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            c6b c6bVar = this.g;
            GLES20.glViewport(0, 0, (int) c6bVar.a, (int) c6bVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        dw8 dw8Var = this.a;
        if (dw8Var != null) {
            dw8Var.k2();
        }
        xr9 xr9Var = this.e;
        xr9Var.h = 0;
        xr9Var.g = 0.0d;
        ByteBuffer byteBuffer = xr9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(fi8 fi8Var, int i, boolean z, m26 m26Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new tq3(this, fi8Var, i, z, m26Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tz d(fi8 fi8Var, int i, RectF rectF) {
        tz m;
        dw8 dw8Var;
        Object obj;
        boolean z;
        v31 v31Var = this.i;
        if (fi8Var != null) {
            v31Var = fi8Var.e;
        }
        v31 v31Var2 = v31Var;
        if (this.F == null || !(((z = v31Var2 instanceof p31)) || (v31Var2 instanceof r31))) {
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
                ((fs9) this.a.b).b.b(UUID.randomUUID(), new sp7((Object) this, (Object) tzVar, (Object) new tz(byteBuffer2, 1, rectF), z2, (byte) 6));
                m = tzVar;
            }
            this.E = z;
        }
        this.s++;
        int i2 = (this.F == null || !((v31Var2 instanceof p31) || (v31Var2 instanceof r31))) ? 1 : 2;
        for (int i3 = 0; i3 < i2; i3++) {
            GLES20.glBindFramebuffer(36160, i());
            int j = j();
            if (this.F != null && (((v31Var2 instanceof p31) && i3 == 0) || ((v31Var2 instanceof r31) && i3 == 1))) {
                j7c j7cVar = this.D;
                j = j7cVar != null ? j7cVar.c() : 0;
            }
            if (i3 == 1 && (v31Var2 instanceof p31)) {
                v31Var2 = new r31();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            c6b c6bVar = this.g;
            GLES20.glViewport(0, 0, (int) c6bVar.a, (int) c6bVar.b);
            nva nvaVar = (nva) this.r.get(v31Var2.h(1));
            if (nvaVar == null) {
                return null;
            }
            GLES20.glUseProgram(nvaVar.a);
            GLES20.glUniformMatrix4fv(nvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(nvaVar.d("texture"), 0);
            GLES20.glUniform1i(nvaVar.d("mask"), 1);
            nva.a(nvaVar.d("color"), or2.p(i, (int) (v31Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (v31Var2 instanceof p31) {
                GLES20.glUniform1i(nvaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                to0 to0Var = this.F;
                if (to0Var != null) {
                    obj = to0Var.h;
                    yo0 yo0Var = to0Var.m;
                    GLES20.glBindTexture(3553, yo0Var != null ? yo0Var.s[2] : -1);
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
        if (this.s <= 0 && (dw8Var = this.a) != null) {
            dw8Var.k2();
        }
        this.s--;
        xr9 xr9Var = this.e;
        xr9Var.h = 0;
        xr9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = xr9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final tz e(sva svaVar, int i, RectF rectF) {
        v31 v31Var = svaVar.a;
        if (v31Var == null) {
            v31Var = this.i;
        }
        tz m = m(rectF, this.F != null && (v31Var instanceof p31));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        c6b c6bVar = this.g;
        GLES20.glViewport(0, 0, (int) c6bVar.a, (int) c6bVar.b);
        nva nvaVar = (nva) this.r.get(v31Var.h(1));
        if (nvaVar == null) {
            return null;
        }
        GLES20.glUseProgram(nvaVar.a);
        GLES20.glUniformMatrix4fv(nvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(nvaVar.d("texture"), 0);
        GLES20.glUniform1i(nvaVar.d("mask"), 1);
        nva.a(nvaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((v31Var instanceof p31) && this.z != null) {
            GLES20.glUniform1i(nvaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (v31Var instanceof u31) {
            GLES20.glUniform1i(nvaVar.d(TeXSymbolParser.TYPE_ATTR), svaVar.a.n());
            GLES20.glUniform2f(nvaVar.d("resolution"), c6bVar.a, c6bVar.b);
            GLES20.glUniform2f(nvaVar.d("center"), svaVar.b, svaVar.c);
            GLES20.glUniform2f(nvaVar.d("radius"), svaVar.d, svaVar.e);
            GLES20.glUniform1f(nvaVar.d("thickness"), svaVar.f);
            GLES20.glUniform1f(nvaVar.d("rounding"), svaVar.g);
            GLES20.glUniform2f(nvaVar.d("middle"), svaVar.i, svaVar.j);
            GLES20.glUniform1f(nvaVar.d("rotation"), svaVar.h);
            GLES20.glUniform1i(nvaVar.d("fill"), svaVar.l ? 1 : 0);
            GLES20.glUniform1f(nvaVar.d("arrowTriangleLength"), svaVar.k);
            GLES20.glUniform1i(nvaVar.d("composite"), 1);
            GLES20.glUniform1i(nvaVar.d("clear"), 0);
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
        dw8 dw8Var = this.a;
        if (dw8Var != null && this.s <= 0) {
            dw8Var.k2();
        }
        this.s--;
        xr9 xr9Var = this.e;
        xr9Var.h = 0;
        xr9Var.g = 0.0d;
        ByteBuffer byteBuffer = xr9Var.j;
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
        c6b c6bVar = this.g;
        return new RectF(0.0f, 0.0f, c6bVar.a, c6bVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = j7c.b(this.g);
        this.p = b;
        return b;
    }

    public final aj4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        j7c j7cVar;
        aj4 aj4Var;
        nva nvaVar;
        j7c j7cVar2;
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
        c6b c6bVar = this.g;
        GLES20.glViewport(0, 0, (int) c6bVar.a, (int) c6bVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            nva nvaVar2 = (nva) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (nvaVar2 != null) {
                GLES20.glUseProgram(nvaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = ecf.c(this.x, ecf.a(matrix));
                GLES20.glUniformMatrix4fv(nvaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(nvaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (j7cVar = this.D) == null) ? j() : j7cVar.c());
                } else {
                    GLES20.glUniform1i(nvaVar2.d("texture"), 1);
                    GLES20.glUniform1i(nvaVar2.d("mask"), 0);
                    GLES20.glUniform1f(nvaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (j7cVar2 = this.D) == null) ? j() : j7cVar2.c());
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
                if (z3 && !z2 && (nvaVar = (nva) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(nvaVar.a);
                    GLES20.glUniformMatrix4fv(nvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(nvaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(nvaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(nvaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    yo0 yo0Var = this.F.m;
                    GLES20.glBindTexture(3553, yo0Var != null ? yo0Var.s[2] : -1);
                    GLES20.glUniform1f(nvaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(nvaVar.d("mask"), 2);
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
                    aj4Var = new aj4(obj, this.u, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    aj4Var = new aj4(createBitmap, obj, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return aj4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            hrf.a();
        }
        return this.o;
    }

    public final int j() {
        j7c j7cVar = this.k;
        if (j7cVar != null) {
            return j7cVar.c();
        }
        return 0;
    }

    public final void k(sva svaVar) {
        if (svaVar == null) {
            return;
        }
        this.f.f(new de8(this, svaVar, (byte) 0));
    }

    public final void l(fi8 fi8Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        wx8[] wx8VarArr;
        double d2;
        double d3;
        float atan2;
        wx8 wx8Var;
        float f;
        double d4;
        boolean z3;
        wx8 wx8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = fi8Var;
        if (fi8Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            hrf.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                c6b c6bVar = this.g;
                GLES20.glViewport(0, 0, (int) c6bVar.a, (int) c6bVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                v31 v31Var = fi8Var.e;
                int i3 = 2;
                nva nvaVar = (nva) map.get(v31Var.h(2));
                if (nvaVar == null) {
                    return;
                }
                GLES20.glUseProgram(nvaVar.a);
                j7c j7cVar = (j7c) this.j.get(Integer.valueOf(v31Var.k()));
                if (j7cVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    j7cVar = new j7c(BitmapFactory.decodeResource(a.b.getResources(), v31Var.k(), options));
                    this.j.put(Integer.valueOf(v31Var.k()), j7cVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, j7cVar.c());
                GLES20.glUniformMatrix4fv(nvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(nvaVar.d("texture"), 0);
                xr9 xr9Var = this.e;
                if (z2) {
                    xr9Var.f = 1.0f;
                } else {
                    xr9Var.f = this.f.getScaleX();
                }
                xr9 xr9Var2 = this.e;
                xr9Var2.a = fi8Var.d;
                xr9Var2.b = fi8Var.e.j();
                xr9Var2.c = z2 ? 1.0f : fi8Var.e.a();
                fi8Var.e.getClass();
                xr9Var2.d = 0.0f;
                xr9Var2.e = fi8Var.e.g();
                Vector vector = fi8Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = fi8Var.b;
                    if (size == 1) {
                        wx8[] wx8VarArr2 = new wx8[vector2.size()];
                        vector2.toArray(wx8VarArr2);
                        wx8 wx8Var3 = wx8VarArr2[0];
                        float f6 = ((xr9Var2.a * xr9Var2.e) * 1.0f) / xr9Var2.f;
                        wx8Var3.getClass();
                        PointF pointF = new PointF((float) wx8Var3.a, (float) wx8Var3.b);
                        float f7 = Math.abs(xr9Var2.d) > 0.0f ? xr9Var2.d : 0.0f;
                        float f8 = xr9Var2.c;
                        xr9Var2.c();
                        xr9Var2.b(1);
                        xr9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        wx8[] wx8VarArr3 = new wx8[size2];
                        vector2.toArray(wx8VarArr3);
                        xr9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            wx8 wx8Var4 = wx8VarArr3[i4];
                            int i5 = i4 + 1;
                            wx8 wx8Var5 = wx8VarArr3[i5];
                            double a = wx8Var4.a(wx8Var5);
                            int i6 = size2;
                            double d6 = wx8Var5.a - wx8Var4.a;
                            int i7 = i3;
                            double d7 = wx8Var5.b - wx8Var4.b;
                            double d8 = wx8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - wx8Var4.c;
                            wx8 wx8Var6 = new wx8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(xr9Var2.d) > f9) {
                                wx8[] wx8VarArr4 = wx8VarArr3;
                                atan2 = xr9Var2.d;
                                wx8VarArr = wx8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                wx8VarArr = wx8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((xr9Var2.a * d3) * xr9Var2.e) * 1.0d) / xr9Var2.f);
                            double max = Math.max(1.0f, xr9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                wx8Var = new wx8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                wx8Var = wx8Var6;
                            }
                            float min = Math.min(1.0f, xr9Var2.c * 1.15f);
                            boolean z4 = wx8Var4.d;
                            boolean z5 = wx8Var5.d;
                            wx8[] wx8VarArr5 = wx8VarArr;
                            int ceil = (int) Math.ceil((a - xr9Var2.g) / max);
                            int i8 = xr9Var2.h;
                            xr9Var2.b(ceil);
                            ByteBuffer byteBuffer = xr9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < xr9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = xr9Var2.g;
                            wx8 wx8Var7 = new wx8(wx8Var4.a + (wx8Var.a * d12), wx8Var4.b + (wx8Var.b * d12), wx8Var4.c + (wx8Var.c * d12));
                            double d13 = d12;
                            wx8 wx8Var8 = wx8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    wx8Var2 = wx8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                wx8Var2 = wx8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                wx8 wx8Var9 = wx8Var8;
                                boolean a2 = xr9Var2.a(new PointF((float) wx8Var8.a, (float) wx8Var8.b), f2, f3, z4 ? min : xr9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                wx8 wx8Var10 = new wx8(wx8Var9.a + (wx8Var.a * max), wx8Var9.b + (wx8Var.b * max), wx8Var9.c + (wx8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                wx8Var8 = wx8Var10;
                                wx8Var5 = wx8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                xr9Var2.b(1);
                                xr9Var2.a(new PointF((float) wx8Var2.a, (float) wx8Var2.b), f2, f3, min, -1);
                            }
                            xr9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            wx8VarArr3 = wx8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    fi8Var.a = xr9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = xr9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = xr9Var2.j;
                        if (byteBuffer2 != null && xr9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = xr9Var2.j.getFloat();
                            float f13 = xr9Var2.j.getFloat();
                            float f14 = xr9Var2.j.getFloat();
                            float f15 = xr9Var2.j.getFloat();
                            float f16 = xr9Var2.j.getFloat();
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
            dw8 dw8Var = this.a;
            if (dw8Var != null) {
                dw8Var.k2();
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
        ((fs9) this.a.b).b.b(UUID.randomUUID(), new fe8(this, tzVar, (byte) 1));
        return tzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, fi8 fi8Var, float f) {
        Object obj;
        if (fi8Var != null) {
            v31 v31Var = fi8Var.e;
            if (v31Var == null) {
                v31Var = this.i;
            }
            boolean z = this.G && ((v31Var instanceof t31) || (v31Var instanceof r31));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(v31Var.h(0));
            sb.append(z ? "_masking" : "");
            nva nvaVar = (nva) map.get(sb.toString());
            if (nvaVar == null) {
                return;
            }
            GLES20.glUseProgram(nvaVar.a);
            GLES20.glUniformMatrix4fv(nvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(nvaVar.d("texture"), 0);
            GLES20.glUniform1i(nvaVar.d("mask"), 1);
            nva.a(nvaVar.d("color"), or2.p(fi8Var.c, (int) (v31Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(nvaVar.d("otexture"), 2);
                GLES20.glUniform1f(nvaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (v31Var instanceof p31) {
                GLES20.glUniform1i(nvaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                to0 to0Var = this.F;
                if (to0Var != null) {
                    obj = to0Var.h;
                    yo0 yo0Var = to0Var.m;
                    GLES20.glBindTexture(3553, yo0Var != null ? yo0Var.s[2] : -1);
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
                    hrf.a();
                }
                j7c j7cVar = this.z;
                if (j7cVar != null) {
                    GLES20.glBindTexture(3553, j7cVar.c());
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
            hrf.a();
        }
    }

    public final void o(int i, int i2, sva svaVar, float f) {
        nva nvaVar;
        if (svaVar != null) {
            v31 v31Var = this.i;
            u31 u31Var = svaVar.a;
            if (u31Var != null && i == this.q) {
                v31Var = u31Var;
            }
            if (v31Var == null || this.f == null || (nvaVar = (nva) this.r.get(v31Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(nvaVar.a);
            GLES20.glUniformMatrix4fv(nvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(nvaVar.d("texture"), 0);
            GLES20.glUniform1i(nvaVar.d("mask"), 1);
            nva.a(nvaVar.d("color"), or2.p(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (v31Var instanceof u31) {
                GLES20.glUniform1i(nvaVar.d(TeXSymbolParser.TYPE_ATTR), ((u31) v31Var).n());
                int d = nvaVar.d("resolution");
                c6b c6bVar = this.g;
                GLES20.glUniform2f(d, c6bVar.a, c6bVar.b);
                GLES20.glUniform2f(nvaVar.d("center"), svaVar.b, svaVar.c);
                GLES20.glUniform2f(nvaVar.d("radius"), svaVar.d, svaVar.e);
                GLES20.glUniform1f(nvaVar.d("thickness"), svaVar.f);
                GLES20.glUniform1f(nvaVar.d("rounding"), svaVar.g);
                GLES20.glUniform2f(nvaVar.d("middle"), svaVar.i, svaVar.j);
                GLES20.glUniform1f(nvaVar.d("rotation"), svaVar.h);
                GLES20.glUniform1i(nvaVar.d("fill"), svaVar.l ? 1 : 0);
                GLES20.glUniform1f(nvaVar.d("arrowTriangleLength"), svaVar.k);
                GLES20.glUniform1i(nvaVar.d("composite"), 0);
                GLES20.glUniform1i(nvaVar.d("clear"), svaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            hrf.a();
        }
    }

    public final void p(tz tzVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        dw8 dw8Var;
        j7c j7cVar;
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
                tk4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (tzVar.b && (j7cVar = this.D) != null) {
                j = j7cVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) tzVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) tzVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (dw8Var = this.a) != null) {
                dw8Var.k2();
            }
            if (!z || (file = (File) tzVar.d) == null) {
                return;
            }
            file.delete();
            tzVar.d = null;
        }
    }

    public final void q(v31 v31Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = v31Var;
        if ((v31Var instanceof p31) && (bitmap = this.A) != null && this.F == null) {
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
            fs9 fs9Var = this.f;
            if (fs9Var != null && (c = fs9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            j7c j7cVar = this.z;
            if (j7cVar != null) {
                j7cVar.a(false);
            }
            this.z = new j7c(this.C);
        }
    }
}
