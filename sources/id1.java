// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.os.Handler;
import android.util.SparseArray;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class id1 {
    public final Object a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public id1(Context context, jm2 jm2Var, m25 m25Var, pmf pmfVar, Executor executor, ye3 ye3Var, boolean z, boolean z2, boolean z3) {
        this.a = context;
        this.c = jm2Var;
        this.d = m25Var;
        this.e = pmfVar;
        this.g = executor;
        this.f = ye3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.b = z2;
        tt5 tt5Var = new tt5(new v94(m25Var, pmfVar, z, z2));
        sparseArray.put(1, tt5Var);
        sparseArray.put(4, tt5Var);
        sparseArray.put(2, new tt5(new tl0(m25Var, pmfVar, z3)));
        sparseArray.put(3, new tt5(new nre(m25Var, pmfVar)));
    }

    public static ud6 a(m48 m48Var, long j, long j2) {
        td6 td6Var = new td6(m48Var.a, m48Var.b, j);
        w4b w4bVar = m48Var.d;
        td6Var.d = w4bVar.c;
        td6Var.e = w4bVar.d;
        td6Var.f = j2;
        td6Var.g = w4bVar.b;
        return new ud6(td6Var);
    }

    public final void b() {
        this.i = null;
        c41 c41Var = (c41) this.j;
        if (c41Var != null) {
            c41Var.b();
            this.j = null;
        }
    }

    public final void c() {
        a7i.q(this.b);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        b93 b93Var = (b93) this.f;
        b93Var.getClass();
        fk5 fk5Var = (fk5) b93Var.a;
        a7i.q(fk5Var.k);
        String str = fk5Var.l;
        String valueOf = String.valueOf(fk5Var.c.b());
        knh.a("_HLS_pathway", str);
        knh.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(be9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        m48 m48Var = new m48(((dz4) this.a).createDataSource(), new z73(build, 1, null, map, 0L, -1L, null, 0), 8, new yj2((byte) 28));
        f17 f17Var = (f17) this.j;
        f17Var.getClass();
        f17Var.w0(m48Var, (m59) this.c, 0);
    }

    public final void d() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            tt5 tt5Var = (tt5) sparseArray.get(sparseArray.keyAt(i));
            if (!tt5Var.d) {
                tt5Var.d = true;
                tt5Var.a.l();
                wd3 wd3Var = tt5Var.b;
                if (wd3Var != null) {
                    wd3Var.release();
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
    public final void e(int i, ut4 ut4Var) {
        int i2;
        int i3;
        String glGetString;
        wd3 wd3Var;
        wd3 wd3Var2;
        t41 t41Var;
        ((s25) this.i).getClass();
        SparseArray sparseArray = (SparseArray) this.h;
        String str = pjf.a;
        a7i.o(i, "Input type not registered: %s", sparseArray.indexOfKey(i) >= 0);
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            t41 t41Var2 = ((tt5) sparseArray.get(sparseArray.keyAt(i4))).c;
            if (t41Var2 != null) {
                t41Var2.b = false;
            }
        }
        tt5 tt5Var = (tt5) sparseArray.get(i);
        jm2 jm2Var = ut4Var.a.L;
        jm2Var.getClass();
        int i5 = jm2Var.c;
        jm2 jm2Var2 = (jm2) this.c;
        Context context = (Context) this.a;
        if (i != 1) {
            if (i == 2 || i == 3) {
                wd9 wd9Var = wd3.w;
                a7i.q(i5 != 2 || i == 2);
                boolean h = jm2.h(jm2Var);
                boolean z = i == 2 && jm2Var2.a == 6;
                zf0 k = wd3.k(context, (h || z) ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, z ? R.raw.fragment_shader_transformation_ultra_hdr_es3 : h ? R.raw.fragment_shader_transformation_hdr_internal_es3 : R.raw.fragment_shader_transformation_sdr_internal_es2);
                if (!z) {
                    a7i.f(h || i5 == 2 || i5 == 3);
                    k.i(i5, "uInputColorTransfer");
                }
                if (h) {
                    k.i(jm2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
                }
                mp4 mp4Var = vr5.b;
                wd9 wd9Var2 = wd9.e;
                if (i == 2) {
                    wd9Var2 = vr5.u(new vd3());
                }
                wd3Var = wd3.l(k, jm2Var, jm2Var2, wd9Var2);
                Executor executor = (Executor) this.g;
                ye3 ye3Var = (ye3) this.f;
                wd3Var.e = executor;
                wd3Var.d = ye3Var;
                gr2 gr2Var = tt5Var.a;
                wd3Var2 = tt5Var.b;
                if (wd3Var2 != null) {
                    wd3Var2.release();
                }
                tt5Var.b = wd3Var;
                gr2Var.q(wd3Var);
                wd3Var.g(gr2Var);
                m25 m25Var = (m25) this.d;
                wd3 wd3Var3 = tt5Var.b;
                wd3Var3.getClass();
                t41 t41Var3 = new t41(m25Var, wd3Var3, (s25) this.i, (pmf) this.e);
                tt5Var.c = t41Var3;
                wd3 wd3Var4 = tt5Var.b;
                wd3Var4.getClass();
                wd3Var4.c = t41Var3;
                t41Var = tt5Var.c;
                if (t41Var != null) {
                    t41Var.b = true;
                }
                s25 s25Var = (s25) this.i;
                t41Var.getClass();
                s25Var.g(t41Var);
                gr2 gr2Var2 = tt5Var.a;
                this.j = gr2Var2;
                gr2Var2.n(ut4Var, i != 4);
            }
            if (i != 4) {
                throw new kmf(loa.k(i, "Unsupported input type "));
            }
        }
        boolean z2 = this.b;
        wd9 wd9Var3 = wd3.w;
        boolean h2 = jm2.h(jm2Var);
        if (h2) {
            i2 = R.raw.fragment_shader_transformation_external_yuv_es3;
            i3 = R.raw.vertex_shader_transformation_es3;
        } else {
            i2 = R.raw.fragment_shader_transformation_sdr_external_es2;
            i3 = R.raw.vertex_shader_transformation_es2;
        }
        zf0 k2 = wd3.k(context, i3, i2);
        if (h2) {
            if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
                try {
                    EGLDisplay p = wng.p();
                    EGLContext h3 = wng.h(EGL14.EGL_NO_CONTEXT, p, 2, wng.a);
                    wng.i(h3, p);
                    glGetString = GLES20.glGetString(7939);
                    wng.k(h3, p);
                } catch (v25 unused) {
                }
            } else {
                glGetString = GLES20.glGetString(7939);
            }
            if (glGetString != null && glGetString.contains("GL_EXT_YUV_target")) {
                k2.h("uYuvToRgbColorTransform", jm2Var.b == 1 ? wd3.x : wd3.y);
                k2.i(i5, "uInputColorTransfer");
                k2.i(jm2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
            }
            throw new kmf("The EXT_YUV_target extension is required for HDR editing input.");
        }
        k2.b = z2;
        mp4 mp4Var2 = vr5.b;
        wd3Var = wd3.l(k2, jm2Var, jm2Var2, wd9.e);
        Executor executor2 = (Executor) this.g;
        ye3 ye3Var2 = (ye3) this.f;
        wd3Var.e = executor2;
        wd3Var.d = ye3Var2;
        gr2 gr2Var3 = tt5Var.a;
        wd3Var2 = tt5Var.b;
        if (wd3Var2 != null) {
        }
        tt5Var.b = wd3Var;
        gr2Var3.q(wd3Var);
        wd3Var.g(gr2Var3);
        m25 m25Var2 = (m25) this.d;
        wd3 wd3Var32 = tt5Var.b;
        wd3Var32.getClass();
        t41 t41Var32 = new t41(m25Var2, wd3Var32, (s25) this.i, (pmf) this.e);
        tt5Var.c = t41Var32;
        wd3 wd3Var42 = tt5Var.b;
        wd3Var42.getClass();
        wd3Var42.c = t41Var32;
        t41Var = tt5Var.c;
        if (t41Var != null) {
        }
        s25 s25Var2 = (s25) this.i;
        t41Var.getClass();
        s25Var2.g(t41Var);
        gr2 gr2Var22 = tt5Var.a;
        this.j = gr2Var22;
        gr2Var22.n(ut4Var, i != 4);
    }

    public final void f(long j, long j2, boolean z) {
        wue wueVar = (wue) this.e;
        Context context = (Context) this.a;
        if (!z) {
            b();
            return;
        }
        boolean z2 = ((w31) this.i) == null;
        if (z2) {
            w31 w31Var = new w31(context, wueVar);
            this.i = w31Var;
            w31Var.a.setAutoRepeat(true);
            ((w31) this.i).a.f(R.raw.download_progress, 32, 32, null);
            ((w31) this.i).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            w31 w31Var2 = (w31) this.i;
            String str = (String) this.g;
            if (str == null) {
                str = rf6.a0(null, null, 2131744126, (String) this.f);
            }
            w31Var2.setMultilineTitle(str);
            w31 w31Var3 = (w31) this.i;
            a41 a41Var = new a41(wueVar, context, true);
            a41Var.b = new ct0(this, (byte) 25);
            w31Var3.setButton(a41Var);
            e eVar = (e) this.d;
            this.j = eVar != null ? c41.g(eVar, (w31) this.i, -1) : c41.f((FrameLayout) this.c, (w31) this.i, -1);
        }
        if (j2 > 0) {
            ((w31) this.i).c.c(rf6.a0(null, null, 2131744124, pm.j0(Math.min(j, j2), false, false), pm.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((c41) this.j).k(this.b);
        }
    }

    public id1(e eVar, String str, Runnable runnable) {
        this.b = true;
        this.a = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.f = str;
        this.h = runnable;
    }

    public id1(Context context, FrameLayout frameLayout, wue wueVar, String str, Runnable runnable) {
        this.b = true;
        this.a = context;
        this.c = frameLayout;
        this.d = null;
        this.e = wueVar;
        this.f = str;
        this.h = runnable;
    }

    public id1(dz4 dz4Var) {
        this.a = dz4Var;
        this.c = new m59(this, (byte) 17);
        this.d = new zjb(new Handler(pjf.B(), null));
    }
}
