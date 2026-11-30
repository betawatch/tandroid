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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class av9 implements th8, hq7 {
    public static av9 w;
    public wh8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public uh8 e;
    public zu9 f;
    public yu9 h;
    public final int r;
    public long s;
    public final xu9 b = new xu9(this);
    public final wk7 n = new wk7(this, (byte) 22);

    public av9(int i) {
        this.r = i;
        lq7.f(i).a(this, lq7.v2);
        lq7.f(i).a(this, lq7.A2);
    }

    public static ed2 c() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ed2 ed2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || ed2Var == null || (groupCall = ed2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return ed2Var;
    }

    public static boolean d() {
        wh8 wh8Var;
        av9 av9Var = w;
        return (av9Var == null || (wh8Var = av9Var.a) == null || !wh8Var.g()) ? false : true;
    }

    public static void e(Activity activity) {
        xh8 i;
        if (c() != null) {
            av9 av9Var = w;
            if (av9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                av9 av9Var2 = new av9(sharedInstance != null ? sharedInstance.getAccount() : wec.t0);
                w = av9Var2;
                av9Var = av9Var2;
            }
            wh8 wh8Var = av9Var.a;
            if (wh8Var == null || !wh8Var.f()) {
                av9Var.a = rc3.b().k(av9Var);
            }
            wh8 wh8Var2 = av9Var.a;
            if (wh8Var2.c != 0 || (i = wh8Var2.i(activity, null, true)) == null) {
                return;
            }
            uh8 uh8Var = new uh8(i);
            av9Var.e = uh8Var;
            av9Var.b.a = uh8Var;
            av9Var.a();
            av9Var.s = SystemClock.elapsedRealtime();
            wk7 wk7Var = av9Var.n;
            hl.r(wk7Var);
            hl.e3(wk7Var, 700L);
            lb5 lb5Var = lb5.s5;
            if (lb5Var != null) {
                lb5Var.dismiss();
            }
            vu9 vu9Var = vu9.Q0;
            if (vu9Var != null) {
                vu9Var.dismiss();
            }
            hl.d3(new zi6((byte) 22));
        }
    }

    public static void h(boolean z) {
        lb5 lb5Var = lb5.s5;
        if (lb5Var != null && lb5Var.getWindow() != null) {
            lb5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        vu9 vu9Var = vu9.Q0;
        if (vu9Var == null || vu9Var.getWindow() == null) {
            return;
        }
        vu9Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        ed2 c = c();
        av9 av9Var = w;
        if (c != null) {
            if (av9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                av9Var = new av9(sharedInstance != null ? sharedInstance.getAccount() : wec.t0);
                w = av9Var;
            }
            wh8 wh8Var = av9Var.a;
            if (wh8Var == null || !wh8Var.f()) {
                av9Var.a = rc3.b().k(av9Var);
            }
            w.a();
            w.a.e();
            return;
        }
        if (av9Var != null) {
            w = null;
            int i = av9Var.r;
            lq7.f(i).n(av9Var, lq7.v2);
            lq7.f(i).n(av9Var, lq7.A2);
            wh8 wh8Var2 = av9Var.a;
            if (wh8Var2 != null) {
                av9Var.a = null;
                wh8Var2.h();
            }
            av9Var.f();
        }
    }

    @Override // th8
    public final boolean D() {
        return true;
    }

    @Override // th8
    public final boolean F(boolean z, float f, u2a u2aVar) {
        return false;
    }

    @Override // th8
    public final boolean G() {
        return false;
    }

    @Override // th8
    public final void I(Rect rect) {
        rect.setEmpty();
    }

    @Override // th8
    public final View J(LaunchActivity launchActivity) {
        return new zu9(this, launchActivity);
    }

    @Override // th8
    public final void K(View view) {
        if (view == this.f) {
            h(false);
        }
        zu9 zu9Var = this.f;
        if (view == zu9Var) {
            zu9Var.b = false;
            hl.r(zu9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        zu9 zu9Var2 = (zu9) view;
        zu9Var2.b = false;
        hl.r(zu9Var2.e);
        zu9Var2.a.d.e();
    }

    @Override // th8
    public final void M(View view) {
        h(true);
    }

    @Override // th8
    public final View O() {
        return null;
    }

    @Override // th8
    public final boolean P() {
        return vu9.Q0 != null && lb5.t5;
    }

    @Override // th8
    public final void Q(xh8 xh8Var) {
        uh8 uh8Var = new uh8(xh8Var);
        this.e = uh8Var;
        this.b.a = uh8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        wk7 wk7Var = this.n;
        hl.r(wk7Var);
        hl.e3(wk7Var, 700L);
    }

    @Override // th8
    public final int R() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // th8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int T() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        ed2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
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

    @Override // th8
    public final boolean W() {
        return c() != null;
    }

    @Override // th8
    public final boolean X() {
        return false;
    }

    @Override // th8
    public final nj8 Z() {
        return null;
    }

    public final void a() {
        TLRPC.GroupCallParticipant groupCallParticipant;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ed2 c = c();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || c == null || c.f.isEmpty()) {
            groupCallParticipant = null;
        } else {
            fd2 fd2Var = (fd2) c.f.get(0);
            groupCallParticipant = fd2Var.a;
            z = fd2Var.b;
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
            ed4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // th8
    public final boolean b0() {
        return false;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.v2 || i == lq7.A2) {
            a();
            zu9 zu9Var = this.f;
            if (zu9Var != null) {
                zu9Var.a();
            }
        }
    }

    @Override // th8
    public final void e0() {
        this.a = null;
        if (this.f != null) {
            h(false);
        }
        f();
        hl.d3(new zi6((byte) 22));
        hl.d3(new zi6((byte) 21));
    }

    public final void f() {
        hl.r(this.n);
        yu9 yu9Var = this.h;
        if (yu9Var != null) {
            yu9Var.a.K();
            VideoFrame videoFrame = yu9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                yu9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        uh8 uh8Var = this.e;
        if (uh8Var != null) {
            uh8Var.a();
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

    @Override // th8
    public final long getDuration() {
        return 0L;
    }

    @Override // th8
    public final boolean i() {
        return true;
    }

    @Override // th8
    public final long k() {
        return 0L;
    }

    @Override // th8
    public final void l(View view) {
        h(false);
        zu9 zu9Var = this.f;
        if (view == zu9Var) {
            zu9Var.b = false;
            hl.r(zu9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // th8
    public final void m0(View view) {
        zu9 zu9Var = (zu9) view;
        this.f = zu9Var;
        if (!zu9Var.b) {
            zu9Var.b = true;
            hl.e3(zu9Var.e, 500L);
        }
        zu9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // th8
    public final void n0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance == null || launchActivity == null || c() == null) {
            wh8 wh8Var = this.a;
            if (wh8Var != null) {
                wh8Var.b();
                return;
            }
            return;
        }
        if (lb5.s5 == null && vu9.Q0 == null) {
            lb5.T0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            uh8 uh8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new wu9(this, uh8Var, (byte) 0));
            hl.d3(new zi6((byte) 22));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // th8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int o0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        ed2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((fd2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // th8
    public final float p0() {
        return 0.0f;
    }

    @Override // th8
    public final int q() {
        return 10;
    }

    @Override // th8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        uh8 uh8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (uh8Var != null) {
            uh8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // th8
    public final boolean v() {
        return false;
    }

    @Override // th8
    public final boolean y0() {
        return true;
    }

    @Override // th8
    public final boolean z0() {
        return false;
    }

    @Override // th8
    public final void B0(int i) {
    }

    @Override // th8
    public final void S() {
    }

    @Override // th8
    public final void U(float f) {
    }

    @Override // th8
    public final void b() {
    }

    @Override // th8
    public final void g(long j) {
    }

    @Override // th8
    public final void j() {
    }

    @Override // th8
    public final void r0(int i, ArrayList arrayList) {
    }

    @Override // th8
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
