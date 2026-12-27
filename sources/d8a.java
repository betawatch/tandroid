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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d8a implements eu8, m28 {
    public static d8a w;
    public hu8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public fu8 e;
    public c8a f;
    public b8a h;
    public final int r;
    public long s;
    public final a8a b = new a8a(this);
    public final mj7 n = new mj7(this, (byte) 23);

    public d8a(int i) {
        this.r = i;
        q28.f(i).a(this, q28.x2);
        q28.f(i).a(this, q28.C2);
    }

    public static vg2 d() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        vg2 vg2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || vg2Var == null || (groupCall = vg2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return vg2Var;
    }

    public static boolean e() {
        hu8 hu8Var;
        d8a d8aVar = w;
        return (d8aVar == null || (hu8Var = d8aVar.a) == null || !hu8Var.g()) ? false : true;
    }

    public static void f(Activity activity) {
        iu8 i;
        if (d() != null) {
            d8a d8aVar = w;
            if (d8aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                d8a d8aVar2 = new d8a(sharedInstance != null ? sharedInstance.getAccount() : aee.w0);
                w = d8aVar2;
                d8aVar = d8aVar2;
            }
            hu8 hu8Var = d8aVar.a;
            if (hu8Var == null || !hu8Var.f()) {
                d8aVar.a = qh3.c().h(d8aVar);
            }
            hu8 hu8Var2 = d8aVar.a;
            if (hu8Var2.c != 0 || (i = hu8Var2.i(activity, null, true)) == null) {
                return;
            }
            fu8 fu8Var = new fu8(i);
            d8aVar.e = fu8Var;
            d8aVar.b.a = fu8Var;
            d8aVar.a();
            d8aVar.s = SystemClock.elapsedRealtime();
            mj7 mj7Var = d8aVar.n;
            an.r(mj7Var);
            an.i3(mj7Var, 700L);
            nl5 nl5Var = nl5.r5;
            if (nl5Var != null) {
                nl5Var.dismiss();
            }
            z7a z7aVar = z7a.T0;
            if (z7aVar != null) {
                z7aVar.dismiss();
            }
            an.h3(new i07((byte) 20));
        }
    }

    public static void k(boolean z) {
        nl5 nl5Var = nl5.r5;
        if (nl5Var != null && nl5Var.getWindow() != null) {
            nl5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        z7a z7aVar = z7a.T0;
        if (z7aVar == null || z7aVar.getWindow() == null) {
            return;
        }
        z7aVar.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void l() {
        vg2 d = d();
        d8a d8aVar = w;
        if (d != null) {
            if (d8aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                d8aVar = new d8a(sharedInstance != null ? sharedInstance.getAccount() : aee.w0);
                w = d8aVar;
            }
            hu8 hu8Var = d8aVar.a;
            if (hu8Var == null || !hu8Var.f()) {
                d8aVar.a = qh3.c().h(d8aVar);
            }
            w.a();
            w.a.e();
            return;
        }
        if (d8aVar != null) {
            w = null;
            int i = d8aVar.r;
            q28.f(i).n(d8aVar, q28.x2);
            q28.f(i).n(d8aVar, q28.C2);
            hu8 hu8Var2 = d8aVar.a;
            if (hu8Var2 != null) {
                d8aVar.a = null;
                hu8Var2.h();
            }
            d8aVar.h();
        }
    }

    @Override // eu8
    public final boolean A() {
        return false;
    }

    @Override // eu8
    public final boolean D0() {
        return true;
    }

    @Override // eu8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // eu8
    public final View F(LaunchActivity launchActivity) {
        return new c8a(this, launchActivity);
    }

    @Override // eu8
    public final void G(View view) {
        if (view == this.f) {
            k(false);
        }
        c8a c8aVar = this.f;
        if (view == c8aVar) {
            c8aVar.b = false;
            an.r(c8aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        c8a c8aVar2 = (c8a) view;
        c8aVar2.b = false;
        an.r(c8aVar2.e);
        c8aVar2.a.d.e();
    }

    @Override // eu8
    public final boolean G0() {
        return false;
    }

    @Override // eu8
    public final boolean H() {
        return false;
    }

    @Override // eu8
    public final void I(View view) {
        k(true);
    }

    @Override // eu8
    public final View J() {
        return null;
    }

    @Override // eu8
    public final boolean L() {
        return z7a.T0 != null && nl5.s5;
    }

    @Override // eu8
    public final void M(iu8 iu8Var) {
        fu8 fu8Var = new fu8(iu8Var);
        this.e = fu8Var;
        this.b.a = fu8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        mj7 mj7Var = this.n;
        an.r(mj7Var);
        an.i3(mj7Var, 700L);
    }

    @Override // eu8
    public final int N() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // eu8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        vg2 d = d();
        if (d != null) {
            ArrayList arrayList = d.f;
            if (!arrayList.isEmpty()) {
                f = ((wg2) arrayList.get(0)).c;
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

    @Override // eu8
    public final boolean U() {
        return d() != null;
    }

    @Override // eu8
    public final boolean V() {
        return false;
    }

    @Override // eu8
    public final zv8 X() {
        return null;
    }

    public final void a() {
        TLRPC.GroupCallParticipant groupCallParticipant;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        vg2 d = d();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || d == null || d.f.isEmpty()) {
            groupCallParticipant = null;
        } else {
            wg2 wg2Var = (wg2) d.f.get(0);
            groupCallParticipant = wg2Var.a;
            z = wg2Var.b;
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
        if (z31.a) {
            lk4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // eu8
    public final boolean a0() {
        return false;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.x2 || i == q28.C2) {
            a();
            c8a c8aVar = this.f;
            if (c8aVar != null) {
                c8aVar.a();
            }
        }
    }

    @Override // eu8
    public final void e0() {
        this.a = null;
        if (this.f != null) {
            k(false);
        }
        h();
        an.h3(new i07((byte) 20));
        an.h3(new i07((byte) 19));
    }

    @Override // eu8
    public final boolean g() {
        return true;
    }

    @Override // eu8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        an.r(this.n);
        b8a b8aVar = this.h;
        if (b8aVar != null) {
            b8aVar.a.J();
            VideoFrame videoFrame = b8aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                b8aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        fu8 fu8Var = this.e;
        if (fu8Var != null) {
            fu8Var.a();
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

    @Override // eu8
    public final void i0(View view) {
        c8a c8aVar = (c8a) view;
        this.f = c8aVar;
        if (!c8aVar.b) {
            c8aVar.b = true;
            an.i3(c8aVar.e, 500L);
        }
        c8aVar.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // eu8
    public final long j() {
        return 0L;
    }

    @Override // eu8
    public final void m(View view) {
        k(false);
        c8a c8aVar = this.f;
        if (view == c8aVar) {
            c8aVar.b = false;
            an.r(c8aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // eu8
    public final int p() {
        return 10;
    }

    @Override // eu8
    public final void p0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (sharedInstance == null || launchActivity == null || d() == null) {
            hu8 hu8Var = this.a;
            if (hu8Var != null) {
                hu8Var.b();
                return;
            }
            return;
        }
        if (nl5.r5 == null && z7a.T0 == null) {
            nl5.O0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            fu8 fu8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new qt9(this, fu8Var, (byte) 5));
            an.h3(new i07((byte) 20));
        }
    }

    @Override // eu8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        fu8 fu8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (fu8Var != null) {
            fu8Var.a();
        }
        surfaceTexture.release();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // eu8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int q0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        vg2 d = d();
        if (d != null) {
            ArrayList arrayList = d.f;
            if (!arrayList.isEmpty()) {
                f = ((wg2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // eu8
    public final h5a r0() {
        return null;
    }

    @Override // eu8
    public final boolean t() {
        return false;
    }

    @Override // eu8
    public final float t0() {
        return 0.0f;
    }

    @Override // eu8
    public final boolean y() {
        return true;
    }

    @Override // eu8
    public final boolean z(boolean z, float f, ega egaVar) {
        return false;
    }

    @Override // eu8
    public final boolean z0() {
        return false;
    }

    @Override // eu8
    public final void P() {
    }

    @Override // eu8
    public final void b() {
    }

    @Override // eu8
    public final void i() {
    }

    @Override // eu8
    public final void H0(int i) {
    }

    @Override // eu8
    public final void S(float f) {
    }

    @Override // eu8
    public final void c(long j) {
    }

    @Override // eu8
    public final void w0(int i, ArrayList arrayList) {
    }

    @Override // eu8
    public final void x0(Canvas canvas, int i, int i2) {
    }
}
