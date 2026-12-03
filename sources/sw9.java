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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sw9 implements nj8, zr7 {
    public static sw9 w;
    public rj8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public oj8 e;
    public rw9 f;
    public qw9 h;
    public final int r;
    public long s;
    public final pw9 b = new pw9(this);
    public final y87 n = new y87(this, (byte) 24);

    public sw9(int i) {
        this.r = i;
        ds7.f(i).a(this, ds7.v2);
        ds7.f(i).a(this, ds7.A2);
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
        rj8 rj8Var;
        sw9 sw9Var = w;
        return (sw9Var == null || (rj8Var = sw9Var.a) == null || !rj8Var.g()) ? false : true;
    }

    public static void f(Activity activity) {
        sj8 i;
        if (c() != null) {
            sw9 sw9Var = w;
            if (sw9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                sw9 sw9Var2 = new sw9(sharedInstance != null ? sharedInstance.getAccount() : xgc.t0);
                w = sw9Var2;
                sw9Var = sw9Var2;
            }
            rj8 rj8Var = sw9Var.a;
            if (rj8Var == null || !rj8Var.f()) {
                sw9Var.a = ee3.b().h(sw9Var);
            }
            rj8 rj8Var2 = sw9Var.a;
            if (rj8Var2.c != 0 || (i = rj8Var2.i(activity, null, true)) == null) {
                return;
            }
            oj8 oj8Var = new oj8(i);
            sw9Var.e = oj8Var;
            sw9Var.b.a = oj8Var;
            sw9Var.a();
            sw9Var.s = SystemClock.elapsedRealtime();
            y87 y87Var = sw9Var.n;
            ol.r(y87Var);
            ol.e3(y87Var, 700L);
            dd5 dd5Var = dd5.o5;
            if (dd5Var != null) {
                dd5Var.dismiss();
            }
            nw9 nw9Var = nw9.Q0;
            if (nw9Var != null) {
                nw9Var.dismiss();
            }
            ol.d3(new qk6((byte) 22));
        }
    }

    public static void i(boolean z) {
        dd5 dd5Var = dd5.o5;
        if (dd5Var != null && dd5Var.getWindow() != null) {
            dd5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        nw9 nw9Var = nw9.Q0;
        if (nw9Var == null || nw9Var.getWindow() == null) {
            return;
        }
        nw9Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        le2 c = c();
        sw9 sw9Var = w;
        if (c != null) {
            if (sw9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                sw9Var = new sw9(sharedInstance != null ? sharedInstance.getAccount() : xgc.t0);
                w = sw9Var;
            }
            rj8 rj8Var = sw9Var.a;
            if (rj8Var == null || !rj8Var.f()) {
                sw9Var.a = ee3.b().h(sw9Var);
            }
            w.a();
            w.a.e();
            return;
        }
        if (sw9Var != null) {
            w = null;
            int i = sw9Var.r;
            ds7.f(i).n(sw9Var, ds7.v2);
            ds7.f(i).n(sw9Var, ds7.A2);
            rj8 rj8Var2 = sw9Var.a;
            if (rj8Var2 != null) {
                sw9Var.a = null;
                rj8Var2.h();
            }
            sw9Var.h();
        }
    }

    @Override // nj8
    public final boolean B() {
        return true;
    }

    @Override // nj8
    public final boolean B0() {
        return false;
    }

    @Override // nj8
    public final boolean C(boolean z, float f, m4a m4aVar) {
        return false;
    }

    @Override // nj8
    public final boolean D() {
        return false;
    }

    @Override // nj8
    public final void F(Rect rect) {
        rect.setEmpty();
    }

    @Override // nj8
    public final View G(LaunchActivity launchActivity) {
        return new rw9(this, launchActivity);
    }

    @Override // nj8
    public final void H(View view) {
        if (view == this.f) {
            i(false);
        }
        rw9 rw9Var = this.f;
        if (view == rw9Var) {
            rw9Var.b = false;
            ol.r(rw9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        rw9 rw9Var2 = (rw9) view;
        rw9Var2.b = false;
        ol.r(rw9Var2.e);
        rw9Var2.a.d.e();
    }

    @Override // nj8
    public final void L(View view) {
        i(true);
    }

    @Override // nj8
    public final View M() {
        return null;
    }

    @Override // nj8
    public final boolean N() {
        return nw9.Q0 != null && dd5.p5;
    }

    @Override // nj8
    public final void O(sj8 sj8Var) {
        oj8 oj8Var = new oj8(sj8Var);
        this.e = oj8Var;
        this.b.a = oj8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        y87 y87Var = this.n;
        ol.r(y87Var);
        ol.e3(y87Var, 700L);
    }

    @Override // nj8
    public final int P() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // nj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int S() {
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

    @Override // nj8
    public final boolean W() {
        return c() != null;
    }

    @Override // nj8
    public final boolean X() {
        return false;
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
        if (d21.a) {
            ue4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // nj8
    public final il8 a0() {
        return null;
    }

    @Override // nj8
    public final boolean c0() {
        return false;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.v2 || i == ds7.A2) {
            a();
            rw9 rw9Var = this.f;
            if (rw9Var != null) {
                rw9Var.a();
            }
        }
    }

    @Override // nj8
    public final void e0() {
        this.a = null;
        if (this.f != null) {
            i(false);
        }
        h();
        ol.d3(new qk6((byte) 22));
        ol.d3(new qk6((byte) 21));
    }

    @Override // nj8
    public final boolean g() {
        return true;
    }

    @Override // nj8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        ol.r(this.n);
        qw9 qw9Var = this.h;
        if (qw9Var != null) {
            qw9Var.a.K();
            VideoFrame videoFrame = qw9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                qw9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        oj8 oj8Var = this.e;
        if (oj8Var != null) {
            oj8Var.a();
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

    @Override // nj8
    public final long k() {
        return 0L;
    }

    @Override // nj8
    public final void l(View view) {
        i(false);
        rw9 rw9Var = this.f;
        if (view == rw9Var) {
            rw9Var.b = false;
            ol.r(rw9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // nj8
    public final void l0(View view) {
        rw9 rw9Var = (rw9) view;
        this.f = rw9Var;
        if (!rw9Var.b) {
            rw9Var.b = true;
            ol.e3(rw9Var.e, 500L);
        }
        rw9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // nj8
    public final void n0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance == null || launchActivity == null || c() == null) {
            rj8 rj8Var = this.a;
            if (rj8Var != null) {
                rj8Var.b();
                return;
            }
            return;
        }
        if (dd5.o5 == null && nw9.Q0 == null) {
            dd5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            oj8 oj8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new ow9(this, oj8Var, (byte) 0));
            ol.d3(new qk6((byte) 22));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // nj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int o0() {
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

    @Override // nj8
    public final int p() {
        return 10;
    }

    @Override // nj8
    public final float q0() {
        return 0.0f;
    }

    @Override // nj8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        oj8 oj8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (oj8Var != null) {
            oj8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // nj8
    public final boolean u() {
        return false;
    }

    @Override // nj8
    public final boolean x0() {
        return true;
    }

    @Override // nj8
    public final void C0(int i) {
    }

    @Override // nj8
    public final void R() {
    }

    @Override // nj8
    public final void T(float f) {
    }

    @Override // nj8
    public final void b() {
    }

    @Override // nj8
    public final void d(long j) {
    }

    @Override // nj8
    public final void j() {
    }

    @Override // nj8
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override // nj8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
