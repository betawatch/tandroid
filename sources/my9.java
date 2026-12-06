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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class my9 implements dl8, ut7 {
    public static my9 w;
    public gl8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public el8 e;
    public ly9 f;
    public ky9 h;
    public final int r;
    public long s;
    public final jy9 b = new jy9(this);
    public final q97 n = new q97(this, (byte) 24);

    public my9(int i) {
        this.r = i;
        yt7.f(i).a(this, yt7.x2);
        yt7.f(i).a(this, yt7.C2);
    }

    public static qe2 c() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        qe2 qe2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || qe2Var == null || (groupCall = qe2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return qe2Var;
    }

    public static boolean d() {
        gl8 gl8Var;
        my9 my9Var = w;
        return (my9Var == null || (gl8Var = my9Var.a) == null || !gl8Var.g()) ? false : true;
    }

    public static void e(Activity activity) {
        hl8 i;
        if (c() != null) {
            my9 my9Var = w;
            if (my9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                my9 my9Var2 = new my9(sharedInstance != null ? sharedInstance.getAccount() : uic.t0);
                w = my9Var2;
                my9Var = my9Var2;
            }
            gl8 gl8Var = my9Var.a;
            if (gl8Var == null || !gl8Var.f()) {
                my9Var.a = ke3.b().h(my9Var);
            }
            gl8 gl8Var2 = my9Var.a;
            if (gl8Var2.c != 0 || (i = gl8Var2.i(activity, null, true)) == null) {
                return;
            }
            el8 el8Var = new el8(i);
            my9Var.e = el8Var;
            my9Var.b.a = el8Var;
            my9Var.a();
            my9Var.s = SystemClock.elapsedRealtime();
            q97 q97Var = my9Var.n;
            ul.r(q97Var);
            ul.f3(q97Var, 700L);
            td5 td5Var = td5.o5;
            if (td5Var != null) {
                td5Var.dismiss();
            }
            hy9 hy9Var = hy9.Q0;
            if (hy9Var != null) {
                hy9Var.dismiss();
            }
            ul.e3(new hl6((byte) 22));
        }
    }

    public static void j(boolean z) {
        td5 td5Var = td5.o5;
        if (td5Var != null && td5Var.getWindow() != null) {
            td5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        hy9 hy9Var = hy9.Q0;
        if (hy9Var == null || hy9Var.getWindow() == null) {
            return;
        }
        hy9Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        qe2 c = c();
        my9 my9Var = w;
        if (c != null) {
            if (my9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                my9Var = new my9(sharedInstance != null ? sharedInstance.getAccount() : uic.t0);
                w = my9Var;
            }
            gl8 gl8Var = my9Var.a;
            if (gl8Var == null || !gl8Var.f()) {
                my9Var.a = ke3.b().h(my9Var);
            }
            w.a();
            w.a.e();
            return;
        }
        if (my9Var != null) {
            w = null;
            int i = my9Var.r;
            yt7.f(i).n(my9Var, yt7.x2);
            yt7.f(i).n(my9Var, yt7.C2);
            gl8 gl8Var2 = my9Var.a;
            if (gl8Var2 != null) {
                my9Var.a = null;
                gl8Var2.h();
            }
            my9Var.h();
        }
    }

    @Override // dl8
    public final boolean A() {
        return false;
    }

    @Override // dl8
    public final boolean H0() {
        return true;
    }

    @Override // dl8
    public final boolean I() {
        return true;
    }

    @Override // dl8
    public final boolean J(boolean z, float f, f6a f6aVar) {
        return false;
    }

    @Override // dl8
    public final boolean K() {
        return false;
    }

    @Override // dl8
    public final boolean K0() {
        return false;
    }

    @Override // dl8
    public final void N(Rect rect) {
        rect.setEmpty();
    }

    @Override // dl8
    public final View O(LaunchActivity launchActivity) {
        return new ly9(this, launchActivity);
    }

    @Override // dl8
    public final void P(View view) {
        if (view == this.f) {
            j(false);
        }
        ly9 ly9Var = this.f;
        if (view == ly9Var) {
            ly9Var.b = false;
            ul.r(ly9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        ly9 ly9Var2 = (ly9) view;
        ly9Var2.b = false;
        ul.r(ly9Var2.e);
        ly9Var2.a.d.e();
    }

    @Override // dl8
    public final void S(View view) {
        j(true);
    }

    @Override // dl8
    public final View T() {
        return null;
    }

    @Override // dl8
    public final boolean U() {
        return hy9.Q0 != null && td5.p5;
    }

    @Override // dl8
    public final void V(hl8 hl8Var) {
        el8 el8Var = new el8(hl8Var);
        this.e = el8Var;
        this.b.a = el8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        q97 q97Var = this.n;
        ul.r(q97Var);
        ul.f3(q97Var, 700L);
    }

    @Override // dl8
    public final int W() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // dl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Z() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        qe2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((re2) arrayList.get(0)).c;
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
        qe2 c = c();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || c == null || c.f.isEmpty()) {
            groupCallParticipant = null;
        } else {
            re2 re2Var = (re2) c.f.get(0);
            groupCallParticipant = re2Var.a;
            z = re2Var.b;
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
        if (j21.a) {
            if4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // dl8
    public final boolean d0() {
        return c() != null;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.x2 || i == yt7.C2) {
            a();
            ly9 ly9Var = this.f;
            if (ly9Var != null) {
                ly9Var.a();
            }
        }
    }

    @Override // dl8
    public final boolean e0() {
        return false;
    }

    @Override // dl8
    public final boolean g() {
        return true;
    }

    @Override // dl8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        ul.r(this.n);
        ky9 ky9Var = this.h;
        if (ky9Var != null) {
            ky9Var.a.K();
            VideoFrame videoFrame = ky9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                ky9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        el8 el8Var = this.e;
        if (el8Var != null) {
            el8Var.a();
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

    @Override // dl8
    public final xm8 i0() {
        return null;
    }

    @Override // dl8
    public final long k() {
        return 0L;
    }

    @Override // dl8
    public final boolean k0() {
        return false;
    }

    @Override // dl8
    public final void l(View view) {
        j(false);
        ly9 ly9Var = this.f;
        if (view == ly9Var) {
            ly9Var.b = false;
            ul.r(ly9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // dl8
    public final void m0() {
        this.a = null;
        if (this.f != null) {
            j(false);
        }
        h();
        ul.e3(new hl6((byte) 22));
        ul.e3(new hl6((byte) 21));
    }

    @Override // dl8
    public final int q() {
        return 10;
    }

    @Override // dl8
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        el8 el8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (el8Var != null) {
            el8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // dl8
    public final void t0(View view) {
        ly9 ly9Var = (ly9) view;
        this.f = ly9Var;
        if (!ly9Var.b) {
            ly9Var.b = true;
            ul.f3(ly9Var.e, 500L);
        }
        ly9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // dl8
    public final void v0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (sharedInstance == null || launchActivity == null || c() == null) {
            gl8 gl8Var = this.a;
            if (gl8Var != null) {
                gl8Var.b();
                return;
            }
            return;
        }
        if (td5.o5 == null && hy9.Q0 == null) {
            td5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            el8 el8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new iy9(this, el8Var, (byte) 0));
            ul.e3(new hl6((byte) 22));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // dl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int x0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        qe2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((re2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // dl8
    public final float y0() {
        return 0.0f;
    }

    @Override // dl8
    public final void L0(int i) {
    }

    @Override // dl8
    public final void Y() {
    }

    @Override // dl8
    public final void a0(float f) {
    }

    @Override // dl8
    public final void b() {
    }

    @Override // dl8
    public final void f(long j) {
    }

    @Override // dl8
    public final void i() {
    }

    @Override // dl8
    public final void A0(int i, ArrayList arrayList) {
    }

    @Override // dl8
    public final void E0(Canvas canvas, int i, int i2) {
    }
}
