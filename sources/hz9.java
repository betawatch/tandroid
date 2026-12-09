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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hz9 implements km8, zu7 {
    public static hz9 w;
    public nm8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public lm8 e;
    public gz9 f;
    public fz9 h;
    public final int r;
    public long s;
    public final ez9 b = new ez9(this);
    public final va7 n = new va7(this, (byte) 24);

    public hz9(int i) {
        this.r = i;
        dv7.f(i).a(this, dv7.x2);
        dv7.f(i).a(this, dv7.C2);
    }

    public static ue2 c() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ue2 ue2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || ue2Var == null || (groupCall = ue2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return ue2Var;
    }

    public static boolean d() {
        nm8 nm8Var;
        hz9 hz9Var = w;
        return (hz9Var == null || (nm8Var = hz9Var.a) == null || !nm8Var.g()) ? false : true;
    }

    public static void e(Activity activity) {
        om8 i;
        if (c() != null) {
            hz9 hz9Var = w;
            if (hz9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                hz9 hz9Var2 = new hz9(sharedInstance != null ? sharedInstance.getAccount() : njc.t0);
                w = hz9Var2;
                hz9Var = hz9Var2;
            }
            nm8 nm8Var = hz9Var.a;
            if (nm8Var == null || !nm8Var.f()) {
                hz9Var.a = pe3.b().h(hz9Var);
            }
            nm8 nm8Var2 = hz9Var.a;
            if (nm8Var2.c != 0 || (i = nm8Var2.i(activity, null, true)) == null) {
                return;
            }
            lm8 lm8Var = new lm8(i);
            hz9Var.e = lm8Var;
            hz9Var.b.a = lm8Var;
            hz9Var.a();
            hz9Var.s = SystemClock.elapsedRealtime();
            va7 va7Var = hz9Var.n;
            bm.r(va7Var);
            bm.g3(va7Var, 700L);
            xe5 xe5Var = xe5.o5;
            if (xe5Var != null) {
                xe5Var.dismiss();
            }
            dz9 dz9Var = dz9.Q0;
            if (dz9Var != null) {
                dz9Var.dismiss();
            }
            bm.f3(new lm6((byte) 23));
        }
    }

    public static void j(boolean z) {
        xe5 xe5Var = xe5.o5;
        if (xe5Var != null && xe5Var.getWindow() != null) {
            xe5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        dz9 dz9Var = dz9.Q0;
        if (dz9Var == null || dz9Var.getWindow() == null) {
            return;
        }
        dz9Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        ue2 c = c();
        hz9 hz9Var = w;
        if (c != null) {
            if (hz9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                hz9Var = new hz9(sharedInstance != null ? sharedInstance.getAccount() : njc.t0);
                w = hz9Var;
            }
            nm8 nm8Var = hz9Var.a;
            if (nm8Var == null || !nm8Var.f()) {
                hz9Var.a = pe3.b().h(hz9Var);
            }
            w.a();
            w.a.e();
            return;
        }
        if (hz9Var != null) {
            w = null;
            int i = hz9Var.r;
            dv7.f(i).n(hz9Var, dv7.x2);
            dv7.f(i).n(hz9Var, dv7.C2);
            nm8 nm8Var2 = hz9Var.a;
            if (nm8Var2 != null) {
                hz9Var.a = null;
                nm8Var2.h();
            }
            hz9Var.h();
        }
    }

    @Override // km8
    public final boolean B() {
        return false;
    }

    @Override // km8
    public final boolean H0() {
        return true;
    }

    @Override // km8
    public final boolean I() {
        return true;
    }

    @Override // km8
    public final boolean J(boolean z, float f, z6a z6aVar) {
        return false;
    }

    @Override // km8
    public final boolean K() {
        return false;
    }

    @Override // km8
    public final boolean K0() {
        return false;
    }

    @Override // km8
    public final void N(Rect rect) {
        rect.setEmpty();
    }

    @Override // km8
    public final View O(LaunchActivity launchActivity) {
        return new gz9(this, launchActivity);
    }

    @Override // km8
    public final void P(View view) {
        if (view == this.f) {
            j(false);
        }
        gz9 gz9Var = this.f;
        if (view == gz9Var) {
            gz9Var.b = false;
            bm.r(gz9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        gz9 gz9Var2 = (gz9) view;
        gz9Var2.b = false;
        bm.r(gz9Var2.e);
        gz9Var2.a.d.e();
    }

    @Override // km8
    public final void S(View view) {
        j(true);
    }

    @Override // km8
    public final View T() {
        return null;
    }

    @Override // km8
    public final boolean U() {
        return dz9.Q0 != null && xe5.p5;
    }

    @Override // km8
    public final void V(om8 om8Var) {
        lm8 lm8Var = new lm8(om8Var);
        this.e = lm8Var;
        this.b.a = lm8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        va7 va7Var = this.n;
        bm.r(va7Var);
        bm.g3(va7Var, 700L);
    }

    @Override // km8
    public final int W() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // km8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Z() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        ue2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((ve2) arrayList.get(0)).c;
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
        ue2 c = c();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || c == null || c.f.isEmpty()) {
            groupCallParticipant = null;
        } else {
            ve2 ve2Var = (ve2) c.f.get(0);
            groupCallParticipant = ve2Var.a;
            z = ve2Var.b;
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
        if (o21.a) {
            mf4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // km8
    public final boolean d0() {
        return c() != null;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.x2 || i == dv7.C2) {
            a();
            gz9 gz9Var = this.f;
            if (gz9Var != null) {
                gz9Var.a();
            }
        }
    }

    @Override // km8
    public final boolean e0() {
        return false;
    }

    @Override // km8
    public final boolean g() {
        return true;
    }

    @Override // km8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        bm.r(this.n);
        fz9 fz9Var = this.h;
        if (fz9Var != null) {
            fz9Var.a.K();
            VideoFrame videoFrame = fz9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                fz9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        lm8 lm8Var = this.e;
        if (lm8Var != null) {
            lm8Var.a();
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

    @Override // km8
    public final eo8 h0() {
        return null;
    }

    @Override // km8
    public final long k() {
        return 0L;
    }

    @Override // km8
    public final boolean k0() {
        return false;
    }

    @Override // km8
    public final void l(View view) {
        j(false);
        gz9 gz9Var = this.f;
        if (view == gz9Var) {
            gz9Var.b = false;
            bm.r(gz9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // km8
    public final void m0() {
        this.a = null;
        if (this.f != null) {
            j(false);
        }
        h();
        bm.f3(new lm6((byte) 23));
        bm.f3(new lm6((byte) 22));
    }

    @Override // km8
    public final int q() {
        return 10;
    }

    @Override // km8
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        lm8 lm8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (lm8Var != null) {
            lm8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // km8
    public final void t0(View view) {
        gz9 gz9Var = (gz9) view;
        this.f = gz9Var;
        if (!gz9Var.b) {
            gz9Var.b = true;
            bm.g3(gz9Var.e, 500L);
        }
        gz9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // km8
    public final void v0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance == null || launchActivity == null || c() == null) {
            nm8 nm8Var = this.a;
            if (nm8Var != null) {
                nm8Var.b();
                return;
            }
            return;
        }
        if (xe5.o5 == null && dz9.Q0 == null) {
            xe5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            lm8 lm8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new jp9(this, lm8Var, (byte) 1));
            bm.f3(new lm6((byte) 23));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // km8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int x0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        ue2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((ve2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // km8
    public final float y0() {
        return 0.0f;
    }

    @Override // km8
    public final void L0(int i) {
    }

    @Override // km8
    public final void Y() {
    }

    @Override // km8
    public final void a0(float f) {
    }

    @Override // km8
    public final void b() {
    }

    @Override // km8
    public final void f(long j) {
    }

    @Override // km8
    public final void i() {
    }

    @Override // km8
    public final void B0(int i, ArrayList arrayList) {
    }

    @Override // km8
    public final void D0(Canvas canvas, int i, int i2) {
    }
}
