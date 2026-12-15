// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.widget.FrameLayout;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class s89 implements m89, tpc, bk, yt5, a69, dqc, z59, pra, jm0, eh6, o2c, s7a, h55, h9, jf8, si9, OnSuccessListener, u9 {
    public final /* synthetic */ byte a;
    public Object b;

    public s89(vbe vbeVar) {
        this.a = (byte) 29;
        Charset charset = aje.a;
        this.b = vbeVar;
        vbeVar.a = this;
    }

    @Override // jm0
    public final int A0() {
        lva lvaVar = (lva) this.b;
        jm0 a = a();
        int A0 = (a == null || !lvaVar.d.g()) ? 0 : a.A0();
        jm0 d = d();
        if (d != null) {
            return hp2.f(lvaVar.a, d.A0(), A0);
        }
        return A0;
    }

    @Override // o2c
    public final void B(boolean z, float f) {
        ((g9b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // pra
    public final c8 B0(String str) {
        jva jvaVar = ((rsa) this.b).J;
        return jvaVar.d(0, 0, null, str, true, true, jvaVar.n0);
    }

    public final void C(int i, Object obj, tqe tqeVar) {
        vbe vbeVar = (vbe) this.b;
        vbeVar.m(i, 3);
        tqeVar.f((l7e) obj, vbeVar.a);
        vbeVar.m(i, 4);
    }

    public final void D(int i, Object obj, tqe tqeVar) {
        l7e l7eVar = (l7e) obj;
        vbe vbeVar = (vbe) this.b;
        vbeVar.o((i << 3) | 2);
        vbeVar.o(l7eVar.b(tqeVar));
        tqeVar.f(l7eVar, vbeVar.a);
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        ((up9) this.b).x0(i, i2, z);
    }

    @Override // jm0
    public final float J0() {
        lva lvaVar = (lva) this.b;
        jm0 a = a();
        jm0 d = d();
        float J0 = a != null ? a.J0() : -1.0f;
        float J02 = d != null ? d.J0() : J0;
        return (J02 < 0.0f || J0 < 0.0f) ? lvaVar.a < 0.5f ? J02 : J0 : bm.U1(J02, J0, lvaVar.a);
    }

    @Override // jm0
    public final float K0() {
        lva lvaVar = (lva) this.b;
        jm0 a = a();
        jm0 d = d();
        float K0 = a != null ? a.K0() : -1.0f;
        float K02 = d != null ? d.K0() : K0;
        return (K02 < 0.0f || K0 < 0.0f) ? lvaVar.a < 0.5f ? K02 : K0 : bm.U1(K02, K0, lvaVar.a);
    }

    @Override // jm0
    public final int K1() {
        u87 u87Var;
        lva lvaVar = (lva) this.b;
        jm0 a = a();
        int K1 = a != null ? a.K1() : 0;
        return (lvaVar.a >= 1.0f || (u87Var = lvaVar.d) == null) ? K1 : hp2.f(lvaVar.a, u87Var.getButtonsGlassBackgroundColor(), K1);
    }

    @Override // jm0
    public final int M() {
        lva lvaVar = (lva) this.b;
        jm0 a = a();
        int M = (a == null || !lvaVar.d.g()) ? 0 : a.M();
        jm0 d = d();
        if (d != null) {
            return hp2.f(lvaVar.a, d.M(), M);
        }
        return M;
    }

    public final jm0 a() {
        u87 u87Var = ((lva) this.b).d;
        if (u87Var != null) {
            return u87Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // si9
    public final void accept(Object obj, Object obj2) {
        ijd ijdVar = new ijd((TaskCompletionSource) obj2);
        fkd fkdVar = (fkd) ((ljd) obj).k();
        ri0 ri0Var = (ri0) this.b;
        Parcel e = fkdVar.e();
        int i = qjd.a;
        e.writeStrongBinder(ijdVar);
        qjd.c(e, ri0Var);
        fkdVar.f(e, 1);
    }

    @Override // m89
    public final void b(String str) {
        w89 w89Var = (w89) this.b;
        if (w89Var.getParentActivity() != null) {
            v11.u(w89Var.getParentActivity(), str);
        }
    }

    @Override // jm0
    public final float c1() {
        jm0 a = a();
        jm0 d = d();
        float c1 = a != null ? a.c1() : 0.0f;
        return d != null ? bm.U1(d.c1(), c1, ((lva) this.b).a) : c1;
    }

    public final jm0 d() {
        u87 u87Var;
        lva lvaVar = (lva) this.b;
        if (lvaVar.a >= 1.0f || (u87Var = lvaVar.d) == null) {
            return null;
        }
        return u87Var.getButtonsGlassColorProvider();
    }

    @Override // h55
    public final long e() {
        return ((yn7) this.b).i0;
    }

    @Override // pra
    public final c8 e2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        rsa rsaVar = (rsa) this.b;
        c8 e = rsaVar.J.e(0, i, str);
        if (z) {
            int i2 = eyb.j7;
            e.d(rsaVar.e0(i2), rsaVar.e0(i2));
        }
        e.setOnClickListener(new yy2(this, z2, runnable));
        return e;
    }

    @Override // dqc
    public final void f(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        sk8 sk8Var = secretMediaViewer.E;
        if (sk8Var != null) {
            long U = sk8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override // u9
    public final void g(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = qwd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            qwd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // jm0
    public final int g1() {
        jm0 a = a();
        jm0 d = d();
        int g1 = a != null ? a.g1() : 0;
        if (d != null) {
            return hp2.f(((lva) this.b).a, d.g1(), g1);
        }
        return g1;
    }

    @Override // a69
    public final Object get() {
        switch (this.a) {
            case 7:
                return new f3a(f3a.d, (Context) ((pd3) this.b).b, "com.google.android.datatransport.events");
            default:
                return new gka((jta) ((z59) this.b).get());
        }
    }

    @Override // s7a
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((pyb) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // dqc
    public final void h(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        sk8 sk8Var = secretMediaViewer.E;
        if (sk8Var != null) {
            sk8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
        }
    }

    @Override // jm0
    public final int h1() {
        jm0 a = a();
        jm0 d = d();
        int h1 = a != null ? a.h1() : 0;
        if (d != null) {
            return hp2.f(((lva) this.b).a, d.h1(), h1);
        }
        return h1;
    }

    @Override // eh6
    public final void i(hh6 hh6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 12:
                break;
            default:
                y68 y68Var = (y68) hh6Var;
                hcb hcbVar = (hcb) this.b;
                if (hcbVar.j) {
                    ch6 a = hcb.a(y68Var, j, j2);
                    kq kqVar = hcbVar.f;
                    kqVar.getClass();
                    kqVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // jm0
    public final int j0() {
        jm0 a = a();
        jm0 d = d();
        int j0 = a != null ? a.j0() : 0;
        if (d != null) {
            return hp2.f(((lva) this.b).a, d.j0(), j0);
        }
        return j0;
    }

    @Override // s7a
    public final void k(boolean z, float f) {
        ((pyb) this.b).e.E0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // eh6
    public final void l(hh6 hh6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 12:
                a93 a93Var = (a93) this.b;
                synchronized (zsd.b) {
                    z = zsd.c;
                }
                if (z) {
                    a93Var.a();
                    return;
                } else {
                    a93Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                y68 y68Var = (y68) hh6Var;
                if (((hcb) this.b).j) {
                    fcb fcbVar = (fcb) y68Var.f;
                    fcbVar.getClass();
                    hcb hcbVar = (hcb) this.b;
                    hcbVar.g = fcbVar;
                    hcbVar.c.e(new bra((Object) this, (Object) fcbVar, (byte) 26));
                    hcb hcbVar2 = (hcb) this.b;
                    Uri uri = hcbVar2.d;
                    uri.getClass();
                    Uri uri2 = fcbVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || qdf.a(uri3)[0] == -1) ? qdf.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    hcbVar2.d = uri;
                    long j3 = fcbVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    crb crbVar = ((hcb) this.b).h;
                    crbVar.getClass();
                    crbVar.a.postDelayed(new gcb((hcb) this.b, b), j3);
                    ch6 a = hcb.a(y68Var, j, j2);
                    kq kqVar = ((hcb) this.b).f;
                    kqVar.getClass();
                    kqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // h55
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        ((yn7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override // m89
    public final void o(n89 n89Var) {
        w89 w89Var = (w89) this.b;
        FrameLayout frameLayout = w89Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(n89Var);
        }
        if (w89Var.G == n89Var) {
            w89Var.G = null;
        }
        k99 k99Var = w89Var.d;
        if (k99Var != null) {
            k99Var.setScanHidden(false);
        }
    }

    @Override // tpc
    public final void onStateChanged(boolean z, int i) {
        ye9 ye9Var = (ye9) this.b;
        if (z && ye9Var.n.S() >= 0) {
            ye9Var.x = true;
        }
        ho8 ho8Var = ye9Var.f;
        j49 j49Var = ye9Var.y;
        ho8Var.a(z, true);
        bm.r(j49Var);
        if (z) {
            bm.g3(j49Var, 16L);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        std stdVar = (std) this.b;
        stdVar.h = (oja) obj;
        hb1 hb1Var = stdVar.g;
        if (hb1Var != null) {
            hb1Var.a();
        }
    }

    @Override // tpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // s7a
    public final int p0() {
        return ((pyb) this.b).b;
    }

    @Override // yt5
    public final void q(ImageReceiver imageReceiver) {
        ((lt9) this.b).u0(true);
    }

    @Override // eh6
    public final void r(hh6 hh6Var, long j, long j2, int i) {
        switch (this.a) {
            case 12:
                break;
            default:
                y68 y68Var = (y68) hh6Var;
                hcb hcbVar = (hcb) this.b;
                if (hcbVar.j) {
                    ch6 a = hcb.a(y68Var, j, j2);
                    kq kqVar = hcbVar.f;
                    kqVar.getClass();
                    kqVar.u(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    public final void s(cn9 cn9Var) {
        z7c z7cVar = (z7c) this.b;
        z7cVar.b = cn9Var;
        Iterator it = ((LinkedList) z7cVar.c).iterator();
        while (it.hasNext()) {
            ((vhd) it.next()).b();
        }
        ((LinkedList) z7cVar.c).clear();
    }

    @Override // jf8
    public final Object w(en9 en9Var) {
        r1a r1aVar = (r1a) this.b;
        r1aVar.a = en9Var;
        return r1aVar;
    }

    @Override // pra
    public final void w0() {
        ((rsa) this.b).J.a(-1);
    }

    @Override // eh6
    public final fh6 z(hh6 hh6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 12:
                ((a93) this.b).a.y(iOException);
                return w37.y;
            default:
                y68 y68Var = (y68) hh6Var;
                fh6 fh6Var = w37.y;
                hcb hcbVar = (hcb) this.b;
                if (hcbVar.j) {
                    int i2 = iOException instanceof xo5 ? ((xo5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        w37 w37Var = hcbVar.i;
                        w37Var.getClass();
                        w37Var.d0(null);
                        crb crbVar = hcbVar.h;
                        crbVar.getClass();
                        crbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) y68Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    lqd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            fcb fcbVar = hcbVar.g;
                            if (fcbVar != null) {
                                long j4 = fcbVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        crb crbVar2 = hcbVar.h;
                        crbVar2.getClass();
                        crbVar2.a.postDelayed(new gcb(hcbVar, b), j3);
                    } else {
                        z = true;
                    }
                    hcbVar.c.e(new ic8(this, iOException, z));
                    ch6 a = hcb.a(y68Var, j, j2);
                    kq kqVar = hcbVar.f;
                    kqVar.getClass();
                    kqVar.s(a, 8, iOException, z);
                }
                return fh6Var;
        }
    }

    @Override // tpc
    public final void onRenderedFirstFrame() {
    }

    public /* synthetic */ s89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ s89(kjd kjdVar, ri0 ri0Var) {
        this.a = (byte) 25;
        this.b = ri0Var;
    }

    public /* synthetic */ s89() {
        this.a = (byte) 21;
    }

    @Override // s7a
    public final void A() {
    }

    @Override // o2c
    public final void b0() {
    }

    @Override // o2c
    public final void y() {
    }

    @Override // o2c
    public final void F(float f) {
    }

    @Override // o2c
    public final void G(boolean z) {
    }

    @Override // o2c
    public final void L(float f) {
    }

    @Override // o2c
    public final void P(long j) {
    }

    @Override // o2c
    public final void Q(boolean z) {
    }

    @Override // o2c
    public final void U(float f) {
    }

    @Override // o2c
    public final void X(float f) {
    }

    @Override // o2c
    public final void a0(float f) {
    }

    @Override // o2c
    public final void c(int i) {
    }

    @Override // o2c
    public final void e0(float f) {
    }

    @Override // o2c
    public final void j(float f) {
    }

    @Override // o2c
    public final void k0(long j) {
    }

    @Override // o2c
    public final void n(float f) {
    }

    @Override // tpc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // tpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // tpc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // tpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // o2c
    public final void I(float f, int i) {
    }

    @Override // o2c
    public final void R(float f, int i) {
    }

    @Override // o2c
    public final void Z(float f, int i) {
    }

    @Override // o2c
    public final void f0(int i, long j) {
    }

    @Override // tpc
    public final void onError(vpc vpcVar, Exception exc) {
    }

    @Override // o2c
    public final void p(long j, boolean z) {
    }

    @Override // yt5
    public final void x(int i, Drawable drawable) {
    }

    private final void u(hh6 hh6Var, long j, long j2, boolean z) {
    }

    private final void v(hh6 hh6Var, long j, long j2, int i) {
    }

    @Override // tpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // yt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
