// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iv9 implements sj8, ss7 {
    public static iv9 w;
    public vj8 a;
    public xyb c;
    public boolean d;
    public tj8 e;
    public hv9 f;
    public gv9 h;
    public final int r;
    public long s;
    public final fv9 b = new fv9(this);
    public final js6 n = new js6(this, (byte) 27);

    public iv9(int i) {
        this.r = i;
        ws7.f(i).a(this, ws7.x2);
        ws7.f(i).a(this, ws7.C2);
    }

    public static ed2 b() {
        tyb tybVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ed2 ed2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || ed2Var == null || (tybVar = ed2Var.b) == null || !tybVar.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return ed2Var;
    }

    public static boolean c() {
        vj8 vj8Var;
        iv9 iv9Var = w;
        return (iv9Var == null || (vj8Var = iv9Var.a) == null || !vj8Var.g()) ? false : true;
    }

    public static void d(Activity activity) {
        wj8 i;
        if (b() != null) {
            iv9 iv9Var = w;
            if (iv9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                iv9 iv9Var2 = new iv9(sharedInstance != null ? sharedInstance.getAccount() : zhf.w0);
                w = iv9Var2;
                iv9Var = iv9Var2;
            }
            vj8 vj8Var = iv9Var.a;
            if (vj8Var == null || !vj8Var.f()) {
                iv9Var.a = gd3.c().h(iv9Var);
            }
            vj8 vj8Var2 = iv9Var.a;
            if (vj8Var2.c != 0 || (i = vj8Var2.i(activity, null, true)) == null) {
                return;
            }
            tj8 tj8Var = new tj8(i);
            iv9Var.e = tj8Var;
            iv9Var.b.a = tj8Var;
            iv9Var.a();
            iv9Var.s = SystemClock.elapsedRealtime();
            js6 js6Var = iv9Var.n;
            pm.r(js6Var);
            pm.i3(js6Var, 700L);
            rd5 rd5Var = rd5.r5;
            if (rd5Var != null) {
                rd5Var.dismiss();
            }
            ev9 ev9Var = ev9.T0;
            if (ev9Var != null) {
                ev9Var.dismiss();
            }
            pm.h3(new uj6((byte) 24));
        }
    }

    public static void j(boolean z) {
        rd5 rd5Var = rd5.r5;
        if (rd5Var != null && rd5Var.getWindow() != null) {
            rd5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        ev9 ev9Var = ev9.T0;
        if (ev9Var == null || ev9Var.getWindow() == null) {
            return;
        }
        ev9Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void n() {
        ed2 b = b();
        iv9 iv9Var = w;
        if (b != null) {
            if (iv9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                iv9Var = new iv9(sharedInstance != null ? sharedInstance.getAccount() : zhf.w0);
                w = iv9Var;
            }
            vj8 vj8Var = iv9Var.a;
            if (vj8Var == null || !vj8Var.f()) {
                iv9Var.a = gd3.c().h(iv9Var);
            }
            w.a();
            w.a.e();
            return;
        }
        if (iv9Var != null) {
            w = null;
            int i = iv9Var.r;
            ws7.f(i).n(iv9Var, ws7.x2);
            ws7.f(i).n(iv9Var, ws7.C2);
            vj8 vj8Var2 = iv9Var.a;
            if (vj8Var2 != null) {
                iv9Var.a = null;
                vj8Var2.h();
            }
            iv9Var.h();
        }
    }

    @Override // sj8
    public final boolean B(boolean z, float f, d3a d3aVar) {
        return false;
    }

    @Override // sj8
    public final boolean D() {
        return false;
    }

    @Override // sj8
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override // sj8
    public final View J(LaunchActivity launchActivity) {
        return new hv9(this, launchActivity);
    }

    @Override // sj8
    public final void K(View view) {
        if (view == this.f) {
            j(false);
        }
        hv9 hv9Var = this.f;
        if (view == hv9Var) {
            hv9Var.b = false;
            pm.r(hv9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        hv9 hv9Var2 = (hv9) view;
        hv9Var2.b = false;
        pm.r(hv9Var2.e);
        hv9Var2.a.d.e();
    }

    @Override // sj8
    public final boolean M() {
        return false;
    }

    @Override // sj8
    public final void N(View view) {
        j(true);
    }

    @Override // sj8
    public final View O() {
        return null;
    }

    @Override // sj8
    public final boolean P() {
        return ev9.T0 != null && rd5.s5;
    }

    @Override // sj8
    public final void R(wj8 wj8Var) {
        tj8 tj8Var = new tj8(wj8Var);
        this.e = tj8Var;
        this.b.a = tj8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        js6 js6Var = this.n;
        pm.r(js6Var);
        pm.i3(js6Var, 700L);
    }

    @Override // sj8
    public final int S() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // sj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int X() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        ed2 b = b();
        if (b != null) {
            ArrayList arrayList = b.f;
            if (!arrayList.isEmpty()) {
                f = ((fd2) arrayList.get(0)).c;
                if (f <= 0.0f) {
                    return Math.round(f * 1000.0f);
                }
                return 16;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // sj8
    public final boolean Z() {
        return b() != null;
    }

    public final void a() {
        xyb xybVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ed2 b = b();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || b == null || b.f.isEmpty()) {
            xybVar = null;
        } else {
            fd2 fd2Var = (fd2) b.f.get(0);
            xybVar = fd2Var.a;
            z = fd2Var.b;
        }
        xyb xybVar2 = this.c;
        if (xybVar == xybVar2 && z == this.d) {
            return;
        }
        if (xybVar2 != null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.removeExtraRemoteSink(this.c, this.d, this.b);
            }
            this.c = null;
        }
        if (xybVar == null || sharedInstance == null || !sharedInstance.addExtraRemoteSink(xybVar, z, this.b)) {
            return;
        }
        this.c = xybVar;
        this.d = z;
        StringBuilder sb = new StringBuilder("bound ");
        sb.append(z ? xybVar.presentationEndpoint : xybVar.videoEndpoint);
        String sb2 = sb.toString();
        if (n21.a) {
            qe4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // sj8
    public final boolean c0() {
        return false;
    }

    @Override // sj8
    public final nl8 d0() {
        return null;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.x2 || i == ws7.C2) {
            a();
            hv9 hv9Var = this.f;
            if (hv9Var != null) {
                hv9Var.a();
            }
        }
    }

    @Override // sj8
    public final boolean e0() {
        return false;
    }

    @Override // sj8
    public final void f0() {
        this.a = null;
        if (this.f != null) {
            j(false);
        }
        h();
        pm.h3(new uj6((byte) 24));
        pm.h3(new uj6((byte) 23));
    }

    @Override // sj8
    public final boolean g() {
        return true;
    }

    @Override // sj8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        pm.r(this.n);
        gv9 gv9Var = this.h;
        if (gv9Var != null) {
            gv9Var.a.J();
            VideoFrame videoFrame = gv9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                gv9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        tj8 tj8Var = this.e;
        if (tj8Var != null) {
            tj8Var.a();
            this.e = null;
        }
        if (this.c != null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.removeExtraRemoteSink(this.c, this.d, this.b);
            }
            this.c = null;
        }
    }

    @Override // sj8
    public final void i0(View view) {
        hv9 hv9Var = (hv9) view;
        this.f = hv9Var;
        if (!hv9Var.b) {
            hv9Var.b = true;
            pm.i3(hv9Var.e, 500L);
        }
        hv9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // sj8
    public final long k() {
        return 0L;
    }

    @Override // sj8
    public final void k0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (sharedInstance == null || launchActivity == null || b() == null) {
            vj8 vj8Var = this.a;
            if (vj8Var != null) {
                vj8Var.b();
                return;
            }
            return;
        }
        if (rd5.r5 == null && ev9.T0 == null) {
            rd5.O0(launchActivity, l5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            tj8 tj8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new li9(this, tj8Var, (byte) 4));
            pm.h3(new uj6((byte) 24));
        }
    }

    @Override // sj8
    public final void l(View view) {
        j(false);
        hv9 hv9Var = this.f;
        if (view == hv9Var) {
            hv9Var.b = false;
            pm.r(hv9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // sj8
    public final int m() {
        return 10;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // sj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        ed2 b = b();
        if (b != null) {
            ArrayList arrayList = b.f;
            if (!arrayList.isEmpty()) {
                f = ((fd2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // sj8
    public final ts9 p0() {
        return null;
    }

    @Override // sj8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        tj8 tj8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (tj8Var != null) {
            tj8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // sj8
    public final float q0() {
        return 0.0f;
    }

    @Override // sj8
    public final boolean t() {
        return false;
    }

    @Override // sj8
    public final boolean u0() {
        return false;
    }

    @Override // sj8
    public final boolean w0() {
        return true;
    }

    @Override // sj8
    public final boolean x() {
        return true;
    }

    @Override // sj8
    public final boolean y0() {
        return false;
    }

    @Override // sj8
    public final void U() {
    }

    @Override // sj8
    public final void e() {
    }

    @Override // sj8
    public final void i() {
    }

    @Override // sj8
    public final void Y(float f) {
    }

    @Override // sj8
    public final void f(long j) {
    }

    @Override // sj8
    public final void z0(int i) {
    }

    @Override // sj8
    public final void r0(int i, ArrayList arrayList) {
    }

    @Override // sj8
    public final void t0(Canvas canvas, int i, int i2) {
    }
}
