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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class r89 implements l89, rpc, bk, xt5, z59, bqc, y59, ora, jm0, dh6, m2c, r7a, g55, h9, if8, ri9, OnSuccessListener, u9 {
    public final /* synthetic */ byte a;
    public Object b;

    public r89(tbe tbeVar) {
        this.a = (byte) 29;
        Charset charset = yie.a;
        this.b = tbeVar;
        tbeVar.a = this;
    }

    @Override // jm0
    public final int A0() {
        kva kvaVar = (kva) this.b;
        jm0 d = d();
        int A0 = (d == null || !kvaVar.d.g()) ? 0 : d.A0();
        jm0 o = o();
        if (o != null) {
            return hp2.f(kvaVar.a, o.A0(), A0);
        }
        return A0;
    }

    @Override // m2c
    public final void B(boolean z, float f) {
        ((f9b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // ora
    public final c8 B0(String str) {
        iva ivaVar = ((qsa) this.b).J;
        return ivaVar.d(0, 0, null, str, true, true, ivaVar.n0);
    }

    public final void C(int i, Object obj, rqe rqeVar) {
        tbe tbeVar = (tbe) this.b;
        tbeVar.m(i, 3);
        rqeVar.f((j7e) obj, tbeVar.a);
        tbeVar.m(i, 4);
    }

    public final void D(int i, Object obj, rqe rqeVar) {
        j7e j7eVar = (j7e) obj;
        tbe tbeVar = (tbe) this.b;
        tbeVar.o((i << 3) | 2);
        tbeVar.o(j7eVar.b(rqeVar));
        rqeVar.f(j7eVar, tbeVar.a);
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        ((tp9) this.b).x0(i, i2, z);
    }

    @Override // jm0
    public final float J0() {
        kva kvaVar = (kva) this.b;
        jm0 d = d();
        jm0 o = o();
        float J0 = d != null ? d.J0() : -1.0f;
        float J02 = o != null ? o.J0() : J0;
        return (J02 < 0.0f || J0 < 0.0f) ? kvaVar.a < 0.5f ? J02 : J0 : bm.U1(J02, J0, kvaVar.a);
    }

    @Override // jm0
    public final float K0() {
        kva kvaVar = (kva) this.b;
        jm0 d = d();
        jm0 o = o();
        float K0 = d != null ? d.K0() : -1.0f;
        float K02 = o != null ? o.K0() : K0;
        return (K02 < 0.0f || K0 < 0.0f) ? kvaVar.a < 0.5f ? K02 : K0 : bm.U1(K02, K0, kvaVar.a);
    }

    @Override // jm0
    public final int K1() {
        t87 t87Var;
        kva kvaVar = (kva) this.b;
        jm0 d = d();
        int K1 = d != null ? d.K1() : 0;
        return (kvaVar.a >= 1.0f || (t87Var = kvaVar.d) == null) ? K1 : hp2.f(kvaVar.a, t87Var.getButtonsGlassBackgroundColor(), K1);
    }

    @Override // jm0
    public final int M() {
        kva kvaVar = (kva) this.b;
        jm0 d = d();
        int M = (d == null || !kvaVar.d.g()) ? 0 : d.M();
        jm0 o = o();
        if (o != null) {
            return hp2.f(kvaVar.a, o.M(), M);
        }
        return M;
    }

    @Override // l89
    public final void a(String str) {
        v89 v89Var = (v89) this.b;
        if (v89Var.getParentActivity() != null) {
            v11.u(v89Var.getParentActivity(), str);
        }
    }

    @Override // ri9
    public final void accept(Object obj, Object obj2) {
        gjd gjdVar = new gjd((TaskCompletionSource) obj2);
        dkd dkdVar = (dkd) ((jjd) obj).k();
        ri0 ri0Var = (ri0) this.b;
        Parcel e = dkdVar.e();
        int i = ojd.a;
        e.writeStrongBinder(gjdVar);
        ojd.c(e, ri0Var);
        dkdVar.f(e, 1);
    }

    @Override // l89
    public final void b(m89 m89Var) {
        v89 v89Var = (v89) this.b;
        FrameLayout frameLayout = v89Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(m89Var);
        }
        if (v89Var.G == m89Var) {
            v89Var.G = null;
        }
        j99 j99Var = v89Var.d;
        if (j99Var != null) {
            j99Var.setScanHidden(false);
        }
    }

    @Override // jm0
    public final float c1() {
        jm0 d = d();
        jm0 o = o();
        float c1 = d != null ? d.c1() : 0.0f;
        return o != null ? bm.U1(o.c1(), c1, ((kva) this.b).a) : c1;
    }

    public final jm0 d() {
        t87 t87Var = ((kva) this.b).d;
        if (t87Var != null) {
            return t87Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // g55
    public final long e() {
        return ((xn7) this.b).i0;
    }

    @Override // ora
    public final c8 e2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        qsa qsaVar = (qsa) this.b;
        c8 e = qsaVar.J.e(0, i, str);
        if (z) {
            int i2 = cyb.j7;
            e.d(qsaVar.e0(i2), qsaVar.e0(i2));
        }
        e.setOnClickListener(new yy2(this, z2, runnable));
        return e;
    }

    @Override // bqc
    public final void f(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        rk8 rk8Var = secretMediaViewer.E;
        if (rk8Var != null) {
            long U = rk8Var.U();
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
        int i = owd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            owd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // jm0
    public final int g1() {
        jm0 d = d();
        jm0 o = o();
        int g1 = d != null ? d.g1() : 0;
        if (o != null) {
            return hp2.f(((kva) this.b).a, o.g1(), g1);
        }
        return g1;
    }

    @Override // z59
    public final Object get() {
        switch (this.a) {
            case 7:
                return new e3a(e3a.d, (Context) ((pd3) this.b).b, "com.google.android.datatransport.events");
            default:
                return new fka((ita) ((y59) this.b).get());
        }
    }

    @Override // r7a
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((nyb) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // bqc
    public final void h(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        rk8 rk8Var = secretMediaViewer.E;
        if (rk8Var != null) {
            rk8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
        }
    }

    @Override // jm0
    public final int h1() {
        jm0 d = d();
        jm0 o = o();
        int h1 = d != null ? d.h1() : 0;
        if (o != null) {
            return hp2.f(((kva) this.b).a, o.h1(), h1);
        }
        return h1;
    }

    @Override // dh6
    public final void i(gh6 gh6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 12:
                break;
            default:
                x68 x68Var = (x68) gh6Var;
                gcb gcbVar = (gcb) this.b;
                if (gcbVar.j) {
                    bh6 a = gcb.a(x68Var, j, j2);
                    kq kqVar = gcbVar.f;
                    kqVar.getClass();
                    kqVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // jm0
    public final int j0() {
        jm0 d = d();
        jm0 o = o();
        int j0 = d != null ? d.j0() : 0;
        if (o != null) {
            return hp2.f(((kva) this.b).a, o.j0(), j0);
        }
        return j0;
    }

    @Override // r7a
    public final void k(boolean z, float f) {
        ((nyb) this.b).e.E0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // dh6
    public final void l(gh6 gh6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 12:
                a93 a93Var = (a93) this.b;
                synchronized (xsd.b) {
                    z = xsd.c;
                }
                if (z) {
                    a93Var.a();
                    return;
                } else {
                    a93Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                x68 x68Var = (x68) gh6Var;
                if (((gcb) this.b).j) {
                    ecb ecbVar = (ecb) x68Var.f;
                    ecbVar.getClass();
                    gcb gcbVar = (gcb) this.b;
                    gcbVar.g = ecbVar;
                    gcbVar.c.e(new ara((Object) this, (Object) ecbVar, (byte) 26));
                    gcb gcbVar2 = (gcb) this.b;
                    Uri uri = gcbVar2.d;
                    uri.getClass();
                    Uri uri2 = ecbVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || odf.a(uri3)[0] == -1) ? odf.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    gcbVar2.d = uri;
                    long j3 = ecbVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    yqb yqbVar = ((gcb) this.b).h;
                    yqbVar.getClass();
                    yqbVar.a.postDelayed(new fcb((gcb) this.b, b), j3);
                    bh6 a = gcb.a(x68Var, j, j2);
                    kq kqVar = ((gcb) this.b).f;
                    kqVar.getClass();
                    kqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // g55
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        ((xn7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    public final jm0 o() {
        t87 t87Var;
        kva kvaVar = (kva) this.b;
        if (kvaVar.a >= 1.0f || (t87Var = kvaVar.d) == null) {
            return null;
        }
        return t87Var.getButtonsGlassColorProvider();
    }

    @Override // rpc
    public final void onStateChanged(boolean z, int i) {
        xe9 xe9Var = (xe9) this.b;
        if (z && xe9Var.n.S() >= 0) {
            xe9Var.x = true;
        }
        go8 go8Var = xe9Var.f;
        i49 i49Var = xe9Var.y;
        go8Var.a(z, true);
        bm.r(i49Var);
        if (z) {
            bm.g3(i49Var, 16L);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        qtd qtdVar = (qtd) this.b;
        qtdVar.h = (nja) obj;
        hb1 hb1Var = qtdVar.g;
        if (hb1Var != null) {
            hb1Var.a();
        }
    }

    @Override // rpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // r7a
    public final int p0() {
        return ((nyb) this.b).b;
    }

    @Override // xt5
    public final void q(ImageReceiver imageReceiver) {
        ((kt9) this.b).u0(true);
    }

    @Override // dh6
    public final void r(gh6 gh6Var, long j, long j2, int i) {
        switch (this.a) {
            case 12:
                break;
            default:
                x68 x68Var = (x68) gh6Var;
                gcb gcbVar = (gcb) this.b;
                if (gcbVar.j) {
                    bh6 a = gcb.a(x68Var, j, j2);
                    kq kqVar = gcbVar.f;
                    kqVar.getClass();
                    kqVar.u(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    public final void s(bn9 bn9Var) {
        x7c x7cVar = (x7c) this.b;
        x7cVar.b = bn9Var;
        Iterator it = ((LinkedList) x7cVar.c).iterator();
        while (it.hasNext()) {
            ((thd) it.next()).b();
        }
        ((LinkedList) x7cVar.c).clear();
    }

    @Override // if8
    public final Object w(dn9 dn9Var) {
        q1a q1aVar = (q1a) this.b;
        q1aVar.a = dn9Var;
        return q1aVar;
    }

    @Override // ora
    public final void w0() {
        ((qsa) this.b).J.a(-1);
    }

    @Override // dh6
    public final eh6 z(gh6 gh6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 12:
                ((a93) this.b).a.y(iOException);
                return v37.y;
            default:
                x68 x68Var = (x68) gh6Var;
                eh6 eh6Var = v37.y;
                gcb gcbVar = (gcb) this.b;
                if (gcbVar.j) {
                    int i2 = iOException instanceof wo5 ? ((wo5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        v37 v37Var = gcbVar.i;
                        v37Var.getClass();
                        v37Var.d0(null);
                        yqb yqbVar = gcbVar.h;
                        yqbVar.getClass();
                        yqbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) x68Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    jqd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            ecb ecbVar = gcbVar.g;
                            if (ecbVar != null) {
                                long j4 = ecbVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        yqb yqbVar2 = gcbVar.h;
                        yqbVar2.getClass();
                        yqbVar2.a.postDelayed(new fcb(gcbVar, b), j3);
                    } else {
                        z = true;
                    }
                    gcbVar.c.e(new hc8(this, iOException, z));
                    bh6 a = gcb.a(x68Var, j, j2);
                    kq kqVar = gcbVar.f;
                    kqVar.getClass();
                    kqVar.s(a, 8, iOException, z);
                }
                return eh6Var;
        }
    }

    @Override // rpc
    public final void onRenderedFirstFrame() {
    }

    public /* synthetic */ r89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ r89(ijd ijdVar, ri0 ri0Var) {
        this.a = (byte) 25;
        this.b = ri0Var;
    }

    public /* synthetic */ r89() {
        this.a = (byte) 21;
    }

    @Override // r7a
    public final void A() {
    }

    @Override // m2c
    public final void b0() {
    }

    @Override // m2c
    public final void y() {
    }

    @Override // m2c
    public final void F(float f) {
    }

    @Override // m2c
    public final void G(boolean z) {
    }

    @Override // m2c
    public final void L(float f) {
    }

    @Override // m2c
    public final void P(long j) {
    }

    @Override // m2c
    public final void Q(boolean z) {
    }

    @Override // m2c
    public final void U(float f) {
    }

    @Override // m2c
    public final void X(float f) {
    }

    @Override // m2c
    public final void a0(float f) {
    }

    @Override // m2c
    public final void c(int i) {
    }

    @Override // m2c
    public final void e0(float f) {
    }

    @Override // m2c
    public final void j(float f) {
    }

    @Override // m2c
    public final void k0(long j) {
    }

    @Override // m2c
    public final void n(float f) {
    }

    @Override // rpc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // rpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // rpc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // rpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // m2c
    public final void I(float f, int i) {
    }

    @Override // m2c
    public final void R(float f, int i) {
    }

    @Override // m2c
    public final void Z(float f, int i) {
    }

    @Override // m2c
    public final void f0(int i, long j) {
    }

    @Override // rpc
    public final void onError(tpc tpcVar, Exception exc) {
    }

    @Override // m2c
    public final void p(long j, boolean z) {
    }

    @Override // xt5
    public final void x(int i, Drawable drawable) {
    }

    private final void u(gh6 gh6Var, long j, long j2, boolean z) {
    }

    private final void v(gh6 gh6Var, long j, long j2, int i) {
    }

    @Override // rpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // xt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
