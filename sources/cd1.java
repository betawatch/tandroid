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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cd1 {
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

    public cd1(Context context, nl2 nl2Var, q05 q05Var, pmf pmfVar, Executor executor, ud3 ud3Var, boolean z, boolean z2, boolean z3) {
        this.a = context;
        this.c = nl2Var;
        this.d = q05Var;
        this.e = pmfVar;
        this.g = executor;
        this.f = ud3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.b = z2;
        vr5 vr5Var = new vr5(new d84(q05Var, pmfVar, z, z2));
        sparseArray.put(1, vr5Var);
        sparseArray.put(4, vr5Var);
        sparseArray.put(2, new vr5(new ql0(q05Var, pmfVar, z3)));
        sparseArray.put(3, new vr5(new sre(q05Var, pmfVar)));
    }

    public static sb6 a(w18 w18Var, long j, long j2) {
        rb6 rb6Var = new rb6(w18Var.a, w18Var.b, j);
        wza wzaVar = w18Var.d;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        return new sb6(rb6Var);
    }

    public final void b() {
        this.i = null;
        w31 w31Var = (w31) this.j;
        if (w31Var != null) {
            w31Var.b();
            this.j = null;
        }
    }

    public final void c() {
        d7i.q(this.b);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        o53 o53Var = (o53) this.f;
        o53Var.getClass();
        hi5 hi5Var = (hi5) o53Var.b;
        d7i.q(hi5Var.k);
        String str = hi5Var.l;
        String valueOf = String.valueOf(hi5Var.c.b());
        inh.a("_HLS_pathway", str);
        inh.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(ia9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        w18 w18Var = new w18(((ix4) this.a).createDataSource(), new v63(build, 1, null, map, 0L, -1L, null, 0), 8, new cj2((byte) 28));
        yy6 yy6Var = (yy6) this.j;
        yy6Var.getClass();
        yy6Var.v0(w18Var, (i88) this.c, 0);
    }

    public final void d() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            vr5 vr5Var = (vr5) sparseArray.get(sparseArray.keyAt(i));
            if (!vr5Var.d) {
                vr5Var.d = true;
                vr5Var.a.m();
                sc3 sc3Var = vr5Var.b;
                if (sc3Var != null) {
                    sc3Var.release();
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
    public final void e(int i, as4 as4Var) {
        int i2;
        int i3;
        String glGetString;
        sc3 sc3Var;
        sc3 sc3Var2;
        n41 n41Var;
        ((w05) this.i).getClass();
        SparseArray sparseArray = (SparseArray) this.h;
        String str = ojf.a;
        d7i.o(i, "Input type not registered: %s", sparseArray.indexOfKey(i) >= 0);
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            n41 n41Var2 = ((vr5) sparseArray.get(sparseArray.keyAt(i4))).c;
            if (n41Var2 != null) {
                n41Var2.b = false;
            }
        }
        vr5 vr5Var = (vr5) sparseArray.get(i);
        nl2 nl2Var = as4Var.a.L;
        nl2Var.getClass();
        int i5 = nl2Var.c;
        nl2 nl2Var2 = (nl2) this.c;
        Context context = (Context) this.a;
        if (i != 1) {
            if (i == 2 || i == 3) {
                da9 da9Var = sc3.w;
                d7i.q(i5 != 2 || i == 2);
                boolean h = nl2.h(nl2Var);
                boolean z = i == 2 && nl2Var2.a == 6;
                yf0 k = sc3.k(context, (h || z) ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, z ? R.raw.fragment_shader_transformation_ultra_hdr_es3 : h ? R.raw.fragment_shader_transformation_hdr_internal_es3 : R.raw.fragment_shader_transformation_sdr_internal_es2);
                if (!z) {
                    d7i.f(h || i5 == 2 || i5 == 3);
                    k.i(i5, "uInputColorTransfer");
                }
                if (h) {
                    k.i(nl2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
                }
                sn4 sn4Var = xp5.b;
                da9 da9Var2 = da9.e;
                if (i == 2) {
                    da9Var2 = xp5.u(new rc3());
                }
                sc3Var = sc3.l(k, nl2Var, nl2Var2, da9Var2);
                Executor executor = (Executor) this.g;
                ud3 ud3Var = (ud3) this.f;
                sc3Var.e = executor;
                sc3Var.d = ud3Var;
                kq2 kq2Var = vr5Var.a;
                sc3Var2 = vr5Var.b;
                if (sc3Var2 != null) {
                    sc3Var2.release();
                }
                vr5Var.b = sc3Var;
                kq2Var.r(sc3Var);
                sc3Var.g(kq2Var);
                q05 q05Var = (q05) this.d;
                sc3 sc3Var3 = vr5Var.b;
                sc3Var3.getClass();
                n41 n41Var3 = new n41(q05Var, sc3Var3, (w05) this.i, (pmf) this.e);
                vr5Var.c = n41Var3;
                sc3 sc3Var4 = vr5Var.b;
                sc3Var4.getClass();
                sc3Var4.c = n41Var3;
                n41Var = vr5Var.c;
                if (n41Var != null) {
                    n41Var.b = true;
                }
                w05 w05Var = (w05) this.i;
                n41Var.getClass();
                w05Var.g(n41Var);
                kq2 kq2Var2 = vr5Var.a;
                this.j = kq2Var2;
                kq2Var2.o(as4Var, i != 4);
            }
            if (i != 4) {
                throw new kmf(dja.j(i, "Unsupported input type "));
            }
        }
        boolean z2 = this.b;
        da9 da9Var3 = sc3.w;
        boolean h2 = nl2.h(nl2Var);
        if (h2) {
            i2 = R.raw.fragment_shader_transformation_external_yuv_es3;
            i3 = R.raw.vertex_shader_transformation_es3;
        } else {
            i2 = R.raw.fragment_shader_transformation_sdr_external_es2;
            i3 = R.raw.vertex_shader_transformation_es2;
        }
        yf0 k2 = sc3.k(context, i3, i2);
        if (h2) {
            if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
                try {
                    EGLDisplay p = kng.p();
                    EGLContext h3 = kng.h(EGL14.EGL_NO_CONTEXT, p, 2, kng.a);
                    kng.i(h3, p);
                    glGetString = GLES20.glGetString(7939);
                    kng.k(h3, p);
                } catch (z05 unused) {
                }
            } else {
                glGetString = GLES20.glGetString(7939);
            }
            if (glGetString != null && glGetString.contains("GL_EXT_YUV_target")) {
                k2.h("uYuvToRgbColorTransform", nl2Var.b == 1 ? sc3.x : sc3.y);
                k2.i(i5, "uInputColorTransfer");
                k2.i(nl2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
            }
            throw new kmf("The EXT_YUV_target extension is required for HDR editing input.");
        }
        k2.b = z2;
        sn4 sn4Var2 = xp5.b;
        sc3Var = sc3.l(k2, nl2Var, nl2Var2, da9.e);
        Executor executor2 = (Executor) this.g;
        ud3 ud3Var2 = (ud3) this.f;
        sc3Var.e = executor2;
        sc3Var.d = ud3Var2;
        kq2 kq2Var3 = vr5Var.a;
        sc3Var2 = vr5Var.b;
        if (sc3Var2 != null) {
        }
        vr5Var.b = sc3Var;
        kq2Var3.r(sc3Var);
        sc3Var.g(kq2Var3);
        q05 q05Var2 = (q05) this.d;
        sc3 sc3Var32 = vr5Var.b;
        sc3Var32.getClass();
        n41 n41Var32 = new n41(q05Var2, sc3Var32, (w05) this.i, (pmf) this.e);
        vr5Var.c = n41Var32;
        sc3 sc3Var42 = vr5Var.b;
        sc3Var42.getClass();
        sc3Var42.c = n41Var32;
        n41Var = vr5Var.c;
        if (n41Var != null) {
        }
        w05 w05Var2 = (w05) this.i;
        n41Var.getClass();
        w05Var2.g(n41Var);
        kq2 kq2Var22 = vr5Var.a;
        this.j = kq2Var22;
        kq2Var22.o(as4Var, i != 4);
    }

    public final void f(long j, long j2, boolean z) {
        ave aveVar = (ave) this.e;
        Context context = (Context) this.a;
        if (!z) {
            b();
            return;
        }
        boolean z2 = ((q31) this.i) == null;
        if (z2) {
            q31 q31Var = new q31(context, aveVar);
            this.i = q31Var;
            q31Var.a.setAutoRepeat(true);
            ((q31) this.i).a.f(R.raw.download_progress, 32, 32, null);
            ((q31) this.i).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            q31 q31Var2 = (q31) this.i;
            String str = (String) this.g;
            if (str == null) {
                str = md6.a0(null, null, 2131744091, (String) this.f);
            }
            q31Var2.setMultilineTitle(str);
            q31 q31Var3 = (q31) this.i;
            u31 u31Var = new u31(aveVar, context, true);
            u31Var.b = new zs0(this, (byte) 25);
            q31Var3.setButton(u31Var);
            e eVar = (e) this.d;
            this.j = eVar != null ? w31.g(eVar, (q31) this.i, -1) : w31.f((FrameLayout) this.c, (q31) this.i, -1);
        }
        if (j2 > 0) {
            ((q31) this.i).c.c(md6.a0(null, null, 2131744089, pm.j0(Math.min(j, j2), false, false), pm.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((w31) this.j).k(this.b);
        }
    }

    public cd1(e eVar, String str, Runnable runnable) {
        this.b = true;
        this.a = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.f = str;
        this.h = runnable;
    }

    public cd1(Context context, FrameLayout frameLayout, ave aveVar, String str, Runnable runnable) {
        this.b = true;
        this.a = context;
        this.c = frameLayout;
        this.d = null;
        this.e = aveVar;
        this.f = str;
        this.h = runnable;
    }

    public cd1(ix4 ix4Var) {
        this.a = ix4Var;
        this.c = new i88(this, (byte) 28);
        this.d = new reb(new Handler(ojf.B(), null));
    }
}
