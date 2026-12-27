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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hi3 extends xi0 {
    public static final tq9 w;
    public static final float[] x;
    public static final float[] y;
    public final yg0 h;
    public final t06 i;
    public final t06 j;
    public final boolean k;
    public final float[][] l;
    public final float[][] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final int q;
    public tq9 r;
    public Gainmap s;
    public int t;
    public boolean u;
    public boolean v;

    static {
        vv4 vv4Var = t06.b;
        Object[] objArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}};
        u2h.a(4, objArr);
        w = t06.o(4, objArr);
        x = new float[]{1.0f, 1.0f, 1.0f, 0.0f, -0.1646f, 1.8814f, 1.4746f, -0.5714f, 0.0f};
        y = new float[]{1.1689f, 1.1689f, 1.1689f, 0.0f, -0.1881f, 2.1502f, 1.6853f, -0.653f, 0.0f};
    }

    public hi3(yg0 yg0Var, t06 t06Var, t06 t06Var2, boolean z) {
        super(1, z);
        this.h = yg0Var;
        this.i = t06Var;
        this.j = t06Var2;
        this.k = z;
        int[] iArr = {t06Var.size(), 16};
        Class cls = Float.TYPE;
        this.l = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        this.m = (float[][]) Array.newInstance((Class<?>) cls, t06Var2.size(), 16);
        this.n = ylf.g();
        this.o = ylf.g();
        this.p = new float[16];
        this.r = w;
        this.t = -1;
        int i = 9729;
        for (int i2 = 0; i2 < t06Var.size(); i2++) {
            i = Math.max(i, ((jz6) t06Var.get(i2)).c());
        }
        this.q = i;
    }

    public static hi3 j(Context context, tq9 tq9Var, List list, lq2 lq2Var, int i) {
        boolean h = lq2.h(lq2Var);
        boolean z = i == 2;
        yg0 k = k(context, h ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, h ? R.raw.fragment_shader_oetf_es3 : z ? R.raw.fragment_shader_transformation_sdr_oetf_es2 : list.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2);
        int i2 = lq2Var.c;
        if (h) {
            i4h.f(i2 == 7 || i2 == 6);
            k.i(i2, "uOutputColorTransfer");
        } else if (z) {
            i4h.f(i2 == 3 || i2 == 10);
            k.i(i2, "uOutputColorTransfer");
        }
        return new hi3(k, t06.q(tq9Var), t06.q(list), h);
    }

    public static yg0 k(Context context, int i, int i2) {
        try {
            yg0 yg0Var = new yg0(context, i, i2);
            yg0Var.h("uTexTransformationMatrix", ylf.g());
            return yg0Var;
        } catch (IOException | q95 e) {
            throw new ake(e);
        }
    }

    public static hi3 l(yg0 yg0Var, lq2 lq2Var, lq2 lq2Var2, tq9 tq9Var) {
        boolean h = lq2.h(lq2Var);
        int i = lq2Var.a;
        boolean z = (i == 1 || i == 2) && lq2Var2.a == 6;
        int i2 = lq2Var2.c;
        if (h) {
            if (i2 == 3) {
                i2 = 10;
            }
            i4h.f(i2 == 1 || i2 == 10 || i2 == 6 || i2 == 7);
            yg0Var.i(i2, "uOutputColorTransfer");
        } else if (z) {
            i4h.f(i2 == 1 || i2 == 6 || i2 == 7);
            yg0Var.i(i2, "uOutputColorTransfer");
        } else {
            yg0Var.i(0, "uSdrWorkingColorSpace");
            i4h.f(i2 == 3 || i2 == 1);
            yg0Var.i(i2, "uOutputColorTransfer");
        }
        vv4 vv4Var = t06.b;
        return new hi3(yg0Var, tq9Var, tq9.e, h || z);
    }

    public static boolean n(float[][] fArr, float[][] fArr2) {
        boolean z = false;
        for (int i = 0; i < fArr.length; i++) {
            float[] fArr3 = fArr[i];
            float[] fArr4 = fArr2[i];
            if (!Arrays.equals(fArr3, fArr4)) {
                i4h.p("A 4x4 transformation matrix must have 16 elements", fArr4.length == 16);
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z = true;
            }
        }
        return z;
    }

    @Override // xi0
    public final w5b a(int i, int i2) {
        return xmf.b(this.i, i, i2);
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
        t06 t06Var = this.j;
        int i3 = 1;
        int[] iArr = {t06Var.size(), 16};
        int i4 = 0;
        Class cls = Float.TYPE;
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        if (t06Var.size() > 0) {
            t06Var.get(0).getClass();
            zwd.f();
            return;
        }
        boolean n = n(this.m, fArr2);
        float[] fArr3 = this.o;
        if (n) {
            Matrix.setIdentityM(fArr3, 0);
            if (t06Var.size() > 0) {
                t06Var.get(0).getClass();
                zwd.f();
                return;
            }
            z = true;
        } else {
            z = false;
        }
        t06 t06Var2 = this.i;
        float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) cls, t06Var2.size(), 16);
        for (int i5 = 0; i5 < t06Var2.size(); i5++) {
            fArr4[i5] = ((jz6) t06Var2.get(i5)).b(j);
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
                    this.r = xmf.d(fArr8, this.r);
                    break;
                }
                float[] fArr9 = fArr5[i7];
                Matrix.multiplyMM(fArr8, 0, fArr9, 0, fArr7, 0);
                i2 = i3;
                fArr = fArr7;
                System.arraycopy(fArr8, i4, fArr, i4, fArr8.length);
                tq9 d = xmf.d(fArr9, this.r);
                i4h.e("A polygon must have at least 3 vertices.", d.d >= i6 ? i2 : i4);
                int i9 = 4;
                r06 r06Var = new r06(4);
                r06Var.d(d);
                int i10 = i4;
                while (i10 < 6) {
                    float[] fArr10 = xmf.a[i10];
                    tq9 g = r06Var.g();
                    r06 r06Var2 = new r06(i9);
                    boolean z3 = z;
                    int i11 = 0;
                    while (i11 < g.d) {
                        float[] fArr11 = (float[]) g.get(i11);
                        int i12 = length;
                        float[] fArr12 = (float[]) g.get(((r6 + i11) - 1) % g.d);
                        if (xmf.c(fArr11, fArr10)) {
                            if (!xmf.c(fArr12, fArr10)) {
                                float[] a = xmf.a(fArr10, fArr10, fArr12, fArr11);
                                if (!Arrays.equals(fArr11, a)) {
                                    r06Var2.c(a);
                                }
                            }
                            r06Var2.c(fArr11);
                        } else if (xmf.c(fArr12, fArr10)) {
                            float[] a2 = xmf.a(fArr10, fArr10, fArr12, fArr11);
                            if (!Arrays.equals(fArr12, a2)) {
                                r06Var2.c(a2);
                            }
                        }
                        i11++;
                        length = i12;
                    }
                    i10++;
                    r06Var = r06Var2;
                    z = z3;
                    i9 = 4;
                }
                z2 = z;
                int i13 = length;
                tq9 g2 = r06Var.g();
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
                ylf.d();
                if (this.s != null) {
                    if (Build.VERSION.SDK_INT < 34) {
                        throw new IllegalStateException("Gainmaps not supported under API 34.");
                    }
                    yg0Var.j(this.t, i2, "uGainmapTexSampler");
                    u4.m(yg0Var, this.s);
                }
                int i15 = this.q;
                j95 j95Var = (j95) hashMap.get("uTexSampler");
                j95Var.getClass();
                j95Var.e = i;
                j95Var.f = false;
                j95Var.g = i15;
                yg0Var.h("uTransformationMatrix", fArr);
                j95 j95Var2 = (j95) hashMap.get("uRgbMatrix");
                if (j95Var2 != null) {
                    System.arraycopy(fArr3, 0, j95Var2.c, 0, fArr3.length);
                }
                tq9 tq9Var = this.r;
                float[] fArr13 = new float[tq9Var.d << 2];
                for (int i16 = 0; i16 < tq9Var.d; i16++) {
                    System.arraycopy(tq9Var.get(i16), 0, fArr13, i16 << 2, 4);
                }
                yg0Var.f("aFramePosition", fArr13);
                yg0Var.b();
                GLES20.glDrawArrays(6, 0, this.r.d);
                ylf.d();
                this.v = true;
            } catch (q95 e) {
                throw new ake(e, j);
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
                ylf.a(gainmapContents.getWidth(), gainmapContents.getHeight());
                ylf.b(3553, i, 9729);
                GLUtils.texImage2D(3553, 0, gainmapContents, 0);
                ylf.d();
                return;
            }
            Bitmap gainmapContents2 = gainmap.getGainmapContents();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            ylf.d();
            int i2 = iArr[0];
            ylf.a(gainmapContents2.getWidth(), gainmapContents2.getHeight());
            ylf.b(3553, i2, 9729);
            GLUtils.texImage2D(3553, 0, gainmapContents2, 0);
            ylf.d();
            this.t = i2;
        }
    }

    @Override // n95
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
                int i = this.t;
                if (i != -1) {
                    GLES20.glDeleteTextures(1, new int[]{i}, 0);
                    ylf.d();
                }
            } catch (q95 e) {
                throw new ake(e);
            }
        } catch (q95 e2) {
            throw new ake(e2);
        }
    }
}
