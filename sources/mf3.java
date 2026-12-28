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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mf3 extends ei0 {
    public static final oh9 w;
    public static final float[] x;
    public static final float[] y;
    public final fg0 h;
    public final dv5 i;
    public final dv5 j;
    public final boolean k;
    public final float[][] l;
    public final float[][] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final int q;
    public oh9 r;
    public Gainmap s;
    public int t;
    public boolean u;
    public boolean v;

    static {
        xr4 xr4Var = dv5.b;
        Object[] objArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}};
        oth.a(4, objArr);
        w = dv5.o(4, objArr);
        x = new float[]{1.0f, 1.0f, 1.0f, 0.0f, -0.1646f, 1.8814f, 1.4746f, -0.5714f, 0.0f};
        y = new float[]{1.1689f, 1.1689f, 1.1689f, 0.0f, -0.1881f, 2.1502f, 1.6853f, -0.653f, 0.0f};
    }

    public mf3(fg0 fg0Var, dv5 dv5Var, dv5 dv5Var2, boolean z) {
        super(1, z);
        this.h = fg0Var;
        this.i = dv5Var;
        this.j = dv5Var2;
        this.k = z;
        int[] iArr = {dv5Var.size(), 16};
        Class cls = Float.TYPE;
        this.l = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        this.m = (float[][]) Array.newInstance((Class<?>) cls, dv5Var2.size(), 16);
        this.n = ncg.g();
        this.o = ncg.g();
        this.p = new float[16];
        this.r = w;
        this.t = -1;
        int i = 9729;
        for (int i2 = 0; i2 < dv5Var.size(); i2++) {
            i = Math.max(i, ((ls6) dv5Var.get(i2)).c());
        }
        this.q = i;
    }

    public static mf3 j(Context context, oh9 oh9Var, List list, wn2 wn2Var, int i) {
        boolean h = wn2.h(wn2Var);
        boolean z = i == 2;
        fg0 k = k(context, h ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, h ? R.raw.fragment_shader_oetf_es3 : z ? R.raw.fragment_shader_transformation_sdr_oetf_es2 : list.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2);
        int i2 = wn2Var.c;
        if (h) {
            evh.f(i2 == 7 || i2 == 6);
            k.i(i2, "uOutputColorTransfer");
        } else if (z) {
            evh.f(i2 == 3 || i2 == 10);
            k.i(i2, "uOutputColorTransfer");
        }
        return new mf3(k, dv5.q(oh9Var), dv5.q(list), h);
    }

    public static fg0 k(Context context, int i, int i2) {
        try {
            fg0 fg0Var = new fg0(context, i, i2);
            fg0Var.h("uTexTransformationMatrix", ncg.g());
            return fg0Var;
        } catch (IOException | o55 e) {
            throw new laf(e);
        }
    }

    public static mf3 l(fg0 fg0Var, wn2 wn2Var, wn2 wn2Var2, oh9 oh9Var) {
        boolean h = wn2.h(wn2Var);
        int i = wn2Var.a;
        boolean z = (i == 1 || i == 2) && wn2Var2.a == 6;
        int i2 = wn2Var2.c;
        if (h) {
            if (i2 == 3) {
                i2 = 10;
            }
            evh.f(i2 == 1 || i2 == 10 || i2 == 6 || i2 == 7);
            fg0Var.i(i2, "uOutputColorTransfer");
        } else if (z) {
            evh.f(i2 == 1 || i2 == 6 || i2 == 7);
            fg0Var.i(i2, "uOutputColorTransfer");
        } else {
            fg0Var.i(0, "uSdrWorkingColorSpace");
            evh.f(i2 == 3 || i2 == 1);
            fg0Var.i(i2, "uOutputColorTransfer");
        }
        xr4 xr4Var = dv5.b;
        return new mf3(fg0Var, oh9Var, oh9.e, h || z);
    }

    public static boolean n(float[][] fArr, float[][] fArr2) {
        boolean z = false;
        for (int i = 0; i < fArr.length; i++) {
            float[] fArr3 = fArr[i];
            float[] fArr4 = fArr2[i];
            if (!Arrays.equals(fArr3, fArr4)) {
                evh.p("A 4x4 transformation matrix must have 16 elements", fArr4.length == 16);
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z = true;
            }
        }
        return z;
    }

    @Override // ei0
    public final vua a(int i, int i2) {
        return hdg.b(this.i, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ei0
    public final void h(int i, long j) {
        boolean z;
        boolean z2;
        int i2;
        float[] fArr;
        fg0 fg0Var = this.h;
        HashMap hashMap = (HashMap) fg0Var.f;
        dv5 dv5Var = this.j;
        int i3 = 1;
        int[] iArr = {dv5Var.size(), 16};
        int i4 = 0;
        Class cls = Float.TYPE;
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        if (dv5Var.size() > 0) {
            dv5Var.get(0).getClass();
            wte.g();
            return;
        }
        boolean n = n(this.m, fArr2);
        float[] fArr3 = this.o;
        if (n) {
            Matrix.setIdentityM(fArr3, 0);
            if (dv5Var.size() > 0) {
                dv5Var.get(0).getClass();
                wte.g();
                return;
            }
            z = true;
        } else {
            z = false;
        }
        dv5 dv5Var2 = this.i;
        float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) cls, dv5Var2.size(), 16);
        for (int i5 = 0; i5 < dv5Var2.size(); i5++) {
            fArr4[i5] = ((ls6) dv5Var2.get(i5)).b(j);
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
                    this.r = hdg.d(fArr8, this.r);
                    break;
                }
                float[] fArr9 = fArr5[i7];
                Matrix.multiplyMM(fArr8, 0, fArr9, 0, fArr7, 0);
                i2 = i3;
                fArr = fArr7;
                System.arraycopy(fArr8, i4, fArr, i4, fArr8.length);
                oh9 d = hdg.d(fArr9, this.r);
                evh.e("A polygon must have at least 3 vertices.", d.d >= i6 ? i2 : i4);
                int i9 = 4;
                bv5 bv5Var = new bv5(4);
                bv5Var.d(d);
                int i10 = i4;
                while (i10 < 6) {
                    float[] fArr10 = hdg.a[i10];
                    oh9 g = bv5Var.g();
                    bv5 bv5Var2 = new bv5(i9);
                    boolean z3 = z;
                    int i11 = 0;
                    while (i11 < g.d) {
                        float[] fArr11 = (float[]) g.get(i11);
                        int i12 = length;
                        float[] fArr12 = (float[]) g.get(((r6 + i11) - 1) % g.d);
                        if (hdg.c(fArr11, fArr10)) {
                            if (!hdg.c(fArr12, fArr10)) {
                                float[] a = hdg.a(fArr10, fArr10, fArr12, fArr11);
                                if (!Arrays.equals(fArr11, a)) {
                                    bv5Var2.c(a);
                                }
                            }
                            bv5Var2.c(fArr11);
                        } else if (hdg.c(fArr12, fArr10)) {
                            float[] a2 = hdg.a(fArr10, fArr10, fArr12, fArr11);
                            if (!Arrays.equals(fArr12, a2)) {
                                bv5Var2.c(a2);
                            }
                        }
                        i11++;
                        length = i12;
                    }
                    i10++;
                    bv5Var = bv5Var2;
                    z = z3;
                    i9 = 4;
                }
                z2 = z;
                int i13 = length;
                oh9 g2 = bv5Var.g();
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
                GLES20.glUseProgram(fg0Var.a);
                ncg.d();
                if (this.s != null) {
                    if (Build.VERSION.SDK_INT < 34) {
                        throw new IllegalStateException("Gainmaps not supported under API 34.");
                    }
                    fg0Var.j(this.t, i2, "uGainmapTexSampler");
                    u4.s(fg0Var, this.s);
                }
                int i15 = this.q;
                h55 h55Var = (h55) hashMap.get("uTexSampler");
                h55Var.getClass();
                h55Var.e = i;
                h55Var.f = false;
                h55Var.g = i15;
                fg0Var.h("uTransformationMatrix", fArr);
                h55 h55Var2 = (h55) hashMap.get("uRgbMatrix");
                if (h55Var2 != null) {
                    System.arraycopy(fArr3, 0, h55Var2.c, 0, fArr3.length);
                }
                oh9 oh9Var = this.r;
                float[] fArr13 = new float[oh9Var.d << 2];
                for (int i16 = 0; i16 < oh9Var.d; i16++) {
                    System.arraycopy(oh9Var.get(i16), 0, fArr13, i16 << 2, 4);
                }
                fg0Var.f("aFramePosition", fArr13);
                fg0Var.b();
                GLES20.glDrawArrays(6, 0, this.r.d);
                ncg.d();
                this.v = true;
            } catch (o55 e) {
                throw new laf(e, j);
            }
        }
    }

    @Override // ei0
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
                ncg.a(gainmapContents.getWidth(), gainmapContents.getHeight());
                ncg.b(3553, i, 9729);
                GLUtils.texImage2D(3553, 0, gainmapContents, 0);
                ncg.d();
                return;
            }
            Bitmap gainmapContents2 = gainmap.getGainmapContents();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            ncg.d();
            int i2 = iArr[0];
            ncg.a(gainmapContents2.getWidth(), gainmapContents2.getHeight());
            ncg.b(3553, i2, 9729);
            GLUtils.texImage2D(3553, 0, gainmapContents2, 0);
            ncg.d();
            this.t = i2;
        }
    }

    @Override // l55
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
                int i = this.t;
                if (i != -1) {
                    GLES20.glDeleteTextures(1, new int[]{i}, 0);
                    ncg.d();
                }
            } catch (o55 e) {
                throw new laf(e);
            }
        } catch (o55 e2) {
            throw new laf(e2);
        }
    }
}
