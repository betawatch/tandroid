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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class dw9 implements yi8, kr7 {
    public static dw9 w;
    public cj8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public zi8 e;
    public cw9 f;
    public bw9 h;
    public final int r;
    public long s;
    public final aw9 b = new aw9(this);
    public final f87 n = new f87(this, (byte) 24);

    public dw9(int i) {
        this.r = i;
        or7.f(i).a(this, or7.v2);
        or7.f(i).a(this, or7.A2);
    }

    public static yd2 c() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        yd2 yd2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || yd2Var == null || (groupCall = yd2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return yd2Var;
    }

    public static boolean e() {
        cj8 cj8Var;
        dw9 dw9Var = w;
        return (dw9Var == null || (cj8Var = dw9Var.a) == null || !cj8Var.g()) ? false : true;
    }

    public static void f(Activity activity) {
        dj8 i;
        if (c() != null) {
            dw9 dw9Var = w;
            if (dw9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                dw9 dw9Var2 = new dw9(sharedInstance != null ? sharedInstance.getAccount() : dgc.t0);
                w = dw9Var2;
                dw9Var = dw9Var2;
            }
            cj8 cj8Var = dw9Var.a;
            if (cj8Var == null || !cj8Var.f()) {
                dw9Var.a = ld3.b().h(dw9Var);
            }
            cj8 cj8Var2 = dw9Var.a;
            if (cj8Var2.c != 0 || (i = cj8Var2.i(activity, null, true)) == null) {
                return;
            }
            zi8 zi8Var = new zi8(i);
            dw9Var.e = zi8Var;
            dw9Var.b.a = zi8Var;
            dw9Var.a();
            dw9Var.s = SystemClock.elapsedRealtime();
            f87 f87Var = dw9Var.n;
            gl.r(f87Var);
            gl.e3(f87Var, 700L);
            jc5 jc5Var = jc5.o5;
            if (jc5Var != null) {
                jc5Var.dismiss();
            }
            yv9 yv9Var = yv9.Q0;
            if (yv9Var != null) {
                yv9Var.dismiss();
            }
            gl.d3(new wj6((byte) 22));
        }
    }

    public static void i(boolean z) {
        jc5 jc5Var = jc5.o5;
        if (jc5Var != null && jc5Var.getWindow() != null) {
            jc5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        yv9 yv9Var = yv9.Q0;
        if (yv9Var == null || yv9Var.getWindow() == null) {
            return;
        }
        yv9Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        yd2 c = c();
        dw9 dw9Var = w;
        if (c != null) {
            if (dw9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                dw9Var = new dw9(sharedInstance != null ? sharedInstance.getAccount() : dgc.t0);
                w = dw9Var;
            }
            cj8 cj8Var = dw9Var.a;
            if (cj8Var == null || !cj8Var.f()) {
                dw9Var.a = ld3.b().h(dw9Var);
            }
            w.a();
            w.a.e();
            return;
        }
        if (dw9Var != null) {
            w = null;
            int i = dw9Var.r;
            or7.f(i).n(dw9Var, or7.v2);
            or7.f(i).n(dw9Var, or7.A2);
            cj8 cj8Var2 = dw9Var.a;
            if (cj8Var2 != null) {
                dw9Var.a = null;
                cj8Var2.h();
            }
            dw9Var.h();
        }
    }

    @Override // yi8
    public final boolean B() {
        return true;
    }

    @Override // yi8
    public final boolean B0() {
        return false;
    }

    @Override // yi8
    public final boolean C(boolean z, float f, x3a x3aVar) {
        return false;
    }

    @Override // yi8
    public final boolean D() {
        return false;
    }

    @Override // yi8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // yi8
    public final View F(LaunchActivity launchActivity) {
        return new cw9(this, launchActivity);
    }

    @Override // yi8
    public final void G(View view) {
        if (view == this.f) {
            i(false);
        }
        cw9 cw9Var = this.f;
        if (view == cw9Var) {
            cw9Var.b = false;
            gl.r(cw9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        cw9 cw9Var2 = (cw9) view;
        cw9Var2.b = false;
        gl.r(cw9Var2.e);
        cw9Var2.a.d.e();
    }

    @Override // yi8
    public final void K(View view) {
        i(true);
    }

    @Override // yi8
    public final View L() {
        return null;
    }

    @Override // yi8
    public final boolean M() {
        return yv9.Q0 != null && jc5.p5;
    }

    @Override // yi8
    public final void N(dj8 dj8Var) {
        zi8 zi8Var = new zi8(dj8Var);
        this.e = zi8Var;
        this.b.a = zi8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        f87 f87Var = this.n;
        gl.r(f87Var);
        gl.e3(f87Var, 700L);
    }

    @Override // yi8
    public final int O() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // yi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        yd2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((zd2) arrayList.get(0)).c;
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

    @Override // yi8
    public final boolean T() {
        return c() != null;
    }

    @Override // yi8
    public final boolean U() {
        return false;
    }

    @Override // yi8
    public final tk8 Y() {
        return null;
    }

    public final void a() {
        TLRPC.GroupCallParticipant groupCallParticipant;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        yd2 c = c();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || c == null || c.f.isEmpty()) {
            groupCallParticipant = null;
        } else {
            zd2 zd2Var = (zd2) c.f.get(0);
            groupCallParticipant = zd2Var.a;
            z = zd2Var.b;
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
        if (r11.a) {
            zd4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // yi8
    public final boolean b0() {
        return false;
    }

    @Override // yi8
    public final void d0() {
        this.a = null;
        if (this.f != null) {
            i(false);
        }
        h();
        gl.d3(new wj6((byte) 22));
        gl.d3(new wj6((byte) 21));
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.v2 || i == or7.A2) {
            a();
            cw9 cw9Var = this.f;
            if (cw9Var != null) {
                cw9Var.a();
            }
        }
    }

    @Override // yi8
    public final boolean g() {
        return true;
    }

    @Override // yi8
    public final void g0(View view) {
        cw9 cw9Var = (cw9) view;
        this.f = cw9Var;
        if (!cw9Var.b) {
            cw9Var.b = true;
            gl.e3(cw9Var.e, 500L);
        }
        cw9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // yi8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        gl.r(this.n);
        bw9 bw9Var = this.h;
        if (bw9Var != null) {
            bw9Var.a.K();
            VideoFrame videoFrame = bw9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                bw9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        zi8 zi8Var = this.e;
        if (zi8Var != null) {
            zi8Var.a();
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

    @Override // yi8
    public final long k() {
        return 0L;
    }

    @Override // yi8
    public final void l(View view) {
        i(false);
        cw9 cw9Var = this.f;
        if (view == cw9Var) {
            cw9Var.b = false;
            gl.r(cw9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // yi8
    public final void m0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance == null || launchActivity == null || c() == null) {
            cj8 cj8Var = this.a;
            if (cj8Var != null) {
                cj8Var.b();
                return;
            }
            return;
        }
        if (jc5.o5 == null && yv9.Q0 == null) {
            jc5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            zi8 zi8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new zv9(this, zi8Var, (byte) 0));
            gl.d3(new wj6((byte) 22));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // yi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        yd2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((zd2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // yi8
    public final float o0() {
        return 0.0f;
    }

    @Override // yi8
    public final int p() {
        return 10;
    }

    @Override // yi8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        zi8 zi8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (zi8Var != null) {
            zi8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // yi8
    public final boolean u() {
        return false;
    }

    @Override // yi8
    public final boolean y0() {
        return true;
    }

    @Override // yi8
    public final void Q() {
    }

    @Override // yi8
    public final void b() {
    }

    @Override // yi8
    public final void j() {
    }

    @Override // yi8
    public final void D0(int i) {
    }

    @Override // yi8
    public final void S(float f) {
    }

    @Override // yi8
    public final void d(long j) {
    }

    @Override // yi8
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override // yi8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
