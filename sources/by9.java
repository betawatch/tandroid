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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class by9 implements wk8, nt7 {
    public static by9 w;
    public zk8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public xk8 e;
    public ay9 f;
    public zx9 h;
    public final int r;
    public long s;
    public final yx9 b = new yx9(this);
    public final k97 n = new k97(this, (byte) 24);

    public by9(int i) {
        this.r = i;
        rt7.f(i).a(this, rt7.x2);
        rt7.f(i).a(this, rt7.C2);
    }

    public static le2 c() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        le2 le2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || le2Var == null || (groupCall = le2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return le2Var;
    }

    public static boolean e() {
        zk8 zk8Var;
        by9 by9Var = w;
        return (by9Var == null || (zk8Var = by9Var.a) == null || !zk8Var.g()) ? false : true;
    }

    public static void f(Activity activity) {
        al8 i;
        if (c() != null) {
            by9 by9Var = w;
            if (by9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                by9 by9Var2 = new by9(sharedInstance != null ? sharedInstance.getAccount() : nic.t0);
                w = by9Var2;
                by9Var = by9Var2;
            }
            zk8 zk8Var = by9Var.a;
            if (zk8Var == null || !zk8Var.f()) {
                by9Var.a = ee3.b().h(by9Var);
            }
            zk8 zk8Var2 = by9Var.a;
            if (zk8Var2.c != 0 || (i = zk8Var2.i(activity, null, true)) == null) {
                return;
            }
            xk8 xk8Var = new xk8(i);
            by9Var.e = xk8Var;
            by9Var.b.a = xk8Var;
            by9Var.a();
            by9Var.s = SystemClock.elapsedRealtime();
            k97 k97Var = by9Var.n;
            pl.r(k97Var);
            pl.f3(k97Var, 700L);
            nd5 nd5Var = nd5.o5;
            if (nd5Var != null) {
                nd5Var.dismiss();
            }
            wx9 wx9Var = wx9.Q0;
            if (wx9Var != null) {
                wx9Var.dismiss();
            }
            pl.e3(new cl6((byte) 22));
        }
    }

    public static void i(boolean z) {
        nd5 nd5Var = nd5.o5;
        if (nd5Var != null && nd5Var.getWindow() != null) {
            nd5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        wx9 wx9Var = wx9.Q0;
        if (wx9Var == null || wx9Var.getWindow() == null) {
            return;
        }
        wx9Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        le2 c = c();
        by9 by9Var = w;
        if (c != null) {
            if (by9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                by9Var = new by9(sharedInstance != null ? sharedInstance.getAccount() : nic.t0);
                w = by9Var;
            }
            zk8 zk8Var = by9Var.a;
            if (zk8Var == null || !zk8Var.f()) {
                by9Var.a = ee3.b().h(by9Var);
            }
            w.a();
            w.a.e();
            return;
        }
        if (by9Var != null) {
            w = null;
            int i = by9Var.r;
            rt7.f(i).n(by9Var, rt7.x2);
            rt7.f(i).n(by9Var, rt7.C2);
            zk8 zk8Var2 = by9Var.a;
            if (zk8Var2 != null) {
                by9Var.a = null;
                zk8Var2.h();
            }
            by9Var.h();
        }
    }

    @Override // wk8
    public final boolean A(boolean z, float f, v5a v5aVar) {
        return false;
    }

    @Override // wk8
    public final boolean B() {
        return false;
    }

    @Override // wk8
    public final boolean B0() {
        return false;
    }

    @Override // wk8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // wk8
    public final View F(LaunchActivity launchActivity) {
        return new ay9(this, launchActivity);
    }

    @Override // wk8
    public final void G(View view) {
        if (view == this.f) {
            i(false);
        }
        ay9 ay9Var = this.f;
        if (view == ay9Var) {
            ay9Var.b = false;
            pl.r(ay9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        ay9 ay9Var2 = (ay9) view;
        ay9Var2.b = false;
        pl.r(ay9Var2.e);
        ay9Var2.a.d.e();
    }

    @Override // wk8
    public final void J(View view) {
        i(true);
    }

    @Override // wk8
    public final View K() {
        return null;
    }

    @Override // wk8
    public final boolean L() {
        return wx9.Q0 != null && nd5.p5;
    }

    @Override // wk8
    public final void M(al8 al8Var) {
        xk8 xk8Var = new xk8(al8Var);
        this.e = xk8Var;
        this.b.a = xk8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        k97 k97Var = this.n;
        pl.r(k97Var);
        pl.f3(k97Var, 700L);
    }

    @Override // wk8
    public final int N() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // wk8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Q() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        le2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((me2) arrayList.get(0)).c;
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

    @Override // wk8
    public final boolean T() {
        return c() != null;
    }

    @Override // wk8
    public final boolean U() {
        return false;
    }

    @Override // wk8
    public final qm8 Y() {
        return null;
    }

    public final void a() {
        TLRPC.GroupCallParticipant groupCallParticipant;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        le2 c = c();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || c == null || c.f.isEmpty()) {
            groupCallParticipant = null;
        } else {
            me2 me2Var = (me2) c.f.get(0);
            groupCallParticipant = me2Var.a;
            z = me2Var.b;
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
        if (e21.a) {
            ef4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // wk8
    public final boolean a0() {
        return false;
    }

    @Override // wk8
    public final void c0() {
        this.a = null;
        if (this.f != null) {
            i(false);
        }
        h();
        pl.e3(new cl6((byte) 22));
        pl.e3(new cl6((byte) 21));
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.x2 || i == rt7.C2) {
            a();
            ay9 ay9Var = this.f;
            if (ay9Var != null) {
                ay9Var.a();
            }
        }
    }

    @Override // wk8
    public final boolean g() {
        return true;
    }

    @Override // wk8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        pl.r(this.n);
        zx9 zx9Var = this.h;
        if (zx9Var != null) {
            zx9Var.a.K();
            VideoFrame videoFrame = zx9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                zx9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        xk8 xk8Var = this.e;
        if (xk8Var != null) {
            xk8Var.a();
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

    @Override // wk8
    public final void j0(View view) {
        ay9 ay9Var = (ay9) view;
        this.f = ay9Var;
        if (!ay9Var.b) {
            ay9Var.b = true;
            pl.f3(ay9Var.e, 500L);
        }
        ay9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // wk8
    public final long k() {
        return 0L;
    }

    @Override // wk8
    public final void l(View view) {
        i(false);
        ay9 ay9Var = this.f;
        if (view == ay9Var) {
            ay9Var.b = false;
            pl.r(ay9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // wk8
    public final void l0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance == null || launchActivity == null || c() == null) {
            zk8 zk8Var = this.a;
            if (zk8Var != null) {
                zk8Var.b();
                return;
            }
            return;
        }
        if (nd5.o5 == null && wx9.Q0 == null) {
            nd5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            xk8 xk8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new xx9(this, xk8Var, (byte) 0));
            pl.e3(new cl6((byte) 22));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // wk8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        le2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((me2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // wk8
    public final float o0() {
        return 0.0f;
    }

    @Override // wk8
    public final int p() {
        return 10;
    }

    @Override // wk8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        xk8 xk8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (xk8Var != null) {
            xk8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // wk8
    public final boolean s() {
        return false;
    }

    @Override // wk8
    public final boolean w0() {
        return true;
    }

    @Override // wk8
    public final boolean z() {
        return true;
    }

    @Override // wk8
    public final void D0(int i) {
    }

    @Override // wk8
    public final void P() {
    }

    @Override // wk8
    public final void R(float f) {
    }

    @Override // wk8
    public final void b() {
    }

    @Override // wk8
    public final void d(long j) {
    }

    @Override // wk8
    public final void j() {
    }

    @Override // wk8
    public final void s0(int i, ArrayList arrayList) {
    }

    @Override // wk8
    public final void u0(Canvas canvas, int i, int i2) {
    }
}
