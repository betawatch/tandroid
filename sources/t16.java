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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t16 {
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

    public t16(Context context, rp2 rp2Var, e85 e85Var, pyc pycVar, Executor executor, ni3 ni3Var, boolean z, boolean z2, boolean z3) {
        this.b = context;
        this.c = rp2Var;
        this.d = e85Var;
        this.e = pycVar;
        this.g = executor;
        this.f = ni3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.a = z2;
        s16 s16Var = new s16(new oe4(e85Var, pycVar, z, z2));
        sparseArray.put(1, s16Var);
        sparseArray.put(4, s16Var);
        sparseArray.put(2, new s16(new yl0(e85Var, pycVar, z3)));
        sparseArray.put(3, new s16(new x2c(e85Var, pycVar)));
    }

    public static im6 a(od8 od8Var, long j, long j2) {
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        return new im6(hm6Var);
    }

    public final void b() {
        nif.q(this.a);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        br4 br4Var = (br4) this.f;
        br4Var.getClass();
        yr5 yr5Var = (yr5) br4Var.b;
        nif.q(yr5Var.k);
        String str = yr5Var.l;
        String valueOf = String.valueOf(yr5Var.c.b());
        sje.a("_HLS_pathway", str);
        sje.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(mp9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        od8 od8Var = new od8(((qa5) this.b).createDataSource(), new ob3(build, 1, null, map, 0L, -1L, null, 0), 8, new ipf((byte) 27));
        p97 p97Var = (p97) this.j;
        p97Var.getClass();
        p97Var.A0(od8Var, (pf9) this.c, 0);
    }

    public final void c() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            s16 s16Var = (s16) sparseArray.get(sparseArray.keyAt(i));
            if (!s16Var.d) {
                s16Var.d = true;
                s16Var.a.l();
                lh3 lh3Var = s16Var.b;
                if (lh3Var != null) {
                    lh3Var.release();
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
    public final void d(int i, kz4 kz4Var) {
        int i2;
        int i3;
        String glGetString;
        lh3 lh3Var;
        lh3 lh3Var2;
        n51 n51Var;
        ((k85) this.i).getClass();
        SparseArray sparseArray = (SparseArray) this.h;
        String str = ovc.a;
        nif.o(i, "Input type not registered: %s", sparseArray.indexOfKey(i) >= 0);
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            n51 n51Var2 = ((s16) sparseArray.get(sparseArray.keyAt(i4))).c;
            if (n51Var2 != null) {
                n51Var2.b = false;
            }
        }
        s16 s16Var = (s16) sparseArray.get(i);
        rp2 rp2Var = kz4Var.a.L;
        rp2Var.getClass();
        int i5 = rp2Var.c;
        rp2 rp2Var2 = (rp2) this.c;
        Context context = (Context) this.b;
        if (i != 1) {
            if (i == 2 || i == 3) {
                hp9 hp9Var = lh3.w;
                nif.q(i5 != 2 || i == 2);
                boolean h = rp2.h(rp2Var);
                boolean z = i == 2 && rp2Var2.a == 6;
                ag0 k = lh3.k(context, (h || z) ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, z ? R.raw.fragment_shader_transformation_ultra_hdr_es3 : h ? R.raw.fragment_shader_transformation_hdr_internal_es3 : R.raw.fragment_shader_transformation_sdr_internal_es2);
                if (!z) {
                    nif.f(h || i5 == 2 || i5 == 3);
                    k.i(i5, "uInputColorTransfer");
                }
                if (h) {
                    k.i(rp2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
                }
                xu4 xu4Var = uz5.b;
                hp9 hp9Var2 = hp9.e;
                if (i == 2) {
                    hp9Var2 = uz5.u(new kh3());
                }
                lh3Var = lh3.l(k, rp2Var, rp2Var2, hp9Var2);
                Executor executor = (Executor) this.g;
                ni3 ni3Var = (ni3) this.f;
                lh3Var.e = executor;
                lh3Var.d = ni3Var;
                pu2 pu2Var = s16Var.a;
                lh3Var2 = s16Var.b;
                if (lh3Var2 != null) {
                    lh3Var2.release();
                }
                s16Var.b = lh3Var;
                pu2Var.q(lh3Var);
                lh3Var.g(pu2Var);
                e85 e85Var = (e85) this.d;
                lh3 lh3Var3 = s16Var.b;
                lh3Var3.getClass();
                n51 n51Var3 = new n51(e85Var, lh3Var3, (k85) this.i, (pyc) this.e);
                s16Var.c = n51Var3;
                lh3 lh3Var4 = s16Var.b;
                lh3Var4.getClass();
                lh3Var4.c = n51Var3;
                n51Var = s16Var.c;
                if (n51Var != null) {
                    n51Var.b = true;
                }
                k85 k85Var = (k85) this.i;
                n51Var.getClass();
                k85Var.g(n51Var);
                pu2 pu2Var2 = s16Var.a;
                this.j = pu2Var2;
                pu2Var2.n(kz4Var, i != 4);
            }
            if (i != 4) {
                throw new kyc(le9.l(i, "Unsupported input type "));
            }
        }
        boolean z2 = this.a;
        hp9 hp9Var3 = lh3.w;
        boolean h2 = rp2.h(rp2Var);
        if (h2) {
            i2 = R.raw.fragment_shader_transformation_external_yuv_es3;
            i3 = R.raw.vertex_shader_transformation_es3;
        } else {
            i2 = R.raw.fragment_shader_transformation_sdr_external_es2;
            i3 = R.raw.vertex_shader_transformation_es2;
        }
        ag0 k2 = lh3.k(context, i3, i2);
        if (h2) {
            if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
                try {
                    EGLDisplay p = c0e.p();
                    EGLContext h3 = c0e.h(EGL14.EGL_NO_CONTEXT, p, 2, c0e.a);
                    c0e.i(h3, p);
                    glGetString = GLES20.glGetString(7939);
                    c0e.k(h3, p);
                } catch (n85 unused) {
                }
            } else {
                glGetString = GLES20.glGetString(7939);
            }
            if (glGetString != null && glGetString.contains("GL_EXT_YUV_target")) {
                k2.h("uYuvToRgbColorTransform", rp2Var.b == 1 ? lh3.x : lh3.y);
                k2.i(i5, "uInputColorTransfer");
                k2.i(rp2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
            }
            throw new kyc("The EXT_YUV_target extension is required for HDR editing input.");
        }
        k2.b = z2;
        xu4 xu4Var2 = uz5.b;
        lh3Var = lh3.l(k2, rp2Var, rp2Var2, hp9.e);
        Executor executor2 = (Executor) this.g;
        ni3 ni3Var2 = (ni3) this.f;
        lh3Var.e = executor2;
        lh3Var.d = ni3Var2;
        pu2 pu2Var3 = s16Var.a;
        lh3Var2 = s16Var.b;
        if (lh3Var2 != null) {
        }
        s16Var.b = lh3Var;
        pu2Var3.q(lh3Var);
        lh3Var.g(pu2Var3);
        e85 e85Var2 = (e85) this.d;
        lh3 lh3Var32 = s16Var.b;
        lh3Var32.getClass();
        n51 n51Var32 = new n51(e85Var2, lh3Var32, (k85) this.i, (pyc) this.e);
        s16Var.c = n51Var32;
        lh3 lh3Var42 = s16Var.b;
        lh3Var42.getClass();
        lh3Var42.c = n51Var32;
        n51Var = s16Var.c;
        if (n51Var != null) {
        }
        k85 k85Var2 = (k85) this.i;
        n51Var.getClass();
        k85Var2.g(n51Var);
        pu2 pu2Var22 = s16Var.a;
        this.j = pu2Var22;
        pu2Var22.n(kz4Var, i != 4);
    }

    public t16(qa5 qa5Var) {
        this.b = qa5Var;
        this.c = new pf9((Object) this, (byte) 14);
        this.d = new fzb(new Handler(ovc.B(), null));
    }
}
