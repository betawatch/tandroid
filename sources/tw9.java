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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class tw9 implements oj8, as7 {
    public static tw9 w;
    public sj8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public pj8 e;
    public sw9 f;
    public rw9 h;
    public final int r;
    public long s;
    public final qw9 b = new qw9(this);
    public final z87 n = new z87(this, (byte) 24);

    public tw9(int i) {
        this.r = i;
        es7.f(i).a(this, es7.v2);
        es7.f(i).a(this, es7.A2);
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
        sj8 sj8Var;
        tw9 tw9Var = w;
        return (tw9Var == null || (sj8Var = tw9Var.a) == null || !sj8Var.g()) ? false : true;
    }

    public static void f(Activity activity) {
        tj8 i;
        if (c() != null) {
            tw9 tw9Var = w;
            if (tw9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                tw9 tw9Var2 = new tw9(sharedInstance != null ? sharedInstance.getAccount() : ygc.t0);
                w = tw9Var2;
                tw9Var = tw9Var2;
            }
            sj8 sj8Var = tw9Var.a;
            if (sj8Var == null || !sj8Var.f()) {
                tw9Var.a = ee3.b().h(tw9Var);
            }
            sj8 sj8Var2 = tw9Var.a;
            if (sj8Var2.c != 0 || (i = sj8Var2.i(activity, null, true)) == null) {
                return;
            }
            pj8 pj8Var = new pj8(i);
            tw9Var.e = pj8Var;
            tw9Var.b.a = pj8Var;
            tw9Var.a();
            tw9Var.s = SystemClock.elapsedRealtime();
            z87 z87Var = tw9Var.n;
            ol.r(z87Var);
            ol.e3(z87Var, 700L);
            ed5 ed5Var = ed5.o5;
            if (ed5Var != null) {
                ed5Var.dismiss();
            }
            ow9 ow9Var = ow9.Q0;
            if (ow9Var != null) {
                ow9Var.dismiss();
            }
            ol.d3(new rk6((byte) 22));
        }
    }

    public static void i(boolean z) {
        ed5 ed5Var = ed5.o5;
        if (ed5Var != null && ed5Var.getWindow() != null) {
            ed5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        ow9 ow9Var = ow9.Q0;
        if (ow9Var == null || ow9Var.getWindow() == null) {
            return;
        }
        ow9Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        le2 c = c();
        tw9 tw9Var = w;
        if (c != null) {
            if (tw9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                tw9Var = new tw9(sharedInstance != null ? sharedInstance.getAccount() : ygc.t0);
                w = tw9Var;
            }
            sj8 sj8Var = tw9Var.a;
            if (sj8Var == null || !sj8Var.f()) {
                tw9Var.a = ee3.b().h(tw9Var);
            }
            w.a();
            w.a.e();
            return;
        }
        if (tw9Var != null) {
            w = null;
            int i = tw9Var.r;
            es7.f(i).n(tw9Var, es7.v2);
            es7.f(i).n(tw9Var, es7.A2);
            sj8 sj8Var2 = tw9Var.a;
            if (sj8Var2 != null) {
                tw9Var.a = null;
                sj8Var2.h();
            }
            tw9Var.h();
        }
    }

    @Override // oj8
    public final boolean B() {
        return true;
    }

    @Override // oj8
    public final boolean B0() {
        return false;
    }

    @Override // oj8
    public final boolean C(boolean z, float f, n4a n4aVar) {
        return false;
    }

    @Override // oj8
    public final boolean D() {
        return false;
    }

    @Override // oj8
    public final void F(Rect rect) {
        rect.setEmpty();
    }

    @Override // oj8
    public final View G(LaunchActivity launchActivity) {
        return new sw9(this, launchActivity);
    }

    @Override // oj8
    public final void H(View view) {
        if (view == this.f) {
            i(false);
        }
        sw9 sw9Var = this.f;
        if (view == sw9Var) {
            sw9Var.b = false;
            ol.r(sw9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        sw9 sw9Var2 = (sw9) view;
        sw9Var2.b = false;
        ol.r(sw9Var2.e);
        sw9Var2.a.d.e();
    }

    @Override // oj8
    public final void L(View view) {
        i(true);
    }

    @Override // oj8
    public final View M() {
        return null;
    }

    @Override // oj8
    public final boolean N() {
        return ow9.Q0 != null && ed5.p5;
    }

    @Override // oj8
    public final void O(tj8 tj8Var) {
        pj8 pj8Var = new pj8(tj8Var);
        this.e = pj8Var;
        this.b.a = pj8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        z87 z87Var = this.n;
        ol.r(z87Var);
        ol.e3(z87Var, 700L);
    }

    @Override // oj8
    public final int P() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // oj8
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

    @Override // oj8
    public final boolean W() {
        return c() != null;
    }

    @Override // oj8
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
            ve4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // oj8
    public final jl8 a0() {
        return null;
    }

    @Override // oj8
    public final boolean c0() {
        return false;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.v2 || i == es7.A2) {
            a();
            sw9 sw9Var = this.f;
            if (sw9Var != null) {
                sw9Var.a();
            }
        }
    }

    @Override // oj8
    public final void e0() {
        this.a = null;
        if (this.f != null) {
            i(false);
        }
        h();
        ol.d3(new rk6((byte) 22));
        ol.d3(new rk6((byte) 21));
    }

    @Override // oj8
    public final boolean g() {
        return true;
    }

    @Override // oj8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        ol.r(this.n);
        rw9 rw9Var = this.h;
        if (rw9Var != null) {
            rw9Var.a.K();
            VideoFrame videoFrame = rw9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                rw9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        pj8 pj8Var = this.e;
        if (pj8Var != null) {
            pj8Var.a();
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

    @Override // oj8
    public final long k() {
        return 0L;
    }

    @Override // oj8
    public final void l(View view) {
        i(false);
        sw9 sw9Var = this.f;
        if (view == sw9Var) {
            sw9Var.b = false;
            ol.r(sw9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // oj8
    public final void l0(View view) {
        sw9 sw9Var = (sw9) view;
        this.f = sw9Var;
        if (!sw9Var.b) {
            sw9Var.b = true;
            ol.e3(sw9Var.e, 500L);
        }
        sw9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // oj8
    public final void n0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance == null || launchActivity == null || c() == null) {
            sj8 sj8Var = this.a;
            if (sj8Var != null) {
                sj8Var.b();
                return;
            }
            return;
        }
        if (ed5.o5 == null && ow9.Q0 == null) {
            ed5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            pj8 pj8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new pw9(this, pj8Var, (byte) 0));
            ol.d3(new rk6((byte) 22));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // oj8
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

    @Override // oj8
    public final int p() {
        return 10;
    }

    @Override // oj8
    public final float q0() {
        return 0.0f;
    }

    @Override // oj8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        pj8 pj8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (pj8Var != null) {
            pj8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // oj8
    public final boolean u() {
        return false;
    }

    @Override // oj8
    public final boolean x0() {
        return true;
    }

    @Override // oj8
    public final void C0(int i) {
    }

    @Override // oj8
    public final void R() {
    }

    @Override // oj8
    public final void T(float f) {
    }

    @Override // oj8
    public final void b() {
    }

    @Override // oj8
    public final void d(long j) {
    }

    @Override // oj8
    public final void j() {
    }

    @Override // oj8
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override // oj8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
