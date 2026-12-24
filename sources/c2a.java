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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class c2a implements wo8, tw7 {
    public static c2a w;
    public zo8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public xo8 e;
    public b2a f;
    public a2a h;
    public final int r;
    public long s;
    public final z1a b = new z1a(this);
    public final ke7 n = new ke7(this, (byte) 23);

    public c2a(int i) {
        this.r = i;
        xw7.f(i).a(this, xw7.x2);
        xw7.f(i).a(this, xw7.C2);
    }

    public static ze2 b() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ze2 ze2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || ze2Var == null || (groupCall = ze2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return ze2Var;
    }

    public static boolean e() {
        zo8 zo8Var;
        c2a c2aVar = w;
        return (c2aVar == null || (zo8Var = c2aVar.a) == null || !zo8Var.g()) ? false : true;
    }

    public static void f(Activity activity) {
        ap8 i;
        if (b() != null) {
            c2a c2aVar = w;
            if (c2aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                c2a c2aVar2 = new c2a(sharedInstance != null ? sharedInstance.getAccount() : znc.t0);
                w = c2aVar2;
                c2aVar = c2aVar2;
            }
            zo8 zo8Var = c2aVar.a;
            if (zo8Var == null || !zo8Var.f()) {
                c2aVar.a = xe3.c().k(c2aVar);
            }
            zo8 zo8Var2 = c2aVar.a;
            if (zo8Var2.c != 0 || (i = zo8Var2.i(activity, null, true)) == null) {
                return;
            }
            xo8 xo8Var = new xo8(i);
            c2aVar.e = xo8Var;
            c2aVar.b.a = xo8Var;
            c2aVar.a();
            c2aVar.s = SystemClock.elapsedRealtime();
            ke7 ke7Var = c2aVar.n;
            bm.r(ke7Var);
            bm.h3(ke7Var, 700L);
            jg5 jg5Var = jg5.o5;
            if (jg5Var != null) {
                jg5Var.dismiss();
            }
            y1a y1aVar = y1a.Q0;
            if (y1aVar != null) {
                y1aVar.dismiss();
            }
            bm.g3(new ft6((byte) 21));
        }
    }

    public static void h(boolean z) {
        jg5 jg5Var = jg5.o5;
        if (jg5Var != null && jg5Var.getWindow() != null) {
            jg5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        y1a y1aVar = y1a.Q0;
        if (y1aVar == null || y1aVar.getWindow() == null) {
            return;
        }
        y1aVar.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        ze2 b = b();
        c2a c2aVar = w;
        if (b != null) {
            if (c2aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                c2aVar = new c2a(sharedInstance != null ? sharedInstance.getAccount() : znc.t0);
                w = c2aVar;
            }
            zo8 zo8Var = c2aVar.a;
            if (zo8Var == null || !zo8Var.f()) {
                c2aVar.a = xe3.c().k(c2aVar);
            }
            w.a();
            w.a.e();
            return;
        }
        if (c2aVar != null) {
            w = null;
            int i = c2aVar.r;
            xw7.f(i).n(c2aVar, xw7.x2);
            xw7.f(i).n(c2aVar, xw7.C2);
            zo8 zo8Var2 = c2aVar.a;
            if (zo8Var2 != null) {
                c2aVar.a = null;
                zo8Var2.h();
            }
            c2aVar.g();
        }
    }

    @Override // wo8
    public final boolean C() {
        return true;
    }

    @Override // wo8
    public final boolean E(boolean z, float f, y9a y9aVar) {
        return false;
    }

    @Override // wo8
    public final boolean F() {
        return false;
    }

    @Override // wo8
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override // wo8
    public final View J(LaunchActivity launchActivity) {
        return new b2a(this, launchActivity);
    }

    @Override // wo8
    public final void L(View view) {
        if (view == this.f) {
            h(false);
        }
        b2a b2aVar = this.f;
        if (view == b2aVar) {
            b2aVar.b = false;
            bm.r(b2aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        b2a b2aVar2 = (b2a) view;
        b2aVar2.b = false;
        bm.r(b2aVar2.e);
        b2aVar2.a.d.e();
    }

    @Override // wo8
    public final void M(View view) {
        h(true);
    }

    @Override // wo8
    public final View O() {
        return null;
    }

    @Override // wo8
    public final boolean P() {
        return y1a.Q0 != null && jg5.p5;
    }

    @Override // wo8
    public final void R(ap8 ap8Var) {
        xo8 xo8Var = new xo8(ap8Var);
        this.e = xo8Var;
        this.b.a = xo8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        ke7 ke7Var = this.n;
        bm.r(ke7Var);
        bm.h3(ke7Var, 700L);
    }

    @Override // wo8
    public final int S() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // wo8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int X() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        ze2 b = b();
        if (b != null) {
            ArrayList arrayList = b.f;
            if (!arrayList.isEmpty()) {
                f = ((af2) arrayList.get(0)).c;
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

    public final void a() {
        TLRPC.GroupCallParticipant groupCallParticipant;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ze2 b = b();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || b == null || b.f.isEmpty()) {
            groupCallParticipant = null;
        } else {
            af2 af2Var = (af2) b.f.get(0);
            groupCallParticipant = af2Var.a;
            z = af2Var.b;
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
        if (l21.a) {
            zf4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // wo8
    public final boolean a0() {
        return b() != null;
    }

    @Override // wo8
    public final boolean b0() {
        return false;
    }

    @Override // wo8
    public final qq8 d0() {
        return null;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.x2 || i == xw7.C2) {
            a();
            b2a b2aVar = this.f;
            if (b2aVar != null) {
                b2aVar.a();
            }
        }
    }

    @Override // wo8
    public final boolean f0() {
        return false;
    }

    public final void g() {
        bm.r(this.n);
        a2a a2aVar = this.h;
        if (a2aVar != null) {
            a2aVar.a.J();
            VideoFrame videoFrame = a2aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                a2aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        xo8 xo8Var = this.e;
        if (xo8Var != null) {
            xo8Var.a();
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

    @Override // wo8
    public final void g0() {
        this.a = null;
        if (this.f != null) {
            h(false);
        }
        g();
        bm.g3(new ft6((byte) 21));
        bm.g3(new ft6((byte) 20));
    }

    @Override // wo8
    public final long getDuration() {
        return 0L;
    }

    @Override // wo8
    public final void h0(View view) {
        b2a b2aVar = (b2a) view;
        this.f = b2aVar;
        if (!b2aVar.b) {
            b2aVar.b = true;
            bm.h3(b2aVar.e, 500L);
        }
        b2aVar.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // wo8
    public final boolean i() {
        return true;
    }

    @Override // wo8
    public final long k() {
        return 0L;
    }

    @Override // wo8
    public final void k0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (sharedInstance == null || launchActivity == null || b() == null) {
            zo8 zo8Var = this.a;
            if (zo8Var != null) {
                zo8Var.b();
                return;
            }
            return;
        }
        if (jg5.o5 == null && y1a.Q0 == null) {
            jg5.O0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            xo8 xo8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new co9(this, xo8Var, (byte) 5));
            bm.g3(new ft6((byte) 21));
        }
    }

    @Override // wo8
    public final void l(View view) {
        h(false);
        b2a b2aVar = this.f;
        if (view == b2aVar) {
            b2aVar.b = false;
            bm.r(b2aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // wo8
    public final int n() {
        return 10;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // wo8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        ze2 b = b();
        if (b != null) {
            ArrayList arrayList = b.f;
            if (!arrayList.isEmpty()) {
                f = ((af2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // wo8
    public final float o0() {
        return 0.0f;
    }

    @Override // wo8
    public final void p(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        xo8 xo8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (xo8Var != null) {
            xo8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // wo8
    public final boolean t() {
        return false;
    }

    @Override // wo8
    public final boolean w0() {
        return true;
    }

    @Override // wo8
    public final boolean x0() {
        return false;
    }

    @Override // wo8
    public final void V() {
    }

    @Override // wo8
    public final void c() {
    }

    @Override // wo8
    public final void j() {
    }

    @Override // wo8
    public final void Y(float f) {
    }

    @Override // wo8
    public final void d(long j) {
    }

    @Override // wo8
    public final void z0(int i) {
    }

    @Override // wo8
    public final void q0(int i, ArrayList arrayList) {
    }

    @Override // wo8
    public final void s0(Canvas canvas, int i, int i2) {
    }
}
