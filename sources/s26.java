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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s26 {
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

    public s26(Context context, lq2 lq2Var, h95 h95Var, fke fkeVar, Executor executor, jj3 jj3Var, boolean z, boolean z2, boolean z3) {
        this.b = context;
        this.c = lq2Var;
        this.d = h95Var;
        this.e = fkeVar;
        this.g = executor;
        this.f = jj3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.a = z2;
        r26 r26Var = new r26(new lf4(h95Var, fkeVar, z, z2));
        sparseArray.put(1, r26Var);
        sparseArray.put(4, r26Var);
        sparseArray.put(2, new r26(new vm0(h95Var, fkeVar, z3)));
        sparseArray.put(3, new r26(new dod(h95Var, fkeVar)));
    }

    public static kn6 a(ye8 ye8Var, long j, long j2) {
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        return new kn6(jn6Var);
    }

    public final void b() {
        i4h.q(this.a);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        zo4 zo4Var = (zo4) this.f;
        zo4Var.getClass();
        ws5 ws5Var = (ws5) zo4Var.b;
        i4h.q(ws5Var.k);
        String str = ws5Var.l;
        String valueOf = String.valueOf(ws5Var.c.b());
        u5g.a("_HLS_pathway", str);
        u5g.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(yq9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        ye8 ye8Var = new ye8(((t55) this.b).createDataSource(), new kc3(build, 1, null, map, 0L, -1L, null, 0), 8, new bbh((byte) 27));
        ta7 ta7Var = (ta7) this.j;
        ta7Var.getClass();
        ta7Var.B0(ye8Var, (qs8) this.c, 0);
    }

    public final void c() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            r26 r26Var = (r26) sparseArray.get(sparseArray.keyAt(i));
            if (!r26Var.d) {
                r26Var.d = true;
                r26Var.a.l();
                hi3 hi3Var = r26Var.b;
                if (hi3Var != null) {
                    hi3Var.release();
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
    public final void d(int i, j05 j05Var) {
        int i2;
        int i3;
        String glGetString;
        hi3 hi3Var;
        hi3 hi3Var2;
        h61 h61Var;
        ((n95) this.i).getClass();
        SparseArray sparseArray = (SparseArray) this.h;
        String str = ghe.a;
        i4h.o(i, "Input type not registered: %s", sparseArray.indexOfKey(i) >= 0);
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            h61 h61Var2 = ((r26) sparseArray.get(sparseArray.keyAt(i4))).c;
            if (h61Var2 != null) {
                h61Var2.b = false;
            }
        }
        r26 r26Var = (r26) sparseArray.get(i);
        lq2 lq2Var = j05Var.a.L;
        lq2Var.getClass();
        int i5 = lq2Var.c;
        lq2 lq2Var2 = (lq2) this.c;
        Context context = (Context) this.b;
        if (i != 1) {
            if (i == 2 || i == 3) {
                tq9 tq9Var = hi3.w;
                i4h.q(i5 != 2 || i == 2);
                boolean h = lq2.h(lq2Var);
                boolean z = i == 2 && lq2Var2.a == 6;
                yg0 k = hi3.k(context, (h || z) ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, z ? R.raw.fragment_shader_transformation_ultra_hdr_es3 : h ? R.raw.fragment_shader_transformation_hdr_internal_es3 : R.raw.fragment_shader_transformation_sdr_internal_es2);
                if (!z) {
                    i4h.f(h || i5 == 2 || i5 == 3);
                    k.i(i5, "uInputColorTransfer");
                }
                if (h) {
                    k.i(lq2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
                }
                vv4 vv4Var = t06.b;
                tq9 tq9Var2 = tq9.e;
                if (i == 2) {
                    tq9Var2 = t06.u(new gi3());
                }
                hi3Var = hi3.l(k, lq2Var, lq2Var2, tq9Var2);
                Executor executor = (Executor) this.g;
                jj3 jj3Var = (jj3) this.f;
                hi3Var.e = executor;
                hi3Var.d = jj3Var;
                kv2 kv2Var = r26Var.a;
                hi3Var2 = r26Var.b;
                if (hi3Var2 != null) {
                    hi3Var2.release();
                }
                r26Var.b = hi3Var;
                kv2Var.q(hi3Var);
                hi3Var.g(kv2Var);
                h95 h95Var = (h95) this.d;
                hi3 hi3Var3 = r26Var.b;
                hi3Var3.getClass();
                h61 h61Var3 = new h61(h95Var, hi3Var3, (n95) this.i, (fke) this.e);
                r26Var.c = h61Var3;
                hi3 hi3Var4 = r26Var.b;
                hi3Var4.getClass();
                hi3Var4.c = h61Var3;
                h61Var = r26Var.c;
                if (h61Var != null) {
                    h61Var.b = true;
                }
                n95 n95Var = (n95) this.i;
                h61Var.getClass();
                n95Var.g(h61Var);
                kv2 kv2Var2 = r26Var.a;
                this.j = kv2Var2;
                kv2Var2.n(j05Var, i != 4);
            }
            if (i != 4) {
                throw new ake(ayb.i(i, "Unsupported input type "));
            }
        }
        boolean z2 = this.a;
        tq9 tq9Var3 = hi3.w;
        boolean h2 = lq2.h(lq2Var);
        if (h2) {
            i2 = R.raw.fragment_shader_transformation_external_yuv_es3;
            i3 = R.raw.vertex_shader_transformation_es3;
        } else {
            i2 = R.raw.fragment_shader_transformation_sdr_external_es2;
            i3 = R.raw.vertex_shader_transformation_es2;
        }
        yg0 k2 = hi3.k(context, i3, i2);
        if (h2) {
            if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
                try {
                    EGLDisplay p = ylf.p();
                    EGLContext h3 = ylf.h(EGL14.EGL_NO_CONTEXT, p, 2, ylf.a);
                    ylf.i(h3, p);
                    glGetString = GLES20.glGetString(7939);
                    ylf.k(h3, p);
                } catch (q95 unused) {
                }
            } else {
                glGetString = GLES20.glGetString(7939);
            }
            if (glGetString != null && glGetString.contains("GL_EXT_YUV_target")) {
                k2.h("uYuvToRgbColorTransform", lq2Var.b == 1 ? hi3.x : hi3.y);
                k2.i(i5, "uInputColorTransfer");
                k2.i(lq2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
            }
            throw new ake("The EXT_YUV_target extension is required for HDR editing input.");
        }
        k2.b = z2;
        vv4 vv4Var2 = t06.b;
        hi3Var = hi3.l(k2, lq2Var, lq2Var2, tq9.e);
        Executor executor2 = (Executor) this.g;
        jj3 jj3Var2 = (jj3) this.f;
        hi3Var.e = executor2;
        hi3Var.d = jj3Var2;
        kv2 kv2Var3 = r26Var.a;
        hi3Var2 = r26Var.b;
        if (hi3Var2 != null) {
        }
        r26Var.b = hi3Var;
        kv2Var3.q(hi3Var);
        hi3Var.g(kv2Var3);
        h95 h95Var2 = (h95) this.d;
        hi3 hi3Var32 = r26Var.b;
        hi3Var32.getClass();
        h61 h61Var32 = new h61(h95Var2, hi3Var32, (n95) this.i, (fke) this.e);
        r26Var.c = h61Var32;
        hi3 hi3Var42 = r26Var.b;
        hi3Var42.getClass();
        hi3Var42.c = h61Var32;
        h61Var = r26Var.c;
        if (h61Var != null) {
        }
        n95 n95Var2 = (n95) this.i;
        h61Var.getClass();
        n95Var2.g(h61Var);
        kv2 kv2Var22 = r26Var.a;
        this.j = kv2Var22;
        kv2Var22.n(j05Var, i != 4);
    }

    public s26(t55 t55Var) {
        this.b = t55Var;
        this.c = new qs8((Object) this, (byte) 18);
        this.d = new a1c(new Handler(ghe.B(), null));
    }
}
