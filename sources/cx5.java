// default package

import android.content.Context;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.os.Handler;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cx5 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public cx5(Context context, wn2 wn2Var, f55 f55Var, qaf qafVar, Executor executor, og3 og3Var, boolean z, boolean z2, boolean z3) {
        this.b = context;
        this.c = wn2Var;
        this.d = f55Var;
        this.e = qafVar;
        this.g = executor;
        this.f = og3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.a = z2;
        bx5 bx5Var = new bx5(new vb4(f55Var, qafVar, z, z2));
        sparseArray.put(1, bx5Var);
        sparseArray.put(4, bx5Var);
        sparseArray.put(2, new bx5(new zl0(f55Var, qafVar, z3)));
        sparseArray.put(3, new bx5(new pfe(f55Var, qafVar)));
    }

    public static eh6 a(e78 e78Var, long j, long j2) {
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        return new eh6(dh6Var);
    }

    public final void b() {
        evh.q(this.a);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        yd3 yd3Var = (yd3) this.f;
        yd3Var.getClass();
        hn5 hn5Var = (hn5) yd3Var.b;
        evh.q(hn5Var.k);
        String str = hn5Var.l;
        String valueOf = String.valueOf(hn5Var.c.b());
        ebh.a("_HLS_pathway", str);
        ebh.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(th9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        e78 e78Var = new e78(((s15) this.b).createDataSource(), new n93(build, 1, null, map, 0L, -1L, null, 0), 8, new egi((byte) 27));
        w37 w37Var = (w37) this.j;
        w37Var.getClass();
        w37Var.q0(e78Var, (q19) this.c, 0);
    }

    public final void c() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            bx5 bx5Var = (bx5) sparseArray.get(sparseArray.keyAt(i));
            if (!bx5Var.d) {
                bx5Var.d = true;
                bx5Var.a.l();
                mf3 mf3Var = bx5Var.b;
                if (mf3Var != null) {
                    mf3Var.release();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, jw4 jw4Var) {
        int i2;
        int i3;
        String glGetString;
        mf3 mf3Var;
        mf3 mf3Var2;
        e51 e51Var;
        ((l55) this.i).getClass();
        SparseArray sparseArray = (SparseArray) this.h;
        String str = t7f.a;
        evh.o(i, "Input type not registered: %s", sparseArray.indexOfKey(i) >= 0);
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            e51 e51Var2 = ((bx5) sparseArray.get(sparseArray.keyAt(i4))).c;
            if (e51Var2 != null) {
                e51Var2.b = false;
            }
        }
        bx5 bx5Var = (bx5) sparseArray.get(i);
        wn2 wn2Var = jw4Var.a.L;
        wn2Var.getClass();
        int i5 = wn2Var.c;
        wn2 wn2Var2 = (wn2) this.c;
        Context context = (Context) this.b;
        if (i != 1) {
            if (i == 2 || i == 3) {
                oh9 oh9Var = mf3.w;
                evh.q(i5 != 2 || i == 2);
                boolean h = wn2.h(wn2Var);
                boolean z = i == 2 && wn2Var2.a == 6;
                fg0 k = mf3.k(context, (h || z) ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, z ? R.raw.fragment_shader_transformation_ultra_hdr_es3 : h ? R.raw.fragment_shader_transformation_hdr_internal_es3 : R.raw.fragment_shader_transformation_sdr_internal_es2);
                if (!z) {
                    evh.f(h || i5 == 2 || i5 == 3);
                    k.i(i5, "uInputColorTransfer");
                }
                if (h) {
                    k.i(wn2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
                }
                xr4 xr4Var = dv5.b;
                oh9 oh9Var2 = oh9.e;
                if (i == 2) {
                    oh9Var2 = dv5.u(new lf3());
                }
                mf3Var = mf3.l(k, wn2Var, wn2Var2, oh9Var2);
                Executor executor = (Executor) this.g;
                og3 og3Var = (og3) this.f;
                mf3Var.e = executor;
                mf3Var.d = og3Var;
                vs2 vs2Var = bx5Var.a;
                mf3Var2 = bx5Var.b;
                if (mf3Var2 != null) {
                    mf3Var2.release();
                }
                bx5Var.b = mf3Var;
                vs2Var.q(mf3Var);
                mf3Var.g(vs2Var);
                f55 f55Var = (f55) this.d;
                mf3 mf3Var3 = bx5Var.b;
                mf3Var3.getClass();
                e51 e51Var3 = new e51(f55Var, mf3Var3, (l55) this.i, (qaf) this.e);
                bx5Var.c = e51Var3;
                mf3 mf3Var4 = bx5Var.b;
                mf3Var4.getClass();
                mf3Var4.c = e51Var3;
                e51Var = bx5Var.c;
                if (e51Var != null) {
                    e51Var.b = true;
                }
                l55 l55Var = (l55) this.i;
                e51Var.getClass();
                l55Var.g(e51Var);
                vs2 vs2Var2 = bx5Var.a;
                this.j = vs2Var2;
                vs2Var2.n(jw4Var, i != 4);
            }
            if (i != 4) {
                throw new laf(emb.j(i, "Unsupported input type "));
            }
        }
        boolean z2 = this.a;
        oh9 oh9Var3 = mf3.w;
        boolean h2 = wn2.h(wn2Var);
        if (h2) {
            i2 = R.raw.fragment_shader_transformation_external_yuv_es3;
            i3 = R.raw.vertex_shader_transformation_es3;
        } else {
            i2 = R.raw.fragment_shader_transformation_sdr_external_es2;
            i3 = R.raw.vertex_shader_transformation_es2;
        }
        fg0 k2 = mf3.k(context, i3, i2);
        if (h2) {
            if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
                try {
                    EGLDisplay p = ncg.p();
                    EGLContext h3 = ncg.h(EGL14.EGL_NO_CONTEXT, p, 2, ncg.a);
                    ncg.i(h3, p);
                    glGetString = GLES20.glGetString(7939);
                    ncg.k(h3, p);
                } catch (o55 unused) {
                }
            } else {
                glGetString = GLES20.glGetString(7939);
            }
            if (glGetString != null && glGetString.contains("GL_EXT_YUV_target")) {
                k2.h("uYuvToRgbColorTransform", wn2Var.b == 1 ? mf3.x : mf3.y);
                k2.i(i5, "uInputColorTransfer");
                k2.i(wn2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
            }
            throw new laf("The EXT_YUV_target extension is required for HDR editing input.");
        }
        k2.b = z2;
        xr4 xr4Var2 = dv5.b;
        mf3Var = mf3.l(k2, wn2Var, wn2Var2, oh9.e);
        Executor executor2 = (Executor) this.g;
        og3 og3Var2 = (og3) this.f;
        mf3Var.e = executor2;
        mf3Var.d = og3Var2;
        vs2 vs2Var3 = bx5Var.a;
        mf3Var2 = bx5Var.b;
        if (mf3Var2 != null) {
        }
        bx5Var.b = mf3Var;
        vs2Var3.q(mf3Var);
        mf3Var.g(vs2Var3);
        f55 f55Var2 = (f55) this.d;
        mf3 mf3Var32 = bx5Var.b;
        mf3Var32.getClass();
        e51 e51Var32 = new e51(f55Var2, mf3Var32, (l55) this.i, (qaf) this.e);
        bx5Var.c = e51Var32;
        mf3 mf3Var42 = bx5Var.b;
        mf3Var42.getClass();
        mf3Var42.c = e51Var32;
        e51Var = bx5Var.c;
        if (e51Var != null) {
        }
        l55 l55Var2 = (l55) this.i;
        e51Var.getClass();
        l55Var2.g(e51Var);
        vs2 vs2Var22 = bx5Var.a;
        this.j = vs2Var22;
        vs2Var22.n(jw4Var, i != 4);
    }

    public cx5(s15 s15Var) {
        this.b = s15Var;
        this.c = new q19(this, (byte) 17);
        this.d = new cpb(new Handler(t7f.B(), null));
    }
}
