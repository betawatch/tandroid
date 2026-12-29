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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nf3 extends ei0 {
    public static final gj9 w;
    public static final float[] x;
    public static final float[] y;
    public final fg0 h;
    public final fv5 i;
    public final fv5 j;
    public final boolean k;
    public final float[][] l;
    public final float[][] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final int q;
    public gj9 r;
    public Gainmap s;
    public int t;
    public boolean u;
    public boolean v;

    static {
        yr4 yr4Var = fv5.b;
        Object[] objArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}};
        fxh.a(4, objArr);
        w = fv5.o(4, objArr);
        x = new float[]{1.0f, 1.0f, 1.0f, 0.0f, -0.1646f, 1.8814f, 1.4746f, -0.5714f, 0.0f};
        y = new float[]{1.1689f, 1.1689f, 1.1689f, 0.0f, -0.1881f, 2.1502f, 1.6853f, -0.653f, 0.0f};
    }

    public nf3(fg0 fg0Var, fv5 fv5Var, fv5 fv5Var2, boolean z) {
        super(1, z);
        this.h = fg0Var;
        this.i = fv5Var;
        this.j = fv5Var2;
        this.k = z;
        int[] iArr = {fv5Var.size(), 16};
        Class cls = Float.TYPE;
        this.l = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        this.m = (float[][]) Array.newInstance((Class<?>) cls, fv5Var2.size(), 16);
        this.n = agg.g();
        this.o = agg.g();
        this.p = new float[16];
        this.r = w;
        this.t = -1;
        int i = 9729;
        for (int i2 = 0; i2 < fv5Var.size(); i2++) {
            i = Math.max(i, ((st6) fv5Var.get(i2)).c());
        }
        this.q = i;
    }

    public static nf3 j(Context context, gj9 gj9Var, List list, xn2 xn2Var, int i) {
        boolean h = xn2.h(xn2Var);
        boolean z = i == 2;
        fg0 k = k(context, h ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, h ? R.raw.fragment_shader_oetf_es3 : z ? R.raw.fragment_shader_transformation_sdr_oetf_es2 : list.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2);
        int i2 = xn2Var.c;
        if (h) {
            wyh.f(i2 == 7 || i2 == 6);
            k.i(i2, "uOutputColorTransfer");
        } else if (z) {
            wyh.f(i2 == 3 || i2 == 10);
            k.i(i2, "uOutputColorTransfer");
        }
        return new nf3(k, fv5.q(gj9Var), fv5.q(list), h);
    }

    public static fg0 k(Context context, int i, int i2) {
        try {
            fg0 fg0Var = new fg0(context, i, i2);
            fg0Var.h("uTexTransformationMatrix", agg.g());
            return fg0Var;
        } catch (IOException | p55 e) {
            throw new hef(e);
        }
    }

    public static nf3 l(fg0 fg0Var, xn2 xn2Var, xn2 xn2Var2, gj9 gj9Var) {
        boolean h = xn2.h(xn2Var);
        int i = xn2Var.a;
        boolean z = (i == 1 || i == 2) && xn2Var2.a == 6;
        int i2 = xn2Var2.c;
        if (h) {
            if (i2 == 3) {
                i2 = 10;
            }
            wyh.f(i2 == 1 || i2 == 10 || i2 == 6 || i2 == 7);
            fg0Var.i(i2, "uOutputColorTransfer");
        } else if (z) {
            wyh.f(i2 == 1 || i2 == 6 || i2 == 7);
            fg0Var.i(i2, "uOutputColorTransfer");
        } else {
            fg0Var.i(0, "uSdrWorkingColorSpace");
            wyh.f(i2 == 3 || i2 == 1);
            fg0Var.i(i2, "uOutputColorTransfer");
        }
        yr4 yr4Var = fv5.b;
        return new nf3(fg0Var, gj9Var, gj9.e, h || z);
    }

    public static boolean n(float[][] fArr, float[][] fArr2) {
        boolean z = false;
        for (int i = 0; i < fArr.length; i++) {
            float[] fArr3 = fArr[i];
            float[] fArr4 = fArr2[i];
            if (!Arrays.equals(fArr3, fArr4)) {
                wyh.p("A 4x4 transformation matrix must have 16 elements", fArr4.length == 16);
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z = true;
            }
        }
        return z;
    }

    @Override // ei0
    public final pwa a(int i, int i2) {
        return zgg.b(this.i, i, i2);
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
        fv5 fv5Var = this.j;
        int i3 = 1;
        int[] iArr = {fv5Var.size(), 16};
        int i4 = 0;
        Class cls = Float.TYPE;
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        if (fv5Var.size() > 0) {
            fv5Var.get(0).getClass();
            cze.e();
            return;
        }
        boolean n = n(this.m, fArr2);
        float[] fArr3 = this.o;
        if (n) {
            Matrix.setIdentityM(fArr3, 0);
            if (fv5Var.size() > 0) {
                fv5Var.get(0).getClass();
                cze.e();
                return;
            }
            z = true;
        } else {
            z = false;
        }
        fv5 fv5Var2 = this.i;
        float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) cls, fv5Var2.size(), 16);
        for (int i5 = 0; i5 < fv5Var2.size(); i5++) {
            fArr4[i5] = ((st6) fv5Var2.get(i5)).b(j);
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
                    this.r = zgg.d(fArr8, this.r);
                    break;
                }
                float[] fArr9 = fArr5[i7];
                Matrix.multiplyMM(fArr8, 0, fArr9, 0, fArr7, 0);
                i2 = i3;
                fArr = fArr7;
                System.arraycopy(fArr8, i4, fArr, i4, fArr8.length);
                gj9 d = zgg.d(fArr9, this.r);
                wyh.e("A polygon must have at least 3 vertices.", d.d >= i6 ? i2 : i4);
                int i9 = 4;
                dv5 dv5Var = new dv5(4);
                dv5Var.d(d);
                int i10 = i4;
                while (i10 < 6) {
                    float[] fArr10 = zgg.a[i10];
                    gj9 g = dv5Var.g();
                    dv5 dv5Var2 = new dv5(i9);
                    boolean z3 = z;
                    int i11 = 0;
                    while (i11 < g.d) {
                        float[] fArr11 = (float[]) g.get(i11);
                        int i12 = length;
                        float[] fArr12 = (float[]) g.get(((r6 + i11) - 1) % g.d);
                        if (zgg.c(fArr11, fArr10)) {
                            if (!zgg.c(fArr12, fArr10)) {
                                float[] a = zgg.a(fArr10, fArr10, fArr12, fArr11);
                                if (!Arrays.equals(fArr11, a)) {
                                    dv5Var2.c(a);
                                }
                            }
                            dv5Var2.c(fArr11);
                        } else if (zgg.c(fArr12, fArr10)) {
                            float[] a2 = zgg.a(fArr10, fArr10, fArr12, fArr11);
                            if (!Arrays.equals(fArr12, a2)) {
                                dv5Var2.c(a2);
                            }
                        }
                        i11++;
                        length = i12;
                    }
                    i10++;
                    dv5Var = dv5Var2;
                    z = z3;
                    i9 = 4;
                }
                z2 = z;
                int i13 = length;
                gj9 g2 = dv5Var.g();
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
                agg.d();
                if (this.s != null) {
                    if (Build.VERSION.SDK_INT < 34) {
                        throw new IllegalStateException("Gainmaps not supported under API 34.");
                    }
                    fg0Var.j(this.t, i2, "uGainmapTexSampler");
                    u4.s(fg0Var, this.s);
                }
                int i15 = this.q;
                i55 i55Var = (i55) hashMap.get("uTexSampler");
                i55Var.getClass();
                i55Var.e = i;
                i55Var.f = false;
                i55Var.g = i15;
                fg0Var.h("uTransformationMatrix", fArr);
                i55 i55Var2 = (i55) hashMap.get("uRgbMatrix");
                if (i55Var2 != null) {
                    System.arraycopy(fArr3, 0, i55Var2.c, 0, fArr3.length);
                }
                gj9 gj9Var = this.r;
                float[] fArr13 = new float[gj9Var.d << 2];
                for (int i16 = 0; i16 < gj9Var.d; i16++) {
                    System.arraycopy(gj9Var.get(i16), 0, fArr13, i16 << 2, 4);
                }
                fg0Var.f("aFramePosition", fArr13);
                fg0Var.b();
                GLES20.glDrawArrays(6, 0, this.r.d);
                agg.d();
                this.v = true;
            } catch (p55 e) {
                throw new hef(e, j);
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
                agg.a(gainmapContents.getWidth(), gainmapContents.getHeight());
                agg.b(3553, i, 9729);
                GLUtils.texImage2D(3553, 0, gainmapContents, 0);
                agg.d();
                return;
            }
            Bitmap gainmapContents2 = gainmap.getGainmapContents();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            agg.d();
            int i2 = iArr[0];
            agg.a(gainmapContents2.getWidth(), gainmapContents2.getHeight());
            agg.b(3553, i2, 9729);
            GLUtils.texImage2D(3553, 0, gainmapContents2, 0);
            agg.d();
            this.t = i2;
        }
    }

    @Override // m55
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
                int i = this.t;
                if (i != -1) {
                    GLES20.glDeleteTextures(1, new int[]{i}, 0);
                    agg.d();
                }
            } catch (p55 e) {
                throw new hef(e);
            }
        } catch (p55 e2) {
            throw new hef(e2);
        }
    }
}
