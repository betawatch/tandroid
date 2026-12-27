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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q26 {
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

    public q26(Context context, kq2 kq2Var, g95 g95Var, qie qieVar, Executor executor, ij3 ij3Var, boolean z, boolean z2, boolean z3) {
        this.b = context;
        this.c = kq2Var;
        this.d = g95Var;
        this.e = qieVar;
        this.g = executor;
        this.f = ij3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.a = z2;
        p26 p26Var = new p26(new kf4(g95Var, qieVar, z, z2));
        sparseArray.put(1, p26Var);
        sparseArray.put(4, p26Var);
        sparseArray.put(2, new p26(new vm0(g95Var, qieVar, z3)));
        sparseArray.put(3, new p26(new umd(g95Var, qieVar)));
    }

    public static in6 a(yd8 yd8Var, long j, long j2) {
        hn6 hn6Var = new hn6(yd8Var.a, yd8Var.b, j);
        kkb kkbVar = yd8Var.d;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        return new in6(hn6Var);
    }

    public final void b() {
        v2h.q(this.a);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        yo4 yo4Var = (yo4) this.f;
        yo4Var.getClass();
        us5 us5Var = (us5) yo4Var.b;
        v2h.q(us5Var.k);
        String str = us5Var.l;
        String valueOf = String.valueOf(us5Var.c.b());
        l4g.a("_HLS_pathway", str);
        l4g.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(zp9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        yd8 yd8Var = new yd8(((s55) this.b).createDataSource(), new jc3(build, 1, null, map, 0L, -1L, null, 0), 8, new m9h((byte) 27));
        fa7 fa7Var = (fa7) this.j;
        fa7Var.getClass();
        fa7Var.B0(yd8Var, (qr8) this.c, 0);
    }

    public final void c() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            p26 p26Var = (p26) sparseArray.get(sparseArray.keyAt(i));
            if (!p26Var.d) {
                p26Var.d = true;
                p26Var.a.l();
                gi3 gi3Var = p26Var.b;
                if (gi3Var != null) {
                    gi3Var.release();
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
    public final void d(int i, i05 i05Var) {
        int i2;
        int i3;
        String glGetString;
        gi3 gi3Var;
        gi3 gi3Var2;
        g61 g61Var;
        ((m95) this.i).getClass();
        SparseArray sparseArray = (SparseArray) this.h;
        String str = ufe.a;
        v2h.o(i, "Input type not registered: %s", sparseArray.indexOfKey(i) >= 0);
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            g61 g61Var2 = ((p26) sparseArray.get(sparseArray.keyAt(i4))).c;
            if (g61Var2 != null) {
                g61Var2.b = false;
            }
        }
        p26 p26Var = (p26) sparseArray.get(i);
        kq2 kq2Var = i05Var.a.L;
        kq2Var.getClass();
        int i5 = kq2Var.c;
        kq2 kq2Var2 = (kq2) this.c;
        Context context = (Context) this.b;
        if (i != 1) {
            if (i == 2 || i == 3) {
                up9 up9Var = gi3.w;
                v2h.q(i5 != 2 || i == 2);
                boolean h = kq2.h(kq2Var);
                boolean z = i == 2 && kq2Var2.a == 6;
                yg0 k = gi3.k(context, (h || z) ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, z ? R.raw.fragment_shader_transformation_ultra_hdr_es3 : h ? R.raw.fragment_shader_transformation_hdr_internal_es3 : R.raw.fragment_shader_transformation_sdr_internal_es2);
                if (!z) {
                    v2h.f(h || i5 == 2 || i5 == 3);
                    k.i(i5, "uInputColorTransfer");
                }
                if (h) {
                    k.i(kq2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
                }
                uv4 uv4Var = r06.b;
                up9 up9Var2 = up9.e;
                if (i == 2) {
                    up9Var2 = r06.u(new fi3());
                }
                gi3Var = gi3.l(k, kq2Var, kq2Var2, up9Var2);
                Executor executor = (Executor) this.g;
                ij3 ij3Var = (ij3) this.f;
                gi3Var.e = executor;
                gi3Var.d = ij3Var;
                jv2 jv2Var = p26Var.a;
                gi3Var2 = p26Var.b;
                if (gi3Var2 != null) {
                    gi3Var2.release();
                }
                p26Var.b = gi3Var;
                jv2Var.q(gi3Var);
                gi3Var.g(jv2Var);
                g95 g95Var = (g95) this.d;
                gi3 gi3Var3 = p26Var.b;
                gi3Var3.getClass();
                g61 g61Var3 = new g61(g95Var, gi3Var3, (m95) this.i, (qie) this.e);
                p26Var.c = g61Var3;
                gi3 gi3Var4 = p26Var.b;
                gi3Var4.getClass();
                gi3Var4.c = g61Var3;
                g61Var = p26Var.c;
                if (g61Var != null) {
                    g61Var.b = true;
                }
                m95 m95Var = (m95) this.i;
                g61Var.getClass();
                m95Var.g(g61Var);
                jv2 jv2Var2 = p26Var.a;
                this.j = jv2Var2;
                jv2Var2.n(i05Var, i != 4);
            }
            if (i != 4) {
                throw new lie(uwb.i(i, "Unsupported input type "));
            }
        }
        boolean z2 = this.a;
        up9 up9Var3 = gi3.w;
        boolean h2 = kq2.h(kq2Var);
        if (h2) {
            i2 = R.raw.fragment_shader_transformation_external_yuv_es3;
            i3 = R.raw.vertex_shader_transformation_es3;
        } else {
            i2 = R.raw.fragment_shader_transformation_sdr_external_es2;
            i3 = R.raw.vertex_shader_transformation_es2;
        }
        yg0 k2 = gi3.k(context, i3, i2);
        if (h2) {
            if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
                try {
                    EGLDisplay p = qkf.p();
                    EGLContext h3 = qkf.h(EGL14.EGL_NO_CONTEXT, p, 2, qkf.a);
                    qkf.i(h3, p);
                    glGetString = GLES20.glGetString(7939);
                    qkf.k(h3, p);
                } catch (p95 unused) {
                }
            } else {
                glGetString = GLES20.glGetString(7939);
            }
            if (glGetString != null && glGetString.contains("GL_EXT_YUV_target")) {
                k2.h("uYuvToRgbColorTransform", kq2Var.b == 1 ? gi3.x : gi3.y);
                k2.i(i5, "uInputColorTransfer");
                k2.i(kq2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
            }
            throw new lie("The EXT_YUV_target extension is required for HDR editing input.");
        }
        k2.b = z2;
        uv4 uv4Var2 = r06.b;
        gi3Var = gi3.l(k2, kq2Var, kq2Var2, up9.e);
        Executor executor2 = (Executor) this.g;
        ij3 ij3Var2 = (ij3) this.f;
        gi3Var.e = executor2;
        gi3Var.d = ij3Var2;
        jv2 jv2Var3 = p26Var.a;
        gi3Var2 = p26Var.b;
        if (gi3Var2 != null) {
        }
        p26Var.b = gi3Var;
        jv2Var3.q(gi3Var);
        gi3Var.g(jv2Var3);
        g95 g95Var2 = (g95) this.d;
        gi3 gi3Var32 = p26Var.b;
        gi3Var32.getClass();
        g61 g61Var32 = new g61(g95Var2, gi3Var32, (m95) this.i, (qie) this.e);
        p26Var.c = g61Var32;
        gi3 gi3Var42 = p26Var.b;
        gi3Var42.getClass();
        gi3Var42.c = g61Var32;
        g61Var = p26Var.c;
        if (g61Var != null) {
        }
        m95 m95Var2 = (m95) this.i;
        g61Var.getClass();
        m95Var2.g(g61Var);
        jv2 jv2Var22 = p26Var.a;
        this.j = jv2Var22;
        jv2Var22.n(i05Var, i != 4);
    }

    public q26(s55 s55Var) {
        this.b = s55Var;
        this.c = new qr8((Object) this, (byte) 18);
        this.d = new tzb(new Handler(ufe.B(), null));
    }
}
