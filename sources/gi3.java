// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.Build;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gi3 extends xi0 {
    public static final up9 w;
    public static final float[] x;
    public static final float[] y;
    public final yg0 h;
    public final r06 i;
    public final r06 j;
    public final boolean k;
    public final float[][] l;
    public final float[][] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final int q;
    public up9 r;
    public Gainmap s;
    public int t;
    public boolean u;
    public boolean v;

    static {
        uv4 uv4Var = r06.b;
        Object[] objArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}};
        g1h.a(4, objArr);
        w = r06.o(4, objArr);
        x = new float[]{1.0f, 1.0f, 1.0f, 0.0f, -0.1646f, 1.8814f, 1.4746f, -0.5714f, 0.0f};
        y = new float[]{1.1689f, 1.1689f, 1.1689f, 0.0f, -0.1881f, 2.1502f, 1.6853f, -0.653f, 0.0f};
    }

    public gi3(yg0 yg0Var, r06 r06Var, r06 r06Var2, boolean z) {
        super(1, z);
        this.h = yg0Var;
        this.i = r06Var;
        this.j = r06Var2;
        this.k = z;
        int[] iArr = {r06Var.size(), 16};
        Class cls = Float.TYPE;
        this.l = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        this.m = (float[][]) Array.newInstance((Class<?>) cls, r06Var2.size(), 16);
        this.n = qkf.g();
        this.o = qkf.g();
        this.p = new float[16];
        this.r = w;
        this.t = -1;
        int i = 9729;
        for (int i2 = 0; i2 < r06Var.size(); i2++) {
            i = Math.max(i, ((vy6) r06Var.get(i2)).c());
        }
        this.q = i;
    }

    public static gi3 j(Context context, up9 up9Var, List list, kq2 kq2Var, int i) {
        boolean h = kq2.h(kq2Var);
        boolean z = i == 2;
        yg0 k = k(context, h ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, h ? R.raw.fragment_shader_oetf_es3 : z ? R.raw.fragment_shader_transformation_sdr_oetf_es2 : list.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2);
        int i2 = kq2Var.c;
        if (h) {
            v2h.f(i2 == 7 || i2 == 6);
            k.i(i2, "uOutputColorTransfer");
        } else if (z) {
            v2h.f(i2 == 3 || i2 == 10);
            k.i(i2, "uOutputColorTransfer");
        }
        return new gi3(k, r06.q(up9Var), r06.q(list), h);
    }

    public static yg0 k(Context context, int i, int i2) {
        try {
            yg0 yg0Var = new yg0(context, i, i2);
            yg0Var.h("uTexTransformationMatrix", qkf.g());
            return yg0Var;
        } catch (IOException | p95 e) {
            throw new lie(e);
        }
    }

    public static gi3 l(yg0 yg0Var, kq2 kq2Var, kq2 kq2Var2, up9 up9Var) {
        boolean h = kq2.h(kq2Var);
        int i = kq2Var.a;
        boolean z = (i == 1 || i == 2) && kq2Var2.a == 6;
        int i2 = kq2Var2.c;
        if (h) {
            if (i2 == 3) {
                i2 = 10;
            }
            v2h.f(i2 == 1 || i2 == 10 || i2 == 6 || i2 == 7);
            yg0Var.i(i2, "uOutputColorTransfer");
        } else if (z) {
            v2h.f(i2 == 1 || i2 == 6 || i2 == 7);
            yg0Var.i(i2, "uOutputColorTransfer");
        } else {
            yg0Var.i(0, "uSdrWorkingColorSpace");
            v2h.f(i2 == 3 || i2 == 1);
            yg0Var.i(i2, "uOutputColorTransfer");
        }
        uv4 uv4Var = r06.b;
        return new gi3(yg0Var, up9Var, up9.e, h || z);
    }

    public static boolean n(float[][] fArr, float[][] fArr2) {
        boolean z = false;
        for (int i = 0; i < fArr.length; i++) {
            float[] fArr3 = fArr[i];
            float[] fArr4 = fArr2[i];
            if (!Arrays.equals(fArr3, fArr4)) {
                v2h.p("A 4x4 transformation matrix must have 16 elements", fArr4.length == 16);
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z = true;
            }
        }
        return z;
    }

    @Override // xi0
    public final x4b a(int i, int i2) {
        return klf.b(this.i, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xi0
    public final void h(int i, long j) {
        boolean z;
        boolean z2;
        int i2;
        float[] fArr;
        yg0 yg0Var = this.h;
        HashMap hashMap = (HashMap) yg0Var.f;
        r06 r06Var = this.j;
        int i3 = 1;
        int[] iArr = {r06Var.size(), 16};
        int i4 = 0;
        Class cls = Float.TYPE;
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        if (r06Var.size() > 0) {
            r06Var.get(0).getClass();
            mvd.f();
            return;
        }
        boolean n = n(this.m, fArr2);
        float[] fArr3 = this.o;
        if (n) {
            Matrix.setIdentityM(fArr3, 0);
            if (r06Var.size() > 0) {
                r06Var.get(0).getClass();
                mvd.f();
                return;
            }
            z = true;
        } else {
            z = false;
        }
        r06 r06Var2 = this.i;
        float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) cls, r06Var2.size(), 16);
        for (int i5 = 0; i5 < r06Var2.size(); i5++) {
            fArr4[i5] = ((vy6) r06Var2.get(i5)).b(j);
        }
        float[][] fArr5 = this.l;
        boolean n2 = n(fArr5, fArr4);
        int i6 = 3;
        float[] fArr6 = this.n;
        if (n2) {
            Matrix.setIdentityM(fArr6, 0);
            this.r = w;
            int length = fArr5.length;
            int i7 = 0;
            float[] fArr7 = fArr6;
            while (true) {
                float[] fArr8 = this.p;
                if (i7 >= length) {
                    z2 = z;
                    i2 = i3;
                    int i8 = i4;
                    fArr = fArr7;
                    Matrix.invertM(fArr8, i8, fArr, i8);
                    this.r = klf.d(fArr8, this.r);
                    break;
                }
                float[] fArr9 = fArr5[i7];
                Matrix.multiplyMM(fArr8, 0, fArr9, 0, fArr7, 0);
                i2 = i3;
                fArr = fArr7;
                System.arraycopy(fArr8, i4, fArr, i4, fArr8.length);
                up9 d = klf.d(fArr9, this.r);
                v2h.e("A polygon must have at least 3 vertices.", d.d >= i6 ? i2 : i4);
                int i9 = 4;
                p06 p06Var = new p06(4);
                p06Var.d(d);
                int i10 = i4;
                while (i10 < 6) {
                    float[] fArr10 = klf.a[i10];
                    up9 g = p06Var.g();
                    p06 p06Var2 = new p06(i9);
                    boolean z3 = z;
                    int i11 = 0;
                    while (i11 < g.d) {
                        float[] fArr11 = (float[]) g.get(i11);
                        int i12 = length;
                        float[] fArr12 = (float[]) g.get(((r6 + i11) - 1) % g.d);
                        if (klf.c(fArr11, fArr10)) {
                            if (!klf.c(fArr12, fArr10)) {
                                float[] a = klf.a(fArr10, fArr10, fArr12, fArr11);
                                if (!Arrays.equals(fArr11, a)) {
                                    p06Var2.c(a);
                                }
                            }
                            p06Var2.c(fArr11);
                        } else if (klf.c(fArr12, fArr10)) {
                            float[] a2 = klf.a(fArr10, fArr10, fArr12, fArr11);
                            if (!Arrays.equals(fArr12, a2)) {
                                p06Var2.c(a2);
                            }
                        }
                        i11++;
                        length = i12;
                    }
                    i10++;
                    p06Var = p06Var2;
                    z = z3;
                    i9 = 4;
                }
                z2 = z;
                int i13 = length;
                up9 g2 = p06Var.g();
                this.r = g2;
                if (g2.d < 3) {
                    break;
                }
                i7++;
                fArr7 = fArr;
                i3 = i2;
                z = z2;
                length = i13;
                i4 = 0;
                i6 = 3;
            }
            i4 = i2;
        } else {
            z2 = z;
            i2 = 1;
            fArr = fArr6;
        }
        int i14 = (z2 || i4 != 0) ? i2 : 0;
        if (this.r.d >= 3) {
            if (this.u && i14 == 0 && this.v) {
                return;
            }
            try {
                GLES20.glUseProgram(yg0Var.a);
                qkf.d();
                if (this.s != null) {
                    if (Build.VERSION.SDK_INT < 34) {
                        throw new IllegalStateException("Gainmaps not supported under API 34.");
                    }
                    yg0Var.j(this.t, i2, "uGainmapTexSampler");
                    u4.m(yg0Var, this.s);
                }
                int i15 = this.q;
                i95 i95Var = (i95) hashMap.get("uTexSampler");
                i95Var.getClass();
                i95Var.e = i;
                i95Var.f = false;
                i95Var.g = i15;
                yg0Var.h("uTransformationMatrix", fArr);
                i95 i95Var2 = (i95) hashMap.get("uRgbMatrix");
                if (i95Var2 != null) {
                    System.arraycopy(fArr3, 0, i95Var2.c, 0, fArr3.length);
                }
                up9 up9Var = this.r;
                float[] fArr13 = new float[up9Var.d << 2];
                for (int i16 = 0; i16 < up9Var.d; i16++) {
                    System.arraycopy(up9Var.get(i16), 0, fArr13, i16 << 2, 4);
                }
                yg0Var.f("aFramePosition", fArr13);
                yg0Var.b();
                GLES20.glDrawArrays(6, 0, this.r.d);
                qkf.d();
                this.v = true;
            } catch (p95 e) {
                throw new lie(e, j);
            }
        }
    }

    @Override // xi0
    public final boolean i() {
        return (this.v && this.u) ? false : true;
    }

    public final void m(Gainmap gainmap) {
        if (this.k) {
            Gainmap gainmap2 = this.s;
            if (gainmap2 != null && gainmap2.getGamma() == gainmap.getGamma() && gainmap2.getRatioMax() == gainmap.getRatioMax() && gainmap2.getRatioMin() == gainmap.getRatioMin() && gainmap2.getEpsilonHdr() == gainmap.getEpsilonHdr() && gainmap2.getEpsilonSdr() == gainmap.getEpsilonSdr() && gainmap2.getDisplayRatioForFullHdr() == gainmap.getDisplayRatioForFullHdr() && gainmap2.getMinDisplayRatioForHdrTransition() == gainmap.getMinDisplayRatioForHdrTransition() && gainmap2.getGainmapContents() == gainmap.getGainmapContents() && gainmap2.getGainmapContents().getGenerationId() == gainmap.getGainmapContents().getGenerationId()) {
                return;
            }
            this.v = false;
            this.s = gainmap;
            int i = this.t;
            if (i != -1) {
                Bitmap gainmapContents = gainmap.getGainmapContents();
                qkf.a(gainmapContents.getWidth(), gainmapContents.getHeight());
                qkf.b(3553, i, 9729);
                GLUtils.texImage2D(3553, 0, gainmapContents, 0);
                qkf.d();
                return;
            }
            Bitmap gainmapContents2 = gainmap.getGainmapContents();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            qkf.d();
            int i2 = iArr[0];
            qkf.a(gainmapContents2.getWidth(), gainmapContents2.getHeight());
            qkf.b(3553, i2, 9729);
            GLUtils.texImage2D(3553, 0, gainmapContents2, 0);
            qkf.d();
            this.t = i2;
        }
    }

    @Override // m95
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
                int i = this.t;
                if (i != -1) {
                    GLES20.glDeleteTextures(1, new int[]{i}, 0);
                    qkf.d();
                }
            } catch (p95 e) {
                throw new lie(e);
            }
        } catch (p95 e2) {
            throw new lie(e2);
        }
    }
}
