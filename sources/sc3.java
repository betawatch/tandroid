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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sc3 extends xh0 {
    public static final da9 w;
    public static final float[] x;
    public static final float[] y;
    public final yf0 h;
    public final xp5 i;
    public final xp5 j;
    public final boolean k;
    public final float[][] l;
    public final float[][] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final int q;
    public da9 r;
    public Gainmap s;
    public int t;
    public boolean u;
    public boolean v;

    static {
        sn4 sn4Var = xp5.b;
        Object[] objArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}};
        s5i.a(4, objArr);
        w = xp5.o(4, objArr);
        x = new float[]{1.0f, 1.0f, 1.0f, 0.0f, -0.1646f, 1.8814f, 1.4746f, -0.5714f, 0.0f};
        y = new float[]{1.1689f, 1.1689f, 1.1689f, 0.0f, -0.1881f, 2.1502f, 1.6853f, -0.653f, 0.0f};
    }

    public sc3(yf0 yf0Var, xp5 xp5Var, xp5 xp5Var2, boolean z) {
        super(1, z);
        this.h = yf0Var;
        this.i = xp5Var;
        this.j = xp5Var2;
        this.k = z;
        int[] iArr = {xp5Var.size(), 16};
        Class cls = Float.TYPE;
        this.l = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        this.m = (float[][]) Array.newInstance((Class<?>) cls, xp5Var2.size(), 16);
        this.n = kng.g();
        this.o = kng.g();
        this.p = new float[16];
        this.r = w;
        this.t = -1;
        int i = 9729;
        for (int i2 = 0; i2 < xp5Var.size(); i2++) {
            i = Math.max(i, ((rn6) xp5Var.get(i2)).c());
        }
        this.q = i;
    }

    public static sc3 j(Context context, da9 da9Var, List list, nl2 nl2Var, int i) {
        boolean h = nl2.h(nl2Var);
        boolean z = i == 2;
        yf0 k = k(context, h ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, h ? R.raw.fragment_shader_oetf_es3 : z ? R.raw.fragment_shader_transformation_sdr_oetf_es2 : list.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2);
        int i2 = nl2Var.c;
        if (h) {
            d7i.f(i2 == 7 || i2 == 6);
            k.i(i2, "uOutputColorTransfer");
        } else if (z) {
            d7i.f(i2 == 3 || i2 == 10);
            k.i(i2, "uOutputColorTransfer");
        }
        return new sc3(k, xp5.q(da9Var), xp5.q(list), h);
    }

    public static yf0 k(Context context, int i, int i2) {
        try {
            yf0 yf0Var = new yf0(context, i, i2);
            yf0Var.h("uTexTransformationMatrix", kng.g());
            return yf0Var;
        } catch (IOException | z05 e) {
            throw new kmf(e);
        }
    }

    public static sc3 l(yf0 yf0Var, nl2 nl2Var, nl2 nl2Var2, da9 da9Var) {
        boolean h = nl2.h(nl2Var);
        int i = nl2Var.a;
        boolean z = (i == 1 || i == 2) && nl2Var2.a == 6;
        int i2 = nl2Var2.c;
        if (h) {
            if (i2 == 3) {
                i2 = 10;
            }
            d7i.f(i2 == 1 || i2 == 10 || i2 == 6 || i2 == 7);
            yf0Var.i(i2, "uOutputColorTransfer");
        } else if (z) {
            d7i.f(i2 == 1 || i2 == 6 || i2 == 7);
            yf0Var.i(i2, "uOutputColorTransfer");
        } else {
            yf0Var.i(0, "uSdrWorkingColorSpace");
            d7i.f(i2 == 3 || i2 == 1);
            yf0Var.i(i2, "uOutputColorTransfer");
        }
        sn4 sn4Var = xp5.b;
        return new sc3(yf0Var, da9Var, da9.e, h || z);
    }

    public static boolean n(float[][] fArr, float[][] fArr2) {
        boolean z = false;
        for (int i = 0; i < fArr.length; i++) {
            float[] fArr3 = fArr[i];
            float[] fArr4 = fArr2[i];
            if (!Arrays.equals(fArr3, fArr4)) {
                d7i.p("A 4x4 transformation matrix must have 16 elements", fArr4.length == 16);
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z = true;
            }
        }
        return z;
    }

    @Override // xh0
    public final bla a(int i, int i2) {
        return jog.b(this.i, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xh0
    public final void h(int i, long j) {
        boolean z;
        boolean z2;
        int i2;
        float[] fArr;
        yf0 yf0Var = this.h;
        HashMap hashMap = (HashMap) yf0Var.f;
        xp5 xp5Var = this.j;
        int i3 = 1;
        int[] iArr = {xp5Var.size(), 16};
        int i4 = 0;
        Class cls = Float.TYPE;
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        if (xp5Var.size() > 0) {
            xp5Var.get(0).getClass();
            o7f.e();
            return;
        }
        boolean n = n(this.m, fArr2);
        float[] fArr3 = this.o;
        if (n) {
            Matrix.setIdentityM(fArr3, 0);
            if (xp5Var.size() > 0) {
                xp5Var.get(0).getClass();
                o7f.e();
                return;
            }
            z = true;
        } else {
            z = false;
        }
        xp5 xp5Var2 = this.i;
        float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) cls, xp5Var2.size(), 16);
        for (int i5 = 0; i5 < xp5Var2.size(); i5++) {
            fArr4[i5] = ((rn6) xp5Var2.get(i5)).b(j);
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
                    this.r = jog.d(fArr8, this.r);
                    break;
                }
                float[] fArr9 = fArr5[i7];
                Matrix.multiplyMM(fArr8, 0, fArr9, 0, fArr7, 0);
                i2 = i3;
                fArr = fArr7;
                System.arraycopy(fArr8, i4, fArr, i4, fArr8.length);
                da9 d = jog.d(fArr9, this.r);
                d7i.e("A polygon must have at least 3 vertices.", d.d >= i6 ? i2 : i4);
                int i9 = 4;
                vp5 vp5Var = new vp5(4);
                vp5Var.d(d);
                int i10 = i4;
                while (i10 < 6) {
                    float[] fArr10 = jog.a[i10];
                    da9 g = vp5Var.g();
                    vp5 vp5Var2 = new vp5(i9);
                    boolean z3 = z;
                    int i11 = 0;
                    while (i11 < g.d) {
                        float[] fArr11 = (float[]) g.get(i11);
                        int i12 = length;
                        float[] fArr12 = (float[]) g.get(((r6 + i11) - 1) % g.d);
                        if (jog.c(fArr11, fArr10)) {
                            if (!jog.c(fArr12, fArr10)) {
                                float[] a = jog.a(fArr10, fArr10, fArr12, fArr11);
                                if (!Arrays.equals(fArr11, a)) {
                                    vp5Var2.c(a);
                                }
                            }
                            vp5Var2.c(fArr11);
                        } else if (jog.c(fArr12, fArr10)) {
                            float[] a2 = jog.a(fArr10, fArr10, fArr12, fArr11);
                            if (!Arrays.equals(fArr12, a2)) {
                                vp5Var2.c(a2);
                            }
                        }
                        i11++;
                        length = i12;
                    }
                    i10++;
                    vp5Var = vp5Var2;
                    z = z3;
                    i9 = 4;
                }
                z2 = z;
                int i13 = length;
                da9 g2 = vp5Var.g();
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
                GLES20.glUseProgram(yf0Var.a);
                kng.d();
                if (this.s != null) {
                    if (Build.VERSION.SDK_INT < 34) {
                        throw new IllegalStateException("Gainmaps not supported under API 34.");
                    }
                    yf0Var.j(this.t, i2, "uGainmapTexSampler");
                    w4.s(yf0Var, this.s);
                }
                int i15 = this.q;
                s05 s05Var = (s05) hashMap.get("uTexSampler");
                s05Var.getClass();
                s05Var.e = i;
                s05Var.f = false;
                s05Var.g = i15;
                yf0Var.h("uTransformationMatrix", fArr);
                s05 s05Var2 = (s05) hashMap.get("uRgbMatrix");
                if (s05Var2 != null) {
                    System.arraycopy(fArr3, 0, s05Var2.c, 0, fArr3.length);
                }
                da9 da9Var = this.r;
                float[] fArr13 = new float[da9Var.d << 2];
                for (int i16 = 0; i16 < da9Var.d; i16++) {
                    System.arraycopy(da9Var.get(i16), 0, fArr13, i16 << 2, 4);
                }
                yf0Var.f("aFramePosition", fArr13);
                yf0Var.b();
                GLES20.glDrawArrays(6, 0, this.r.d);
                kng.d();
                this.v = true;
            } catch (z05 e) {
                throw new kmf(e, j);
            }
        }
    }

    @Override // xh0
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
                kng.a(gainmapContents.getWidth(), gainmapContents.getHeight());
                kng.b(3553, i, 9729);
                GLUtils.texImage2D(3553, 0, gainmapContents, 0);
                kng.d();
                return;
            }
            Bitmap gainmapContents2 = gainmap.getGainmapContents();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            kng.d();
            int i2 = iArr[0];
            kng.a(gainmapContents2.getWidth(), gainmapContents2.getHeight());
            kng.b(3553, i2, 9729);
            GLUtils.texImage2D(3553, 0, gainmapContents2, 0);
            kng.d();
            this.t = i2;
        }
    }

    @Override // w05
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
                int i = this.t;
                if (i != -1) {
                    GLES20.glDeleteTextures(1, new int[]{i}, 0);
                    kng.d();
                }
            } catch (z05 e) {
                throw new kmf(e);
            }
        } catch (z05 e2) {
            throw new kmf(e2);
        }
    }
}
