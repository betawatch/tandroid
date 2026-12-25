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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class oi3 extends aj0 {
    public static final zp9 w;
    public static final float[] x;
    public static final float[] y;
    public final bh0 h;
    public final x06 i;
    public final x06 j;
    public final boolean k;
    public final float[][] l;
    public final float[][] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final int q;
    public zp9 r;
    public Gainmap s;
    public int t;
    public boolean u;
    public boolean v;

    static {
        zv4 zv4Var = x06.b;
        Object[] objArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}};
        fif.a(4, objArr);
        w = x06.o(4, objArr);
        x = new float[]{1.0f, 1.0f, 1.0f, 0.0f, -0.1646f, 1.8814f, 1.4746f, -0.5714f, 0.0f};
        y = new float[]{1.1689f, 1.1689f, 1.1689f, 0.0f, -0.1881f, 2.1502f, 1.6853f, -0.653f, 0.0f};
    }

    public oi3(bh0 bh0Var, x06 x06Var, x06 x06Var2, boolean z) {
        super(1, z);
        this.h = bh0Var;
        this.i = x06Var;
        this.j = x06Var2;
        this.k = z;
        int[] iArr = {x06Var.size(), 16};
        Class cls = Float.TYPE;
        this.l = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        this.m = (float[][]) Array.newInstance((Class<?>) cls, x06Var2.size(), 16);
        this.n = i1e.g();
        this.o = i1e.g();
        this.p = new float[16];
        this.r = w;
        this.t = -1;
        int i = 9729;
        for (int i2 = 0; i2 < x06Var.size(); i2++) {
            i = Math.max(i, ((cz6) x06Var.get(i2)).c());
        }
        this.q = i;
    }

    public static oi3 j(Context context, zp9 zp9Var, List list, rq2 rq2Var, int i) {
        boolean h = rq2.h(rq2Var);
        boolean z = i == 2;
        bh0 k = k(context, h ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, h ? R.raw.fragment_shader_oetf_es3 : z ? R.raw.fragment_shader_transformation_sdr_oetf_es2 : list.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2);
        int i2 = rq2Var.c;
        if (h) {
            tjf.f(i2 == 7 || i2 == 6);
            k.i(i2, "uOutputColorTransfer");
        } else if (z) {
            tjf.f(i2 == 3 || i2 == 10);
            k.i(i2, "uOutputColorTransfer");
        }
        return new oi3(k, x06.q(zp9Var), x06.q(list), h);
    }

    public static bh0 k(Context context, int i, int i2) {
        try {
            bh0 bh0Var = new bh0(context, i, i2);
            bh0Var.h("uTexTransformationMatrix", i1e.g());
            return bh0Var;
        } catch (IOException | u95 e) {
            throw new jzc(e);
        }
    }

    public static oi3 l(bh0 bh0Var, rq2 rq2Var, rq2 rq2Var2, zp9 zp9Var) {
        boolean h = rq2.h(rq2Var);
        int i = rq2Var.a;
        boolean z = (i == 1 || i == 2) && rq2Var2.a == 6;
        int i2 = rq2Var2.c;
        if (h) {
            if (i2 == 3) {
                i2 = 10;
            }
            tjf.f(i2 == 1 || i2 == 10 || i2 == 6 || i2 == 7);
            bh0Var.i(i2, "uOutputColorTransfer");
        } else if (z) {
            tjf.f(i2 == 1 || i2 == 6 || i2 == 7);
            bh0Var.i(i2, "uOutputColorTransfer");
        } else {
            bh0Var.i(0, "uSdrWorkingColorSpace");
            tjf.f(i2 == 3 || i2 == 1);
            bh0Var.i(i2, "uOutputColorTransfer");
        }
        zv4 zv4Var = x06.b;
        return new oi3(bh0Var, zp9Var, zp9.e, h || z);
    }

    public static boolean n(float[][] fArr, float[][] fArr2) {
        boolean z = false;
        for (int i = 0; i < fArr.length; i++) {
            float[] fArr3 = fArr[i];
            float[] fArr4 = fArr2[i];
            if (!Arrays.equals(fArr3, fArr4)) {
                tjf.p("A 4x4 transformation matrix must have 16 elements", fArr4.length == 16);
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z = true;
            }
        }
        return z;
    }

    @Override // aj0
    public final e5b a(int i, int i2) {
        return h2e.b(this.i, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aj0
    public final void h(int i, long j) {
        boolean z;
        boolean z2;
        int i2;
        float[] fArr;
        bh0 bh0Var = this.h;
        HashMap hashMap = (HashMap) bh0Var.f;
        x06 x06Var = this.j;
        int i3 = 1;
        int[] iArr = {x06Var.size(), 16};
        int i4 = 0;
        Class cls = Float.TYPE;
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        if (x06Var.size() > 0) {
            x06Var.get(0).getClass();
            qac.n();
            return;
        }
        boolean n = n(this.m, fArr2);
        float[] fArr3 = this.o;
        if (n) {
            Matrix.setIdentityM(fArr3, 0);
            if (x06Var.size() > 0) {
                x06Var.get(0).getClass();
                qac.n();
                return;
            }
            z = true;
        } else {
            z = false;
        }
        x06 x06Var2 = this.i;
        float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) cls, x06Var2.size(), 16);
        for (int i5 = 0; i5 < x06Var2.size(); i5++) {
            fArr4[i5] = ((cz6) x06Var2.get(i5)).b(j);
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
                    this.r = h2e.d(fArr8, this.r);
                    break;
                }
                float[] fArr9 = fArr5[i7];
                Matrix.multiplyMM(fArr8, 0, fArr9, 0, fArr7, 0);
                i2 = i3;
                fArr = fArr7;
                System.arraycopy(fArr8, i4, fArr, i4, fArr8.length);
                zp9 d = h2e.d(fArr9, this.r);
                tjf.e("A polygon must have at least 3 vertices.", d.d >= i6 ? i2 : i4);
                int i9 = 4;
                v06 v06Var = new v06(4);
                v06Var.d(d);
                int i10 = i4;
                while (i10 < 6) {
                    float[] fArr10 = h2e.a[i10];
                    zp9 g = v06Var.g();
                    v06 v06Var2 = new v06(i9);
                    boolean z3 = z;
                    int i11 = 0;
                    while (i11 < g.d) {
                        float[] fArr11 = (float[]) g.get(i11);
                        int i12 = length;
                        float[] fArr12 = (float[]) g.get(((r6 + i11) - 1) % g.d);
                        if (h2e.c(fArr11, fArr10)) {
                            if (!h2e.c(fArr12, fArr10)) {
                                float[] a = h2e.a(fArr10, fArr10, fArr12, fArr11);
                                if (!Arrays.equals(fArr11, a)) {
                                    v06Var2.c(a);
                                }
                            }
                            v06Var2.c(fArr11);
                        } else if (h2e.c(fArr12, fArr10)) {
                            float[] a2 = h2e.a(fArr10, fArr10, fArr12, fArr11);
                            if (!Arrays.equals(fArr12, a2)) {
                                v06Var2.c(a2);
                            }
                        }
                        i11++;
                        length = i12;
                    }
                    i10++;
                    v06Var = v06Var2;
                    z = z3;
                    i9 = 4;
                }
                z2 = z;
                int i13 = length;
                zp9 g2 = v06Var.g();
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
                GLES20.glUseProgram(bh0Var.a);
                i1e.d();
                if (this.s != null) {
                    if (Build.VERSION.SDK_INT < 34) {
                        throw new IllegalStateException("Gainmaps not supported under API 34.");
                    }
                    bh0Var.j(this.t, i2, "uGainmapTexSampler");
                    u4.m(bh0Var, this.s);
                }
                int i15 = this.q;
                n95 n95Var = (n95) hashMap.get("uTexSampler");
                n95Var.getClass();
                n95Var.e = i;
                n95Var.f = false;
                n95Var.g = i15;
                bh0Var.h("uTransformationMatrix", fArr);
                n95 n95Var2 = (n95) hashMap.get("uRgbMatrix");
                if (n95Var2 != null) {
                    System.arraycopy(fArr3, 0, n95Var2.c, 0, fArr3.length);
                }
                zp9 zp9Var = this.r;
                float[] fArr13 = new float[zp9Var.d << 2];
                for (int i16 = 0; i16 < zp9Var.d; i16++) {
                    System.arraycopy(zp9Var.get(i16), 0, fArr13, i16 << 2, 4);
                }
                bh0Var.f("aFramePosition", fArr13);
                bh0Var.b();
                GLES20.glDrawArrays(6, 0, this.r.d);
                i1e.d();
                this.v = true;
            } catch (u95 e) {
                throw new jzc(e, j);
            }
        }
    }

    @Override // aj0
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
                i1e.a(gainmapContents.getWidth(), gainmapContents.getHeight());
                i1e.b(3553, i, 9729);
                GLUtils.texImage2D(3553, 0, gainmapContents, 0);
                i1e.d();
                return;
            }
            Bitmap gainmapContents2 = gainmap.getGainmapContents();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            i1e.d();
            int i2 = iArr[0];
            i1e.a(gainmapContents2.getWidth(), gainmapContents2.getHeight());
            i1e.b(3553, i2, 9729);
            GLUtils.texImage2D(3553, 0, gainmapContents2, 0);
            i1e.d();
            this.t = i2;
        }
    }

    @Override // r95
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
                int i = this.t;
                if (i != -1) {
                    GLES20.glDeleteTextures(1, new int[]{i}, 0);
                    i1e.d();
                }
            } catch (u95 e) {
                throw new jzc(e);
            }
        } catch (u95 e2) {
            throw new jzc(e2);
        }
    }
}
