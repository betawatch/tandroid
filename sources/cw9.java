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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cw9 implements xi8, jr7 {
    public static cw9 w;
    public aj8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public yi8 e;
    public bw9 f;
    public aw9 h;
    public final int r;
    public long s;
    public final zv9 b = new zv9(this);
    public final g87 n = new g87(this, (byte) 24);

    public cw9(int i) {
        this.r = i;
        nr7.f(i).a(this, nr7.v2);
        nr7.f(i).a(this, nr7.A2);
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
        aj8 aj8Var;
        cw9 cw9Var = w;
        return (cw9Var == null || (aj8Var = cw9Var.a) == null || !aj8Var.g()) ? false : true;
    }

    public static void f(Activity activity) {
        bj8 i;
        if (c() != null) {
            cw9 cw9Var = w;
            if (cw9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                cw9 cw9Var2 = new cw9(sharedInstance != null ? sharedInstance.getAccount() : bgc.t0);
                w = cw9Var2;
                cw9Var = cw9Var2;
            }
            aj8 aj8Var = cw9Var.a;
            if (aj8Var == null || !aj8Var.f()) {
                cw9Var.a = ld3.b().h(cw9Var);
            }
            aj8 aj8Var2 = cw9Var.a;
            if (aj8Var2.c != 0 || (i = aj8Var2.i(activity, null, true)) == null) {
                return;
            }
            yi8 yi8Var = new yi8(i);
            cw9Var.e = yi8Var;
            cw9Var.b.a = yi8Var;
            cw9Var.a();
            cw9Var.s = SystemClock.elapsedRealtime();
            g87 g87Var = cw9Var.n;
            gl.r(g87Var);
            gl.e3(g87Var, 700L);
            jc5 jc5Var = jc5.o5;
            if (jc5Var != null) {
                jc5Var.dismiss();
            }
            xv9 xv9Var = xv9.Q0;
            if (xv9Var != null) {
                xv9Var.dismiss();
            }
            gl.d3(new xj6((byte) 22));
        }
    }

    public static void i(boolean z) {
        jc5 jc5Var = jc5.o5;
        if (jc5Var != null && jc5Var.getWindow() != null) {
            jc5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        xv9 xv9Var = xv9.Q0;
        if (xv9Var == null || xv9Var.getWindow() == null) {
            return;
        }
        xv9Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        yd2 c = c();
        cw9 cw9Var = w;
        if (c != null) {
            if (cw9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                cw9Var = new cw9(sharedInstance != null ? sharedInstance.getAccount() : bgc.t0);
                w = cw9Var;
            }
            aj8 aj8Var = cw9Var.a;
            if (aj8Var == null || !aj8Var.f()) {
                cw9Var.a = ld3.b().h(cw9Var);
            }
            w.a();
            w.a.e();
            return;
        }
        if (cw9Var != null) {
            w = null;
            int i = cw9Var.r;
            nr7.f(i).n(cw9Var, nr7.v2);
            nr7.f(i).n(cw9Var, nr7.A2);
            aj8 aj8Var2 = cw9Var.a;
            if (aj8Var2 != null) {
                cw9Var.a = null;
                aj8Var2.h();
            }
            cw9Var.h();
        }
    }

    @Override // xi8
    public final boolean B() {
        return true;
    }

    @Override // xi8
    public final boolean B0() {
        return false;
    }

    @Override // xi8
    public final boolean C(boolean z, float f, w3a w3aVar) {
        return false;
    }

    @Override // xi8
    public final boolean D() {
        return false;
    }

    @Override // xi8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // xi8
    public final View F(LaunchActivity launchActivity) {
        return new bw9(this, launchActivity);
    }

    @Override // xi8
    public final void G(View view) {
        if (view == this.f) {
            i(false);
        }
        bw9 bw9Var = this.f;
        if (view == bw9Var) {
            bw9Var.b = false;
            gl.r(bw9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        bw9 bw9Var2 = (bw9) view;
        bw9Var2.b = false;
        gl.r(bw9Var2.e);
        bw9Var2.a.d.e();
    }

    @Override // xi8
    public final void K(View view) {
        i(true);
    }

    @Override // xi8
    public final View L() {
        return null;
    }

    @Override // xi8
    public final boolean M() {
        return xv9.Q0 != null && jc5.p5;
    }

    @Override // xi8
    public final void N(bj8 bj8Var) {
        yi8 yi8Var = new yi8(bj8Var);
        this.e = yi8Var;
        this.b.a = yi8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        g87 g87Var = this.n;
        gl.r(g87Var);
        gl.e3(g87Var, 700L);
    }

    @Override // xi8
    public final int O() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // xi8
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

    @Override // xi8
    public final boolean T() {
        return c() != null;
    }

    @Override // xi8
    public final boolean U() {
        return false;
    }

    @Override // xi8
    public final rk8 Y() {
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
            ae4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // xi8
    public final boolean b0() {
        return false;
    }

    @Override // xi8
    public final void d0() {
        this.a = null;
        if (this.f != null) {
            i(false);
        }
        h();
        gl.d3(new xj6((byte) 22));
        gl.d3(new xj6((byte) 21));
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.v2 || i == nr7.A2) {
            a();
            bw9 bw9Var = this.f;
            if (bw9Var != null) {
                bw9Var.a();
            }
        }
    }

    @Override // xi8
    public final boolean g() {
        return true;
    }

    @Override // xi8
    public final void g0(View view) {
        bw9 bw9Var = (bw9) view;
        this.f = bw9Var;
        if (!bw9Var.b) {
            bw9Var.b = true;
            gl.e3(bw9Var.e, 500L);
        }
        bw9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // xi8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        gl.r(this.n);
        aw9 aw9Var = this.h;
        if (aw9Var != null) {
            aw9Var.a.K();
            VideoFrame videoFrame = aw9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                aw9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        yi8 yi8Var = this.e;
        if (yi8Var != null) {
            yi8Var.a();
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

    @Override // xi8
    public final long k() {
        return 0L;
    }

    @Override // xi8
    public final void l(View view) {
        i(false);
        bw9 bw9Var = this.f;
        if (view == bw9Var) {
            bw9Var.b = false;
            gl.r(bw9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // xi8
    public final void m0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance == null || launchActivity == null || c() == null) {
            aj8 aj8Var = this.a;
            if (aj8Var != null) {
                aj8Var.b();
                return;
            }
            return;
        }
        if (jc5.o5 == null && xv9.Q0 == null) {
            jc5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            yi8 yi8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new yv9(this, yi8Var, (byte) 0));
            gl.d3(new xj6((byte) 22));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // xi8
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

    @Override // xi8
    public final float o0() {
        return 0.0f;
    }

    @Override // xi8
    public final int p() {
        return 10;
    }

    @Override // xi8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        yi8 yi8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (yi8Var != null) {
            yi8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // xi8
    public final boolean u() {
        return false;
    }

    @Override // xi8
    public final boolean y0() {
        return true;
    }

    @Override // xi8
    public final void D0(int i) {
    }

    @Override // xi8
    public final void Q() {
    }

    @Override // xi8
    public final void S(float f) {
    }

    @Override // xi8
    public final void b() {
    }

    @Override // xi8
    public final void d(long j) {
    }

    @Override // xi8
    public final void j() {
    }

    @Override // xi8
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override // xi8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
