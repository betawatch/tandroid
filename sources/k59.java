// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.util.Log;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class k59 implements l59, ja9, atc, bk, ku5, w79, ltc, v79, jta, im0, sh6, f5c, p9a, s55, h9, zg8, pk9, OnSuccessListener, u9 {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ k59(umd umdVar, ri0 ri0Var) {
        this.a = (byte) 26;
        this.b = ri0Var;
    }

    @Override // l59
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        ((sr9) this.b).x0(i, i2, z);
    }

    @Override // im0
    public final int H0() {
        im0 a = a();
        im0 n = n();
        int H0 = a != null ? a.H0() : 0;
        if (n != null) {
            return fp2.f(((mxa) this.b).a, n.H0(), H0);
        }
        return H0;
    }

    @Override // jta
    public final void I0() {
        ((kua) this.b).h.a(-1);
    }

    @Override // sh6
    public final th6 K(vh6 vh6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 13:
                ((v83) this.b).a.y(iOException);
                return b57.y;
            default:
                r88 r88Var = (r88) vh6Var;
                th6 th6Var = b57.y;
                deb debVar = (deb) this.b;
                if (debVar.j) {
                    int i2 = iOException instanceof kp5 ? ((kp5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        b57 b57Var = debVar.i;
                        b57Var.getClass();
                        b57Var.g0(null);
                        ktb ktbVar = debVar.h;
                        ktbVar.getClass();
                        ktbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) r88Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    rtd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            beb bebVar = debVar.g;
                            if (bebVar != null) {
                                long j4 = bebVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        ktb ktbVar2 = debVar.h;
                        ktbVar2.getClass();
                        ktbVar2.a.postDelayed(new ceb(debVar, b), j3);
                    } else {
                        z = true;
                    }
                    debVar.c.e(new n68(this, iOException, z));
                    qh6 a = deb.a(r88Var, j, j2);
                    kq kqVar = debVar.f;
                    kqVar.getClass();
                    kqVar.t(a, 8, iOException, z);
                }
                return th6Var;
        }
    }

    @Override // jta
    public final c8 M0(String str) {
        kxa kxaVar = ((kua) this.b).h;
        return kxaVar.d(0, 0, null, str, true, true, kxaVar.n0);
    }

    @Override // im0
    public final int P0() {
        mxa mxaVar = (mxa) this.b;
        im0 a = a();
        int P0 = (a == null || !mxaVar.d.g()) ? 0 : a.P0();
        im0 n = n();
        if (n != null) {
            return fp2.f(mxaVar.a, n.P0(), P0);
        }
        return P0;
    }

    @Override // im0
    public final int P1() {
        im0 a = a();
        im0 n = n();
        int P1 = a != null ? a.P1() : 0;
        if (n != null) {
            return fp2.f(((mxa) this.b).a, n.P1(), P1);
        }
        return P1;
    }

    @Override // im0
    public final float S0() {
        mxa mxaVar = (mxa) this.b;
        im0 a = a();
        im0 n = n();
        float S0 = a != null ? a.S0() : -1.0f;
        float S02 = n != null ? n.S0() : S0;
        return (S02 < 0.0f || S0 < 0.0f) ? mxaVar.a < 0.5f ? S02 : S0 : bm.V1(S02, S0, mxaVar.a);
    }

    @Override // im0
    public final float T0() {
        mxa mxaVar = (mxa) this.b;
        im0 a = a();
        im0 n = n();
        float T0 = a != null ? a.T0() : -1.0f;
        float T02 = n != null ? n.T0() : T0;
        return (T02 < 0.0f || T0 < 0.0f) ? mxaVar.a < 0.5f ? T02 : T0 : bm.V1(T02, T0, mxaVar.a);
    }

    public final im0 a() {
        y97 y97Var = ((mxa) this.b).d;
        if (y97Var != null) {
            return y97Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        smd smdVar = new smd((TaskCompletionSource) obj2);
        pnd pndVar = (pnd) ((vmd) obj).k();
        ri0 ri0Var = (ri0) this.b;
        Parcel e = pndVar.e();
        int i = and.a;
        e.writeStrongBinder(smdVar);
        and.c(e, ri0Var);
        pndVar.f(e, 1);
    }

    @Override // ltc, m9a
    public final void c(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        lm8 lm8Var = secretMediaViewer.E;
        if (lm8Var != null) {
            long U = lm8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override // sh6
    public final void d(vh6 vh6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 13:
                break;
            default:
                r88 r88Var = (r88) vh6Var;
                deb debVar = (deb) this.b;
                if (debVar.j) {
                    qh6 a = deb.a(r88Var, j, j2);
                    kq kqVar = debVar.f;
                    kqVar.getClass();
                    kqVar.p(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // l59
    public final void e(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    @Override // ltc, m9a
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        lm8 lm8Var = secretMediaViewer.E;
        if (lm8Var != null) {
            lm8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
        }
    }

    @Override // w79
    public final Object get() {
        switch (this.a) {
            case 8:
                return new b5a(b5a.d, (Context) ((lx5) this.b).a, "com.google.android.datatransport.events");
            default:
                return new fma((cva) ((v79) this.b).get());
        }
    }

    @Override // p9a
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((a1c) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // s55
    public final long h() {
        return ((cp7) this.b).i0;
    }

    @Override // u9
    public final void i(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = d0e.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            d0e.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // im0
    public final int j() {
        y97 y97Var;
        mxa mxaVar = (mxa) this.b;
        im0 a = a();
        int j = a != null ? a.j() : 0;
        return (mxaVar.a >= 1.0f || (y97Var = mxaVar.d) == null) ? j : fp2.f(mxaVar.a, y97Var.getButtonsGlassBackgroundColor(), j);
    }

    @Override // p9a
    public final void l(boolean z, float f) {
        ((a1c) this.b).e.E0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // sh6
    public final void m(vh6 vh6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 13:
                v83 v83Var = (v83) this.b;
                synchronized (gwd.b) {
                    z = gwd.c;
                }
                if (z) {
                    v83Var.a();
                    return;
                } else {
                    v83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                r88 r88Var = (r88) vh6Var;
                if (((deb) this.b).j) {
                    beb bebVar = (beb) r88Var.f;
                    bebVar.getClass();
                    deb debVar = (deb) this.b;
                    debVar.g = bebVar;
                    debVar.c.e(new c7b((Object) this, (Object) bebVar, (byte) 6));
                    deb debVar2 = (deb) this.b;
                    Uri uri = debVar2.d;
                    uri.getClass();
                    Uri uri2 = bebVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || xgf.a(uri3)[0] == -1) ? xgf.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    debVar2.d = uri;
                    long j3 = bebVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    ktb ktbVar = ((deb) this.b).h;
                    ktbVar.getClass();
                    ktbVar.a.postDelayed(new ceb((deb) this.b, b), j3);
                    qh6 a = deb.a(r88Var, j, j2);
                    kq kqVar = ((deb) this.b).f;
                    kqVar.getClass();
                    kqVar.q(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // p9a
    public final int m0() {
        return ((a1c) this.b).b;
    }

    @Override // jta
    public final c8 m2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        kua kuaVar = (kua) this.b;
        c8 e = kuaVar.h.e(0, i, str);
        if (z) {
            int i2 = p0c.j7;
            e.d(kuaVar.d0(i2), kuaVar.d0(i2));
        }
        e.setOnClickListener(new vy2(this, z2, runnable));
        return e;
    }

    public final im0 n() {
        y97 y97Var;
        mxa mxaVar = (mxa) this.b;
        if (mxaVar.a >= 1.0f || (y97Var = mxaVar.d) == null) {
            return null;
        }
        return y97Var.getButtonsGlassColorProvider();
    }

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
        ((iv9) this.b).u0(true);
    }

    @Override // atc
    public final void onStateChanged(boolean z, int i) {
        vg9 vg9Var = (vg9) this.b;
        if (z && vg9Var.n.S() >= 0) {
            vg9Var.x = true;
        }
        zp8 zp8Var = vg9Var.f;
        j69 j69Var = vg9Var.y;
        zp8Var.a(z, true);
        bm.r(j69Var);
        if (z) {
            bm.h3(j69Var, 16L);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        dxd dxdVar = (dxd) this.b;
        dxdVar.h = (nla) obj;
        eb1 eb1Var = dxdVar.g;
        if (eb1Var != null) {
            eb1Var.a();
        }
    }

    @Override // atc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final void q(on9 on9Var) {
        gt2 gt2Var = (gt2) this.b;
        gt2Var.a = on9Var;
        Iterator it = ((LinkedList) gt2Var.b).iterator();
        while (it.hasNext()) {
            ((hld) it.next()).b();
        }
        ((LinkedList) gt2Var.b).clear();
    }

    @Override // ja9
    public final void r(String str) {
        sa9 sa9Var = (sa9) this.b;
        if (sa9Var.getParentActivity() != null) {
            s11.u(sa9Var.getParentActivity(), str);
        }
    }

    @Override // im0
    public final int r0() {
        mxa mxaVar = (mxa) this.b;
        im0 a = a();
        int r0 = (a == null || !mxaVar.d.g()) ? 0 : a.r0();
        im0 n = n();
        if (n != null) {
            return fp2.f(mxaVar.a, n.r0(), r0);
        }
        return r0;
    }

    @Override // ja9
    public final void s(ka9 ka9Var) {
        sa9 sa9Var = (sa9) this.b;
        FrameLayout frameLayout = sa9Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(ka9Var);
        }
        if (sa9Var.G == ka9Var) {
            sa9Var.G = null;
        }
        hb9 hb9Var = sa9Var.d;
        if (hb9Var != null) {
            hb9Var.setScanHidden(false);
        }
    }

    @Override // sh6
    public final void u(vh6 vh6Var, long j, long j2, int i) {
        switch (this.a) {
            case 13:
                break;
            default:
                r88 r88Var = (r88) vh6Var;
                deb debVar = (deb) this.b;
                if (debVar.j) {
                    qh6 a = deb.a(r88Var, j, j2);
                    kq kqVar = debVar.f;
                    kqVar.getClass();
                    kqVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // f5c
    public final void v(boolean z, float f) {
        ((bbb) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // zg8
    public final Object x(cp9 cp9Var) {
        m3a m3aVar = (m3a) this.b;
        m3aVar.a = cp9Var;
        return m3aVar;
    }

    @Override // im0
    public final float x1() {
        im0 a = a();
        im0 n = n();
        float x1 = a != null ? a.x1() : 0.0f;
        return n != null ? bm.V1(n.x1(), x1, ((mxa) this.b).a) : x1;
    }

    @Override // im0
    public final int y1() {
        im0 a = a();
        im0 n = n();
        int y1 = a != null ? a.y1() : 0;
        if (n != null) {
            return fp2.f(((mxa) this.b).a, n.y1(), y1);
        }
        return y1;
    }

    @Override // s55
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        ((cp7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override // atc
    public final void onRenderedFirstFrame() {
    }

    public /* synthetic */ k59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ k59() {
        this.a = (byte) 22;
    }

    @Override // p9a
    public final void A() {
    }

    @Override // f5c
    public final void c0() {
    }

    @Override // f5c
    public final void t() {
    }

    @Override // f5c
    public final void C(float f) {
    }

    @Override // f5c
    public final void E(boolean z) {
    }

    @Override // f5c
    public final void I(float f) {
    }

    @Override // f5c
    public final void O(long j) {
    }

    @Override // f5c
    public final void P(boolean z) {
    }

    @Override // f5c
    public final void V(float f) {
    }

    @Override // f5c
    public final void Y(float f) {
    }

    @Override // f5c
    public final void b(int i) {
    }

    @Override // f5c
    public final void b0(float f) {
    }

    @Override // f5c
    public final void f(float f) {
    }

    @Override // f5c
    public final void g0(float f) {
    }

    @Override // f5c
    public final void i0(long j) {
    }

    @Override // f5c
    public final void k(float f) {
    }

    @Override // atc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // atc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // atc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // atc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
    }

    @Override // f5c
    public final void H(float f, int i) {
    }

    @Override // f5c
    public final void T(float f, int i) {
    }

    @Override // f5c
    public final void a0(float f, int i) {
    }

    @Override // f5c
    public final void h0(int i, long j) {
    }

    @Override // atc
    public final void onError(ctc ctcVar, Exception exc) {
    }

    @Override // f5c
    public final void p(long j, boolean z) {
    }

    private final void B(vh6 vh6Var, long j, long j2, int i) {
    }

    private final void y(vh6 vh6Var, long j, long j2, boolean z) {
    }

    @Override // atc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // ku5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
