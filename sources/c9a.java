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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c9a implements ev8, a38 {
    public static c9a w;
    public hv8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public fv8 e;
    public b9a f;
    public a9a h;
    public final int r;
    public long s;
    public final z8a b = new z8a(this);
    public final ak7 n = new ak7(this, (byte) 23);

    public c9a(int i) {
        this.r = i;
        e38.f(i).a(this, e38.x2);
        e38.f(i).a(this, e38.C2);
    }

    public static wg2 d() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        wg2 wg2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || wg2Var == null || (groupCall = wg2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return wg2Var;
    }

    public static boolean e() {
        hv8 hv8Var;
        c9a c9aVar = w;
        return (c9aVar == null || (hv8Var = c9aVar.a) == null || !hv8Var.g()) ? false : true;
    }

    public static void f(Activity activity) {
        iv8 i;
        if (d() != null) {
            c9a c9aVar = w;
            if (c9aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                c9a c9aVar2 = new c9a(sharedInstance != null ? sharedInstance.getAccount() : mfe.w0);
                w = c9aVar2;
                c9aVar = c9aVar2;
            }
            hv8 hv8Var = c9aVar.a;
            if (hv8Var == null || !hv8Var.f()) {
                c9aVar.a = rh3.c().h(c9aVar);
            }
            hv8 hv8Var2 = c9aVar.a;
            if (hv8Var2.c != 0 || (i = hv8Var2.i(activity, null, true)) == null) {
                return;
            }
            fv8 fv8Var = new fv8(i);
            c9aVar.e = fv8Var;
            c9aVar.b.a = fv8Var;
            c9aVar.a();
            c9aVar.s = SystemClock.elapsedRealtime();
            ak7 ak7Var = c9aVar.n;
            an.r(ak7Var);
            an.i3(ak7Var, 700L);
            pl5 pl5Var = pl5.r5;
            if (pl5Var != null) {
                pl5Var.dismiss();
            }
            y8a y8aVar = y8a.T0;
            if (y8aVar != null) {
                y8aVar.dismiss();
            }
            an.h3(new w07((byte) 20));
        }
    }

    public static void k(boolean z) {
        pl5 pl5Var = pl5.r5;
        if (pl5Var != null && pl5Var.getWindow() != null) {
            pl5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        y8a y8aVar = y8a.T0;
        if (y8aVar == null || y8aVar.getWindow() == null) {
            return;
        }
        y8aVar.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void l() {
        wg2 d = d();
        c9a c9aVar = w;
        if (d != null) {
            if (c9aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                c9aVar = new c9a(sharedInstance != null ? sharedInstance.getAccount() : mfe.w0);
                w = c9aVar;
            }
            hv8 hv8Var = c9aVar.a;
            if (hv8Var == null || !hv8Var.f()) {
                c9aVar.a = rh3.c().h(c9aVar);
            }
            w.a();
            w.a.e();
            return;
        }
        if (c9aVar != null) {
            w = null;
            int i = c9aVar.r;
            e38.f(i).n(c9aVar, e38.x2);
            e38.f(i).n(c9aVar, e38.C2);
            hv8 hv8Var2 = c9aVar.a;
            if (hv8Var2 != null) {
                c9aVar.a = null;
                hv8Var2.h();
            }
            c9aVar.h();
        }
    }

    @Override // ev8
    public final boolean A() {
        return false;
    }

    @Override // ev8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // ev8
    public final boolean E0() {
        return true;
    }

    @Override // ev8
    public final View F(LaunchActivity launchActivity) {
        return new b9a(this, launchActivity);
    }

    @Override // ev8
    public final boolean F0() {
        return false;
    }

    @Override // ev8
    public final void G(View view) {
        if (view == this.f) {
            k(false);
        }
        b9a b9aVar = this.f;
        if (view == b9aVar) {
            b9aVar.b = false;
            an.r(b9aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        b9a b9aVar2 = (b9a) view;
        b9aVar2.b = false;
        an.r(b9aVar2.e);
        b9aVar2.a.d.e();
    }

    @Override // ev8
    public final boolean H() {
        return false;
    }

    @Override // ev8
    public final void I(View view) {
        k(true);
    }

    @Override // ev8
    public final View J() {
        return null;
    }

    @Override // ev8
    public final boolean L() {
        return y8a.T0 != null && pl5.s5;
    }

    @Override // ev8
    public final void M(iv8 iv8Var) {
        fv8 fv8Var = new fv8(iv8Var);
        this.e = fv8Var;
        this.b.a = fv8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        ak7 ak7Var = this.n;
        an.r(ak7Var);
        an.i3(ak7Var, 700L);
    }

    @Override // ev8
    public final int N() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // ev8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        wg2 d = d();
        if (d != null) {
            ArrayList arrayList = d.f;
            if (!arrayList.isEmpty()) {
                f = ((xg2) arrayList.get(0)).c;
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

    @Override // ev8
    public final boolean U() {
        return d() != null;
    }

    @Override // ev8
    public final boolean V() {
        return false;
    }

    @Override // ev8
    public final zw8 X() {
        return null;
    }

    public final void a() {
        TLRPC.GroupCallParticipant groupCallParticipant;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        wg2 d = d();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || d == null || d.f.isEmpty()) {
            groupCallParticipant = null;
        } else {
            xg2 xg2Var = (xg2) d.f.get(0);
            groupCallParticipant = xg2Var.a;
            z = xg2Var.b;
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
        if (a41.a) {
            mk4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // ev8
    public final boolean a0() {
        return false;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.x2 || i == e38.C2) {
            a();
            b9a b9aVar = this.f;
            if (b9aVar != null) {
                b9aVar.a();
            }
        }
    }

    @Override // ev8
    public final void e0() {
        this.a = null;
        if (this.f != null) {
            k(false);
        }
        h();
        an.h3(new w07((byte) 20));
        an.h3(new w07((byte) 19));
    }

    @Override // ev8
    public final boolean g() {
        return true;
    }

    @Override // ev8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        an.r(this.n);
        a9a a9aVar = this.h;
        if (a9aVar != null) {
            a9aVar.a.J();
            VideoFrame videoFrame = a9aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                a9aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        fv8 fv8Var = this.e;
        if (fv8Var != null) {
            fv8Var.a();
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

    @Override // ev8
    public final void i0(View view) {
        b9a b9aVar = (b9a) view;
        this.f = b9aVar;
        if (!b9aVar.b) {
            b9aVar.b = true;
            an.i3(b9aVar.e, 500L);
        }
        b9aVar.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // ev8
    public final long j() {
        return 0L;
    }

    @Override // ev8
    public final void m(View view) {
        k(false);
        b9a b9aVar = this.f;
        if (view == b9aVar) {
            b9aVar.b = false;
            an.r(b9aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // ev8
    public final int p() {
        return 10;
    }

    @Override // ev8
    public final void p0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (sharedInstance == null || launchActivity == null || d() == null) {
            hv8 hv8Var = this.a;
            if (hv8Var != null) {
                hv8Var.b();
                return;
            }
            return;
        }
        if (pl5.r5 == null && y8a.T0 == null) {
            pl5.O0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            fv8 fv8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new pu9(this, fv8Var, (byte) 5));
            an.h3(new w07((byte) 20));
        }
    }

    @Override // ev8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        fv8 fv8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (fv8Var != null) {
            fv8Var.a();
        }
        surfaceTexture.release();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // ev8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int q0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        wg2 d = d();
        if (d != null) {
            ArrayList arrayList = d.f;
            if (!arrayList.isEmpty()) {
                f = ((xg2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // ev8
    public final g6a s0() {
        return null;
    }

    @Override // ev8
    public final boolean t() {
        return false;
    }

    @Override // ev8
    public final float t0() {
        return 0.0f;
    }

    @Override // ev8
    public final boolean y() {
        return true;
    }

    @Override // ev8
    public final boolean y0() {
        return false;
    }

    @Override // ev8
    public final boolean z(boolean z, float f, dha dhaVar) {
        return false;
    }

    @Override // ev8
    public final void P() {
    }

    @Override // ev8
    public final void b() {
    }

    @Override // ev8
    public final void i() {
    }

    @Override // ev8
    public final void H0(int i) {
    }

    @Override // ev8
    public final void S(float f) {
    }

    @Override // ev8
    public final void c(long j) {
    }

    @Override // ev8
    public final void w0(int i, ArrayList arrayList) {
    }

    @Override // ev8
    public final void x0(Canvas canvas, int i, int i2) {
    }
}
