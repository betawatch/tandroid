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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class a36 {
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

    public a36(Context context, tq2 tq2Var, n95 n95Var, a1d a1dVar, Executor executor, sj3 sj3Var, boolean z, boolean z2, boolean z3) {
        this.b = context;
        this.c = tq2Var;
        this.d = n95Var;
        this.e = a1dVar;
        this.g = executor;
        this.f = sj3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.a = z2;
        z26 z26Var = new z26(new sf4(n95Var, a1dVar, z, z2));
        sparseArray.put(1, z26Var);
        sparseArray.put(4, z26Var);
        sparseArray.put(2, new z26(new zm0(n95Var, a1dVar, z3)));
        sparseArray.put(3, new z26(new y4c(n95Var, a1dVar)));
    }

    public static rn6 a(df8 df8Var, long j, long j2) {
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        return new rn6(qn6Var);
    }

    public final void b() {
        alf.q(this.a);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        up4 up4Var = (up4) this.f;
        up4Var.getClass();
        ft5 ft5Var = (ft5) up4Var.b;
        alf.q(ft5Var.k);
        String str = ft5Var.l;
        String valueOf = String.valueOf(ft5Var.c.b());
        ime.a("_HLS_pathway", str);
        ime.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(er9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        df8 df8Var = new df8(((g75) this.b).createDataSource(), new sc3(build, 1, null, map, 0L, -1L, null, 0), 8, new vrf((byte) 27));
        bb7 bb7Var = (bb7) this.j;
        bb7Var.getClass();
        bb7Var.C0(df8Var, (zp8) this.c, 0);
    }

    public final void c() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            z26 z26Var = (z26) sparseArray.get(sparseArray.keyAt(i));
            if (!z26Var.d) {
                z26Var.d = true;
                z26Var.a.l();
                qi3 qi3Var = z26Var.b;
                if (qi3Var != null) {
                    qi3Var.release();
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
    public final void d(int i, p05 p05Var) {
        int i2;
        int i3;
        String glGetString;
        qi3 qi3Var;
        qi3 qi3Var2;
        n61 n61Var;
        ((t95) this.i).getClass();
        SparseArray sparseArray = (SparseArray) this.h;
        String str = ayc.a;
        alf.o(i, "Input type not registered: %s", sparseArray.indexOfKey(i) >= 0);
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            n61 n61Var2 = ((z26) sparseArray.get(sparseArray.keyAt(i4))).c;
            if (n61Var2 != null) {
                n61Var2.b = false;
            }
        }
        z26 z26Var = (z26) sparseArray.get(i);
        tq2 tq2Var = p05Var.a.L;
        tq2Var.getClass();
        int i5 = tq2Var.c;
        tq2 tq2Var2 = (tq2) this.c;
        Context context = (Context) this.b;
        if (i != 1) {
            if (i == 2 || i == 3) {
                zq9 zq9Var = qi3.w;
                alf.q(i5 != 2 || i == 2);
                boolean h = tq2.h(tq2Var);
                boolean z = i == 2 && tq2Var2.a == 6;
                bh0 k = qi3.k(context, (h || z) ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, z ? R.raw.fragment_shader_transformation_ultra_hdr_es3 : h ? R.raw.fragment_shader_transformation_hdr_internal_es3 : R.raw.fragment_shader_transformation_sdr_internal_es2);
                if (!z) {
                    alf.f(h || i5 == 2 || i5 == 3);
                    k.i(i5, "uInputColorTransfer");
                }
                if (h) {
                    k.i(tq2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
                }
                bw4 bw4Var = b16.b;
                zq9 zq9Var2 = zq9.e;
                if (i == 2) {
                    zq9Var2 = b16.u(new pi3());
                }
                qi3Var = qi3.l(k, tq2Var, tq2Var2, zq9Var2);
                Executor executor = (Executor) this.g;
                sj3 sj3Var = (sj3) this.f;
                qi3Var.e = executor;
                qi3Var.d = sj3Var;
                sv2 sv2Var = z26Var.a;
                qi3Var2 = z26Var.b;
                if (qi3Var2 != null) {
                    qi3Var2.release();
                }
                z26Var.b = qi3Var;
                sv2Var.q(qi3Var);
                qi3Var.g(sv2Var);
                n95 n95Var = (n95) this.d;
                qi3 qi3Var3 = z26Var.b;
                qi3Var3.getClass();
                n61 n61Var3 = new n61(n95Var, qi3Var3, (t95) this.i, (a1d) this.e);
                z26Var.c = n61Var3;
                qi3 qi3Var4 = z26Var.b;
                qi3Var4.getClass();
                qi3Var4.c = n61Var3;
                n61Var = z26Var.c;
                if (n61Var != null) {
                    n61Var.b = true;
                }
                t95 t95Var = (t95) this.i;
                n61Var.getClass();
                t95Var.g(n61Var);
                sv2 sv2Var2 = z26Var.a;
                this.j = sv2Var2;
                sv2Var2.n(p05Var, i != 4);
            }
            if (i != 4) {
                throw new v0d(dg9.m(i, "Unsupported input type "));
            }
        }
        boolean z2 = this.a;
        zq9 zq9Var3 = qi3.w;
        boolean h2 = tq2.h(tq2Var);
        if (h2) {
            i2 = R.raw.fragment_shader_transformation_external_yuv_es3;
            i3 = R.raw.vertex_shader_transformation_es3;
        } else {
            i2 = R.raw.fragment_shader_transformation_sdr_external_es2;
            i3 = R.raw.vertex_shader_transformation_es2;
        }
        bh0 k2 = qi3.k(context, i3, i2);
        if (h2) {
            if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
                try {
                    EGLDisplay p = q2e.p();
                    EGLContext h3 = q2e.h(EGL14.EGL_NO_CONTEXT, p, 2, q2e.a);
                    q2e.i(h3, p);
                    glGetString = GLES20.glGetString(7939);
                    q2e.k(h3, p);
                } catch (w95 unused) {
                }
            } else {
                glGetString = GLES20.glGetString(7939);
            }
            if (glGetString != null && glGetString.contains("GL_EXT_YUV_target")) {
                k2.h("uYuvToRgbColorTransform", tq2Var.b == 1 ? qi3.x : qi3.y);
                k2.i(i5, "uInputColorTransfer");
                k2.i(tq2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
            }
            throw new v0d("The EXT_YUV_target extension is required for HDR editing input.");
        }
        k2.b = z2;
        bw4 bw4Var2 = b16.b;
        qi3Var = qi3.l(k2, tq2Var, tq2Var2, zq9.e);
        Executor executor2 = (Executor) this.g;
        sj3 sj3Var2 = (sj3) this.f;
        qi3Var.e = executor2;
        qi3Var.d = sj3Var2;
        sv2 sv2Var3 = z26Var.a;
        qi3Var2 = z26Var.b;
        if (qi3Var2 != null) {
        }
        z26Var.b = qi3Var;
        sv2Var3.q(qi3Var);
        qi3Var.g(sv2Var3);
        n95 n95Var2 = (n95) this.d;
        qi3 qi3Var32 = z26Var.b;
        qi3Var32.getClass();
        n61 n61Var32 = new n61(n95Var2, qi3Var32, (t95) this.i, (a1d) this.e);
        z26Var.c = n61Var32;
        qi3 qi3Var42 = z26Var.b;
        qi3Var42.getClass();
        qi3Var42.c = n61Var32;
        n61Var = z26Var.c;
        if (n61Var != null) {
        }
        t95 t95Var2 = (t95) this.i;
        n61Var.getClass();
        t95Var2.g(n61Var);
        sv2 sv2Var22 = z26Var.a;
        this.j = sv2Var22;
        sv2Var22.n(p05Var, i != 4);
    }

    public a36(g75 g75Var) {
        this.b = g75Var;
        this.c = new zp8(this, (byte) 23);
        this.d = new h1c(new Handler(ayc.B(), null));
    }
}
