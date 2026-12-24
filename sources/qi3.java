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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qi3 extends aj0 {
    public static final zq9 w;
    public static final float[] x;
    public static final float[] y;
    public final bh0 h;
    public final b16 i;
    public final b16 j;
    public final boolean k;
    public final float[][] l;
    public final float[][] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final int q;
    public zq9 r;
    public Gainmap s;
    public int t;
    public boolean u;
    public boolean v;

    static {
        bw4 bw4Var = b16.b;
        Object[] objArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}};
        ljf.a(4, objArr);
        w = b16.o(4, objArr);
        x = new float[]{1.0f, 1.0f, 1.0f, 0.0f, -0.1646f, 1.8814f, 1.4746f, -0.5714f, 0.0f};
        y = new float[]{1.1689f, 1.1689f, 1.1689f, 0.0f, -0.1881f, 2.1502f, 1.6853f, -0.653f, 0.0f};
    }

    public qi3(bh0 bh0Var, b16 b16Var, b16 b16Var2, boolean z) {
        super(1, z);
        this.h = bh0Var;
        this.i = b16Var;
        this.j = b16Var2;
        this.k = z;
        int[] iArr = {b16Var.size(), 16};
        Class cls = Float.TYPE;
        this.l = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        this.m = (float[][]) Array.newInstance((Class<?>) cls, b16Var2.size(), 16);
        this.n = q2e.g();
        this.o = q2e.g();
        this.p = new float[16];
        this.r = w;
        this.t = -1;
        int i = 9729;
        for (int i2 = 0; i2 < b16Var.size(); i2++) {
            i = Math.max(i, ((rz6) b16Var.get(i2)).c());
        }
        this.q = i;
    }

    public static qi3 j(Context context, zq9 zq9Var, List list, tq2 tq2Var, int i) {
        boolean h = tq2.h(tq2Var);
        boolean z = i == 2;
        bh0 k = k(context, h ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, h ? R.raw.fragment_shader_oetf_es3 : z ? R.raw.fragment_shader_transformation_sdr_oetf_es2 : list.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2);
        int i2 = tq2Var.c;
        if (h) {
            alf.f(i2 == 7 || i2 == 6);
            k.i(i2, "uOutputColorTransfer");
        } else if (z) {
            alf.f(i2 == 3 || i2 == 10);
            k.i(i2, "uOutputColorTransfer");
        }
        return new qi3(k, b16.q(zq9Var), b16.q(list), h);
    }

    public static bh0 k(Context context, int i, int i2) {
        try {
            bh0 bh0Var = new bh0(context, i, i2);
            bh0Var.h("uTexTransformationMatrix", q2e.g());
            return bh0Var;
        } catch (IOException | w95 e) {
            throw new v0d(e);
        }
    }

    public static qi3 l(bh0 bh0Var, tq2 tq2Var, tq2 tq2Var2, zq9 zq9Var) {
        boolean h = tq2.h(tq2Var);
        int i = tq2Var.a;
        boolean z = (i == 1 || i == 2) && tq2Var2.a == 6;
        int i2 = tq2Var2.c;
        if (h) {
            if (i2 == 3) {
                i2 = 10;
            }
            alf.f(i2 == 1 || i2 == 10 || i2 == 6 || i2 == 7);
            bh0Var.i(i2, "uOutputColorTransfer");
        } else if (z) {
            alf.f(i2 == 1 || i2 == 6 || i2 == 7);
            bh0Var.i(i2, "uOutputColorTransfer");
        } else {
            bh0Var.i(0, "uSdrWorkingColorSpace");
            alf.f(i2 == 3 || i2 == 1);
            bh0Var.i(i2, "uOutputColorTransfer");
        }
        bw4 bw4Var = b16.b;
        return new qi3(bh0Var, zq9Var, zq9.e, h || z);
    }

    public static boolean n(float[][] fArr, float[][] fArr2) {
        boolean z = false;
        for (int i = 0; i < fArr.length; i++) {
            float[] fArr3 = fArr[i];
            float[] fArr4 = fArr2[i];
            if (!Arrays.equals(fArr3, fArr4)) {
                alf.p("A 4x4 transformation matrix must have 16 elements", fArr4.length == 16);
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z = true;
            }
        }
        return z;
    }

    @Override // aj0
    public final d6b a(int i, int i2) {
        return o3e.b(this.i, i, i2);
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
        b16 b16Var = this.j;
        int i3 = 1;
        int[] iArr = {b16Var.size(), 16};
        int i4 = 0;
        Class cls = Float.TYPE;
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        if (b16Var.size() > 0) {
            b16Var.get(0).getClass();
            w5c.o();
            return;
        }
        boolean n = n(this.m, fArr2);
        float[] fArr3 = this.o;
        if (n) {
            Matrix.setIdentityM(fArr3, 0);
            if (b16Var.size() > 0) {
                b16Var.get(0).getClass();
                w5c.o();
                return;
            }
            z = true;
        } else {
            z = false;
        }
        b16 b16Var2 = this.i;
        float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) cls, b16Var2.size(), 16);
        for (int i5 = 0; i5 < b16Var2.size(); i5++) {
            fArr4[i5] = ((rz6) b16Var2.get(i5)).b(j);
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
                    this.r = o3e.d(fArr8, this.r);
                    break;
                }
                float[] fArr9 = fArr5[i7];
                Matrix.multiplyMM(fArr8, 0, fArr9, 0, fArr7, 0);
                i2 = i3;
                fArr = fArr7;
                System.arraycopy(fArr8, i4, fArr, i4, fArr8.length);
                zq9 d = o3e.d(fArr9, this.r);
                alf.e("A polygon must have at least 3 vertices.", d.d >= i6 ? i2 : i4);
                int i9 = 4;
                z06 z06Var = new z06(4);
                z06Var.d(d);
                int i10 = i4;
                while (i10 < 6) {
                    float[] fArr10 = o3e.a[i10];
                    zq9 g = z06Var.g();
                    z06 z06Var2 = new z06(i9);
                    boolean z3 = z;
                    int i11 = 0;
                    while (i11 < g.d) {
                        float[] fArr11 = (float[]) g.get(i11);
                        int i12 = length;
                        float[] fArr12 = (float[]) g.get(((r6 + i11) - 1) % g.d);
                        if (o3e.c(fArr11, fArr10)) {
                            if (!o3e.c(fArr12, fArr10)) {
                                float[] a = o3e.a(fArr10, fArr10, fArr12, fArr11);
                                if (!Arrays.equals(fArr11, a)) {
                                    z06Var2.c(a);
                                }
                            }
                            z06Var2.c(fArr11);
                        } else if (o3e.c(fArr12, fArr10)) {
                            float[] a2 = o3e.a(fArr10, fArr10, fArr12, fArr11);
                            if (!Arrays.equals(fArr12, a2)) {
                                z06Var2.c(a2);
                            }
                        }
                        i11++;
                        length = i12;
                    }
                    i10++;
                    z06Var = z06Var2;
                    z = z3;
                    i9 = 4;
                }
                z2 = z;
                int i13 = length;
                zq9 g2 = z06Var.g();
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
                q2e.d();
                if (this.s != null) {
                    if (Build.VERSION.SDK_INT < 34) {
                        throw new IllegalStateException("Gainmaps not supported under API 34.");
                    }
                    bh0Var.j(this.t, i2, "uGainmapTexSampler");
                    u4.m(bh0Var, this.s);
                }
                int i15 = this.q;
                p95 p95Var = (p95) hashMap.get("uTexSampler");
                p95Var.getClass();
                p95Var.e = i;
                p95Var.f = false;
                p95Var.g = i15;
                bh0Var.h("uTransformationMatrix", fArr);
                p95 p95Var2 = (p95) hashMap.get("uRgbMatrix");
                if (p95Var2 != null) {
                    System.arraycopy(fArr3, 0, p95Var2.c, 0, fArr3.length);
                }
                zq9 zq9Var = this.r;
                float[] fArr13 = new float[zq9Var.d << 2];
                for (int i16 = 0; i16 < zq9Var.d; i16++) {
                    System.arraycopy(zq9Var.get(i16), 0, fArr13, i16 << 2, 4);
                }
                bh0Var.f("aFramePosition", fArr13);
                bh0Var.b();
                GLES20.glDrawArrays(6, 0, this.r.d);
                q2e.d();
                this.v = true;
            } catch (w95 e) {
                throw new v0d(e, j);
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
                q2e.a(gainmapContents.getWidth(), gainmapContents.getHeight());
                q2e.b(3553, i, 9729);
                GLUtils.texImage2D(3553, 0, gainmapContents, 0);
                q2e.d();
                return;
            }
            Bitmap gainmapContents2 = gainmap.getGainmapContents();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            q2e.d();
            int i2 = iArr[0];
            q2e.a(gainmapContents2.getWidth(), gainmapContents2.getHeight());
            q2e.b(3553, i2, 9729);
            GLUtils.texImage2D(3553, 0, gainmapContents2, 0);
            q2e.d();
            this.t = i2;
        }
    }

    @Override // t95
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
                int i = this.t;
                if (i != -1) {
                    GLES20.glDeleteTextures(1, new int[]{i}, 0);
                    q2e.d();
                }
            } catch (w95 e) {
                throw new v0d(e);
            }
        } catch (w95 e2) {
            throw new v0d(e2);
        }
    }
}
