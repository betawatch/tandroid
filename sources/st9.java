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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class st9 implements lg8, ap7 {
    public static st9 w;
    public og8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public mg8 e;
    public rt9 f;
    public qt9 h;
    public final int r;
    public long s;
    public final pt9 b = new pt9(this);
    public final uj7 n = new uj7(this, (byte) 22);

    public st9(int i) {
        this.r = i;
        ep7.f(i).a(this, ep7.w2);
        ep7.f(i).a(this, ep7.B2);
    }

    public static dd2 c() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        dd2 dd2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || dd2Var == null || (groupCall = dd2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return dd2Var;
    }

    public static boolean d() {
        og8 og8Var;
        st9 st9Var = w;
        return (st9Var == null || (og8Var = st9Var.a) == null || !og8Var.g()) ? false : true;
    }

    public static void e(Activity activity) {
        pg8 i;
        if (c() != null) {
            st9 st9Var = w;
            if (st9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                st9 st9Var2 = new st9(sharedInstance != null ? sharedInstance.getAccount() : pdc.t0);
                w = st9Var2;
                st9Var = st9Var2;
            }
            og8 og8Var = st9Var.a;
            if (og8Var == null || !og8Var.f()) {
                st9Var.a = oc3.b().k(st9Var);
            }
            og8 og8Var2 = st9Var.a;
            if (og8Var2.c != 0 || (i = og8Var2.i(activity, null, true)) == null) {
                return;
            }
            mg8 mg8Var = new mg8(i);
            st9Var.e = mg8Var;
            st9Var.b.a = mg8Var;
            st9Var.a();
            st9Var.s = SystemClock.elapsedRealtime();
            uj7 uj7Var = st9Var.n;
            gl.r(uj7Var);
            gl.e3(uj7Var, 700L);
            ha5 ha5Var = ha5.s5;
            if (ha5Var != null) {
                ha5Var.dismiss();
            }
            ot9 ot9Var = ot9.Q0;
            if (ot9Var != null) {
                ot9Var.dismiss();
            }
            gl.d3(new uh6((byte) 22));
        }
    }

    public static void h(boolean z) {
        ha5 ha5Var = ha5.s5;
        if (ha5Var != null && ha5Var.getWindow() != null) {
            ha5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        ot9 ot9Var = ot9.Q0;
        if (ot9Var == null || ot9Var.getWindow() == null) {
            return;
        }
        ot9Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        dd2 c = c();
        st9 st9Var = w;
        if (c != null) {
            if (st9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                st9Var = new st9(sharedInstance != null ? sharedInstance.getAccount() : pdc.t0);
                w = st9Var;
            }
            og8 og8Var = st9Var.a;
            if (og8Var == null || !og8Var.f()) {
                st9Var.a = oc3.b().k(st9Var);
            }
            w.a();
            w.a.e();
            return;
        }
        if (st9Var != null) {
            w = null;
            int i = st9Var.r;
            ep7.f(i).n(st9Var, ep7.w2);
            ep7.f(i).n(st9Var, ep7.B2);
            og8 og8Var2 = st9Var.a;
            if (og8Var2 != null) {
                st9Var.a = null;
                og8Var2.h();
            }
            st9Var.f();
        }
    }

    @Override // lg8
    public final boolean A0() {
        return true;
    }

    @Override // lg8
    public final boolean E() {
        return true;
    }

    @Override // lg8
    public final boolean E0() {
        return false;
    }

    @Override // lg8
    public final boolean G(boolean z, float f, n1a n1aVar) {
        return false;
    }

    @Override // lg8
    public final boolean H() {
        return false;
    }

    @Override // lg8
    public final void J(Rect rect) {
        rect.setEmpty();
    }

    @Override // lg8
    public final View K(LaunchActivity launchActivity) {
        return new rt9(this, launchActivity);
    }

    @Override // lg8
    public final void L(View view) {
        if (view == this.f) {
            h(false);
        }
        rt9 rt9Var = this.f;
        if (view == rt9Var) {
            rt9Var.b = false;
            gl.r(rt9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        rt9 rt9Var2 = (rt9) view;
        rt9Var2.b = false;
        gl.r(rt9Var2.e);
        rt9Var2.a.d.e();
    }

    @Override // lg8
    public final void N(View view) {
        h(true);
    }

    @Override // lg8
    public final View P() {
        return null;
    }

    @Override // lg8
    public final boolean Q() {
        return ot9.Q0 != null && ha5.t5;
    }

    @Override // lg8
    public final void R(pg8 pg8Var) {
        mg8 mg8Var = new mg8(pg8Var);
        this.e = mg8Var;
        this.b.a = mg8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        uj7 uj7Var = this.n;
        gl.r(uj7Var);
        gl.e3(uj7Var, 700L);
    }

    @Override // lg8
    public final int S() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // lg8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int U() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        dd2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((ed2) arrayList.get(0)).c;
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

    @Override // lg8
    public final boolean X() {
        return c() != null;
    }

    @Override // lg8
    public final boolean Y() {
        return false;
    }

    public final void a() {
        TLRPC.GroupCallParticipant groupCallParticipant;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        dd2 c = c();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || c == null || c.f.isEmpty()) {
            groupCallParticipant = null;
        } else {
            ed2 ed2Var = (ed2) c.f.get(0);
            groupCallParticipant = ed2Var.a;
            z = ed2Var.b;
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = this.c;
        if (groupCallParticipant == groupCallParticipant2 && z == this.d) {
            return;
        }
        if (groupCallParticipant2 != null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.removeExtraRemoteSink(this.c, this.d, this.b);
            }
            this.c = null;
        }
        if (groupCallParticipant == null || sharedInstance == null || !sharedInstance.addExtraRemoteSink(groupCallParticipant, z, this.b)) {
            return;
        }
        this.c = groupCallParticipant;
        this.d = z;
        StringBuilder sb = new StringBuilder("bound ");
        sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
        String sb2 = sb.toString();
        if (g11.a) {
            yc4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // lg8
    public final fi8 a0() {
        return null;
    }

    @Override // lg8
    public final boolean d0() {
        return false;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.w2 || i == ep7.B2) {
            a();
            rt9 rt9Var = this.f;
            if (rt9Var != null) {
                rt9Var.a();
            }
        }
    }

    public final void f() {
        gl.r(this.n);
        qt9 qt9Var = this.h;
        if (qt9Var != null) {
            qt9Var.a.K();
            VideoFrame videoFrame = qt9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                qt9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        mg8 mg8Var = this.e;
        if (mg8Var != null) {
            mg8Var.a();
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

    @Override // lg8
    public final void g0() {
        this.a = null;
        if (this.f != null) {
            h(false);
        }
        f();
        gl.d3(new uh6((byte) 22));
        gl.d3(new uh6((byte) 21));
    }

    @Override // lg8
    public final long getDuration() {
        return 0L;
    }

    @Override // lg8
    public final boolean i() {
        return true;
    }

    @Override // lg8
    public final long k() {
        return 0L;
    }

    @Override // lg8
    public final void l(View view) {
        h(false);
        rt9 rt9Var = this.f;
        if (view == rt9Var) {
            rt9Var.b = false;
            gl.r(rt9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // lg8
    public final void o0(View view) {
        rt9 rt9Var = (rt9) view;
        this.f = rt9Var;
        if (!rt9Var.b) {
            rt9Var.b = true;
            gl.e3(rt9Var.e, 500L);
        }
        rt9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // lg8
    public final void p0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance == null || launchActivity == null || c() == null) {
            og8 og8Var = this.a;
            if (og8Var != null) {
                og8Var.b();
                return;
            }
            return;
        }
        if (ha5.s5 == null && ot9.Q0 == null) {
            ha5.T0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            mg8 mg8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new s45(this, mg8Var, (byte) 29));
            gl.d3(new uh6((byte) 22));
        }
    }

    @Override // lg8
    public final int q() {
        return 10;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // lg8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int q0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        dd2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((ed2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // lg8
    public final float r0() {
        return 0.0f;
    }

    @Override // lg8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        mg8 mg8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (mg8Var != null) {
            mg8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // lg8
    public final boolean v() {
        return false;
    }

    @Override // lg8
    public final void T() {
    }

    @Override // lg8
    public final void b() {
    }

    @Override // lg8
    public final void j() {
    }

    @Override // lg8
    public final void G0(int i) {
    }

    @Override // lg8
    public final void V(float f) {
    }

    @Override // lg8
    public final void g(long j) {
    }

    @Override // lg8
    public final void u0(int i, ArrayList arrayList) {
    }

    @Override // lg8
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
