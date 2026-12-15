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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j0a implements gn8, qv7 {
    public static j0a w;
    public jn8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public hn8 e;
    public i0a f;
    public h0a h;
    public final int r;
    public long s;
    public final g0a b = new g0a(this);
    public final jd7 n = new jd7(this, (byte) 23);

    public j0a(int i) {
        this.r = i;
        uv7.f(i).a(this, uv7.x2);
        uv7.f(i).a(this, uv7.C2);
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
        jn8 jn8Var;
        j0a j0aVar = w;
        return (j0aVar == null || (jn8Var = j0aVar.a) == null || !jn8Var.g()) ? false : true;
    }

    public static void d(Activity activity) {
        kn8 i;
        if (b() != null) {
            j0a j0aVar = w;
            if (j0aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                j0a j0aVar2 = new j0a(sharedInstance != null ? sharedInstance.getAccount() : ilc.t0);
                w = j0aVar2;
                j0aVar = j0aVar2;
            }
            jn8 jn8Var = j0aVar.a;
            if (jn8Var == null || !jn8Var.f()) {
                j0aVar.a = bf3.c().k(j0aVar);
            }
            jn8 jn8Var2 = j0aVar.a;
            if (jn8Var2.c != 0 || (i = jn8Var2.i(activity, null, true)) == null) {
                return;
            }
            hn8 hn8Var = new hn8(i);
            j0aVar.e = hn8Var;
            j0aVar.b.a = hn8Var;
            j0aVar.a();
            j0aVar.s = SystemClock.elapsedRealtime();
            jd7 jd7Var = j0aVar.n;
            bm.r(jd7Var);
            bm.g3(jd7Var, 700L);
            xf5 xf5Var = xf5.o5;
            if (xf5Var != null) {
                xf5Var.dismiss();
            }
            f0a f0aVar = f0a.Q0;
            if (f0aVar != null) {
                f0aVar.dismiss();
            }
            bm.f3(new nn6((byte) 22));
        }
    }

    public static void h(boolean z) {
        xf5 xf5Var = xf5.o5;
        if (xf5Var != null && xf5Var.getWindow() != null) {
            xf5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        f0a f0aVar = f0a.Q0;
        if (f0aVar == null || f0aVar.getWindow() == null) {
            return;
        }
        f0aVar.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void i() {
        ze2 b = b();
        j0a j0aVar = w;
        if (b != null) {
            if (j0aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                j0aVar = new j0a(sharedInstance != null ? sharedInstance.getAccount() : ilc.t0);
                w = j0aVar;
            }
            jn8 jn8Var = j0aVar.a;
            if (jn8Var == null || !jn8Var.f()) {
                j0aVar.a = bf3.c().k(j0aVar);
            }
            w.a();
            w.a.e();
            return;
        }
        if (j0aVar != null) {
            w = null;
            int i = j0aVar.r;
            uv7.f(i).n(j0aVar, uv7.x2);
            uv7.f(i).n(j0aVar, uv7.C2);
            jn8 jn8Var2 = j0aVar.a;
            if (jn8Var2 != null) {
                j0aVar.a = null;
                jn8Var2.h();
            }
            j0aVar.e();
        }
    }

    @Override // gn8
    public final void A0(View view) {
        h(true);
    }

    @Override // gn8
    public final boolean C2() {
        return false;
    }

    @Override // gn8
    public final View E0() {
        return null;
    }

    @Override // gn8
    public final boolean F() {
        return false;
    }

    @Override // gn8
    public final boolean J0() {
        return f0a.Q0 != null && xf5.p5;
    }

    @Override // gn8
    public final void K0(kn8 kn8Var) {
        hn8 hn8Var = new hn8(kn8Var);
        this.e = hn8Var;
        this.b.a = hn8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        jd7 jd7Var = this.n;
        bm.r(jd7Var);
        bm.g3(jd7Var, 700L);
    }

    @Override // gn8
    public final void K1(View view) {
        i0a i0aVar = (i0a) view;
        this.f = i0aVar;
        if (!i0aVar.b) {
            i0aVar.b = true;
            bm.g3(i0aVar.e, 500L);
        }
        i0aVar.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // gn8
    public final int L0() {
        return 0;
    }

    @Override // gn8
    public final void O1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (sharedInstance == null || launchActivity == null || b() == null) {
            jn8 jn8Var = this.a;
            if (jn8Var != null) {
                jn8Var.b();
                return;
            }
            return;
        }
        if (xf5.o5 == null && f0a.Q0 == null) {
            xf5.N0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            hn8 hn8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new wo9(this, hn8Var, (byte) 3));
            bm.f3(new nn6((byte) 22));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // gn8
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

    @Override // gn8
    public final boolean S() {
        return true;
    }

    @Override // gn8
    public final boolean T(boolean z, float f, d8a d8aVar) {
        return false;
    }

    @Override // gn8
    public final boolean U() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // gn8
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

    @Override // gn8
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
            cg4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // gn8
    public final boolean d1() {
        return b() != null;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.x2 || i == uv7.C2) {
            a();
            i0a i0aVar = this.f;
            if (i0aVar != null) {
                i0aVar.a();
            }
        }
    }

    public final void e() {
        bm.r(this.n);
        h0a h0aVar = this.h;
        if (h0aVar != null) {
            h0aVar.a.K();
            VideoFrame videoFrame = h0aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                h0aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        hn8 hn8Var = this.e;
        if (hn8Var != null) {
            hn8Var.a();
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

    @Override // gn8
    public final boolean g1() {
        return false;
    }

    @Override // gn8
    public final long getDuration() {
        return 0L;
    }

    @Override // gn8
    public final boolean k() {
        return true;
    }

    @Override // gn8
    public final ap8 m1() {
        return null;
    }

    @Override // gn8
    public final long n() {
        return 0L;
    }

    @Override // gn8
    public final void o(View view) {
        h(false);
        i0a i0aVar = this.f;
        if (view == i0aVar) {
            i0aVar.b = false;
            bm.r(i0aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // gn8
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override // gn8
    public final View r0(LaunchActivity launchActivity) {
        return new i0a(this, launchActivity);
    }

    @Override // gn8
    public final boolean r1() {
        return false;
    }

    @Override // gn8
    public final void s0(View view) {
        if (view == this.f) {
            h(false);
        }
        i0a i0aVar = this.f;
        if (view == i0aVar) {
            i0aVar.b = false;
            bm.r(i0aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        i0a i0aVar2 = (i0a) view;
        i0aVar2.b = false;
        bm.r(i0aVar2.e);
        i0aVar2.a.d.e();
    }

    @Override // gn8
    public final int v() {
        return 10;
    }

    @Override // gn8
    public final void v1() {
        this.a = null;
        if (this.f != null) {
            h(false);
        }
        e();
        bm.f3(new nn6((byte) 22));
        bm.f3(new nn6((byte) 21));
    }

    @Override // gn8
    public final boolean v2() {
        return true;
    }

    @Override // gn8
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        hn8 hn8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (hn8Var != null) {
            hn8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // gn8
    public final void D2(int i) {
    }

    @Override // gn8
    public final void P0() {
    }

    @Override // gn8
    public final void W0(float f) {
    }

    @Override // gn8
    public final void f() {
    }

    @Override // gn8
    public final void g(long j) {
    }

    @Override // gn8
    public final void l() {
    }

    @Override // gn8
    public final void m2(int i, ArrayList arrayList) {
    }

    @Override // gn8
    public final void p2(Canvas canvas, int i, int i2) {
    }
}
