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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g0a implements dn8, nv7 {
    public static g0a w;
    public gn8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public en8 e;
    public f0a f;
    public e0a h;
    public final int r;
    public long s;
    public final d0a b = new d0a(this);
    public final gd7 n = new gd7(this, (byte) 23);

    public g0a(int i) {
        this.r = i;
        rv7.f(i).a(this, rv7.x2);
        rv7.f(i).a(this, rv7.C2);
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

    public static boolean c() {
        gn8 gn8Var;
        g0a g0aVar = w;
        return (g0aVar == null || (gn8Var = g0aVar.a) == null || !gn8Var.g()) ? false : true;
    }

    public static void d(Activity activity) {
        hn8 i;
        if (b() != null) {
            g0a g0aVar = w;
            if (g0aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                g0a g0aVar2 = new g0a(sharedInstance != null ? sharedInstance.getAccount() : dlc.t0);
                w = g0aVar2;
                g0aVar = g0aVar2;
            }
            gn8 gn8Var = g0aVar.a;
            if (gn8Var == null || !gn8Var.f()) {
                g0aVar.a = bf3.c().k(g0aVar);
            }
            gn8 gn8Var2 = g0aVar.a;
            if (gn8Var2.c != 0 || (i = gn8Var2.i(activity, null, true)) == null) {
                return;
            }
            en8 en8Var = new en8(i);
            g0aVar.e = en8Var;
            g0aVar.b.a = en8Var;
            g0aVar.a();
            g0aVar.s = SystemClock.elapsedRealtime();
            gd7 gd7Var = g0aVar.n;
            bm.r(gd7Var);
            bm.g3(gd7Var, 700L);
            uf5 uf5Var = uf5.o5;
            if (uf5Var != null) {
                uf5Var.dismiss();
            }
            c0a c0aVar = c0a.Q0;
            if (c0aVar != null) {
                c0aVar.dismiss();
            }
            bm.f3(new kn6((byte) 22));
        }
    }

    public static void h(boolean z) {
        uf5 uf5Var = uf5.o5;
        if (uf5Var != null && uf5Var.getWindow() != null) {
            uf5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        c0a c0aVar = c0a.Q0;
        if (c0aVar == null || c0aVar.getWindow() == null) {
            return;
        }
        c0aVar.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void i() {
        ze2 b = b();
        g0a g0aVar = w;
        if (b != null) {
            if (g0aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                g0aVar = new g0a(sharedInstance != null ? sharedInstance.getAccount() : dlc.t0);
                w = g0aVar;
            }
            gn8 gn8Var = g0aVar.a;
            if (gn8Var == null || !gn8Var.f()) {
                g0aVar.a = bf3.c().k(g0aVar);
            }
            w.a();
            w.a.e();
            return;
        }
        if (g0aVar != null) {
            w = null;
            int i = g0aVar.r;
            rv7.f(i).n(g0aVar, rv7.x2);
            rv7.f(i).n(g0aVar, rv7.C2);
            gn8 gn8Var2 = g0aVar.a;
            if (gn8Var2 != null) {
                g0aVar.a = null;
                gn8Var2.h();
            }
            g0aVar.e();
        }
    }

    @Override // dn8
    public final void A0(View view) {
        h(true);
    }

    @Override // dn8
    public final boolean C2() {
        return false;
    }

    @Override // dn8
    public final View E0() {
        return null;
    }

    @Override // dn8
    public final boolean F() {
        return false;
    }

    @Override // dn8
    public final boolean J0() {
        return c0a.Q0 != null && uf5.p5;
    }

    @Override // dn8
    public final void K0(hn8 hn8Var) {
        en8 en8Var = new en8(hn8Var);
        this.e = en8Var;
        this.b.a = en8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        gd7 gd7Var = this.n;
        bm.r(gd7Var);
        bm.g3(gd7Var, 700L);
    }

    @Override // dn8
    public final void K1(View view) {
        f0a f0aVar = (f0a) view;
        this.f = f0aVar;
        if (!f0aVar.b) {
            f0aVar.b = true;
            bm.g3(f0aVar.e, 500L);
        }
        f0aVar.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // dn8
    public final int L0() {
        return 0;
    }

    @Override // dn8
    public final void O1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (sharedInstance == null || launchActivity == null || b() == null) {
            gn8 gn8Var = this.a;
            if (gn8Var != null) {
                gn8Var.b();
                return;
            }
            return;
        }
        if (uf5.o5 == null && c0a.Q0 == null) {
            uf5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            en8 en8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new to9(this, en8Var, (byte) 3));
            bm.f3(new kn6((byte) 22));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // dn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R1() {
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

    @Override // dn8
    public final boolean S() {
        return true;
    }

    @Override // dn8
    public final boolean T(boolean z, float f, a8a a8aVar) {
        return false;
    }

    @Override // dn8
    public final boolean U() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // dn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int U0() {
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

    @Override // dn8
    public final float Z1() {
        return 0.0f;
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
        if (o21.a) {
            bg4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // dn8
    public final boolean d1() {
        return b() != null;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.x2 || i == rv7.C2) {
            a();
            f0a f0aVar = this.f;
            if (f0aVar != null) {
                f0aVar.a();
            }
        }
    }

    public final void e() {
        bm.r(this.n);
        e0a e0aVar = this.h;
        if (e0aVar != null) {
            e0aVar.a.K();
            VideoFrame videoFrame = e0aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                e0aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        en8 en8Var = this.e;
        if (en8Var != null) {
            en8Var.a();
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

    @Override // dn8
    public final boolean g1() {
        return false;
    }

    @Override // dn8
    public final long getDuration() {
        return 0L;
    }

    @Override // dn8
    public final boolean k() {
        return true;
    }

    @Override // dn8
    public final xo8 m1() {
        return null;
    }

    @Override // dn8
    public final long n() {
        return 0L;
    }

    @Override // dn8
    public final void o(View view) {
        h(false);
        f0a f0aVar = this.f;
        if (view == f0aVar) {
            f0aVar.b = false;
            bm.r(f0aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // dn8
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override // dn8
    public final View r0(LaunchActivity launchActivity) {
        return new f0a(this, launchActivity);
    }

    @Override // dn8
    public final boolean r1() {
        return false;
    }

    @Override // dn8
    public final void s0(View view) {
        if (view == this.f) {
            h(false);
        }
        f0a f0aVar = this.f;
        if (view == f0aVar) {
            f0aVar.b = false;
            bm.r(f0aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        f0a f0aVar2 = (f0a) view;
        f0aVar2.b = false;
        bm.r(f0aVar2.e);
        f0aVar2.a.d.e();
    }

    @Override // dn8
    public final int v() {
        return 10;
    }

    @Override // dn8
    public final void v1() {
        this.a = null;
        if (this.f != null) {
            h(false);
        }
        e();
        bm.f3(new kn6((byte) 22));
        bm.f3(new kn6((byte) 21));
    }

    @Override // dn8
    public final boolean v2() {
        return true;
    }

    @Override // dn8
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        en8 en8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (en8Var != null) {
            en8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // dn8
    public final void D2(int i) {
    }

    @Override // dn8
    public final void P0() {
    }

    @Override // dn8
    public final void W0(float f) {
    }

    @Override // dn8
    public final void f() {
    }

    @Override // dn8
    public final void g(long j) {
    }

    @Override // dn8
    public final void l() {
    }

    @Override // dn8
    public final void m2(int i, ArrayList arrayList) {
    }

    @Override // dn8
    public final void p2(Canvas canvas, int i, int i2) {
    }
}
