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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j9a implements iv8, f38 {
    public static j9a w;
    public lv8 a;
    public TLRPC.GroupCallParticipant c;
    public boolean d;
    public jv8 e;
    public i9a f;
    public h9a h;
    public final int r;
    public long s;
    public final g9a b = new g9a(this);
    public final kk7 n = new kk7(this, (byte) 23);

    public j9a(int i) {
        this.r = i;
        j38.f(i).a(this, j38.x2);
        j38.f(i).a(this, j38.C2);
    }

    public static fh2 d() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        fh2 fh2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || fh2Var == null || (groupCall = fh2Var.b) == null || !groupCall.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return fh2Var;
    }

    public static boolean e() {
        lv8 lv8Var;
        j9a j9aVar = w;
        return (j9aVar == null || (lv8Var = j9aVar.a) == null || !lv8Var.g()) ? false : true;
    }

    public static void f(Activity activity) {
        mv8 i;
        if (d() != null) {
            j9a j9aVar = w;
            if (j9aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                j9a j9aVar2 = new j9a(sharedInstance != null ? sharedInstance.getAccount() : hwc.w0);
                w = j9aVar2;
                j9aVar = j9aVar2;
            }
            lv8 lv8Var = j9aVar.a;
            if (lv8Var == null || !lv8Var.f()) {
                j9aVar.a = zh3.c().h(j9aVar);
            }
            lv8 lv8Var2 = j9aVar.a;
            if (lv8Var2.c != 0 || (i = lv8Var2.i(activity, null, true)) == null) {
                return;
            }
            jv8 jv8Var = new jv8(i);
            j9aVar.e = jv8Var;
            j9aVar.b.a = jv8Var;
            j9aVar.b();
            j9aVar.s = SystemClock.elapsedRealtime();
            kk7 kk7Var = j9aVar.n;
            cn.r(kk7Var);
            cn.h3(kk7Var, 700L);
            yl5 yl5Var = yl5.r5;
            if (yl5Var != null) {
                yl5Var.dismiss();
            }
            f9a f9aVar = f9a.T0;
            if (f9aVar != null) {
                f9aVar.dismiss();
            }
            cn.g3(new hz6((byte) 21));
        }
    }

    public static void j(boolean z) {
        yl5 yl5Var = yl5.r5;
        if (yl5Var != null && yl5Var.getWindow() != null) {
            yl5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        f9a f9aVar = f9a.T0;
        if (f9aVar == null || f9aVar.getWindow() == null) {
            return;
        }
        f9aVar.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        fh2 d = d();
        j9a j9aVar = w;
        if (d != null) {
            if (j9aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                j9aVar = new j9a(sharedInstance != null ? sharedInstance.getAccount() : hwc.w0);
                w = j9aVar;
            }
            lv8 lv8Var = j9aVar.a;
            if (lv8Var == null || !lv8Var.f()) {
                j9aVar.a = zh3.c().h(j9aVar);
            }
            w.b();
            w.a.e();
            return;
        }
        if (j9aVar != null) {
            w = null;
            int i = j9aVar.r;
            j38.f(i).n(j9aVar, j38.x2);
            j38.f(i).n(j9aVar, j38.C2);
            lv8 lv8Var2 = j9aVar.a;
            if (lv8Var2 != null) {
                j9aVar.a = null;
                lv8Var2.h();
            }
            j9aVar.h();
        }
    }

    @Override // iv8
    public final boolean A0() {
        return false;
    }

    @Override // iv8
    public final boolean B() {
        return false;
    }

    @Override // iv8
    public final boolean C0() {
        return true;
    }

    @Override // iv8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // iv8
    public final boolean E0() {
        return false;
    }

    @Override // iv8
    public final View H(LaunchActivity launchActivity) {
        return new i9a(this, launchActivity);
    }

    @Override // iv8
    public final void I(View view) {
        if (view == this.f) {
            j(false);
        }
        i9a i9aVar = this.f;
        if (view == i9aVar) {
            i9aVar.b = false;
            cn.r(i9aVar.e);
            this.f = null;
            this.b.b = null;
            b();
        }
        i9a i9aVar2 = (i9a) view;
        i9aVar2.b = false;
        cn.r(i9aVar2.e);
        i9aVar2.a.d.e();
    }

    @Override // iv8
    public final boolean N() {
        return false;
    }

    @Override // iv8
    public final void O(View view) {
        j(true);
    }

    @Override // iv8
    public final View Q() {
        return null;
    }

    @Override // iv8
    public final boolean R() {
        return f9a.T0 != null && yl5.s5;
    }

    @Override // iv8
    public final void S(mv8 mv8Var) {
        jv8 jv8Var = new jv8(mv8Var);
        this.e = jv8Var;
        this.b.a = jv8Var;
        b();
        this.s = SystemClock.elapsedRealtime();
        kk7 kk7Var = this.n;
        cn.r(kk7Var);
        cn.h3(kk7Var, 700L);
    }

    @Override // iv8
    public final int T() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // iv8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Y() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        fh2 d = d();
        if (d != null) {
            ArrayList arrayList = d.f;
            if (!arrayList.isEmpty()) {
                f = ((gh2) arrayList.get(0)).c;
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

    @Override // iv8
    public final boolean a0() {
        return d() != null;
    }

    public final void b() {
        TLRPC.GroupCallParticipant groupCallParticipant;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        fh2 d = d();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || d == null || d.f.isEmpty()) {
            groupCallParticipant = null;
        } else {
            gh2 gh2Var = (gh2) d.f.get(0);
            groupCallParticipant = gh2Var.a;
            z = gh2Var.b;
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
        if (g41.a) {
            tk4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // iv8
    public final boolean b0() {
        return false;
    }

    @Override // iv8
    public final ex8 c0() {
        return null;
    }

    @Override // iv8
    public final boolean d0() {
        return false;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.x2 || i == j38.C2) {
            b();
            i9a i9aVar = this.f;
            if (i9aVar != null) {
                i9aVar.a();
            }
        }
    }

    @Override // iv8
    public final boolean g() {
        return true;
    }

    @Override // iv8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        cn.r(this.n);
        h9a h9aVar = this.h;
        if (h9aVar != null) {
            h9aVar.a.J();
            VideoFrame videoFrame = h9aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                h9aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        jv8 jv8Var = this.e;
        if (jv8Var != null) {
            jv8Var.a();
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

    @Override // iv8
    public final void h0() {
        this.a = null;
        if (this.f != null) {
            j(false);
        }
        h();
        cn.g3(new hz6((byte) 21));
        cn.g3(new hz6((byte) 20));
    }

    @Override // iv8
    public final void j0(View view) {
        i9a i9aVar = (i9a) view;
        this.f = i9aVar;
        if (!i9aVar.b) {
            i9aVar.b = true;
            cn.h3(i9aVar.e, 500L);
        }
        i9aVar.a();
        this.b.b = this.f.a.d;
        b();
    }

    @Override // iv8
    public final long k() {
        return 0L;
    }

    @Override // iv8
    public final void l(View view) {
        j(false);
        i9a i9aVar = this.f;
        if (view == i9aVar) {
            i9aVar.b = false;
            cn.r(i9aVar.e);
            this.f = null;
            this.b.b = null;
            b();
        }
    }

    @Override // iv8
    public final void n0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (sharedInstance == null || launchActivity == null || d() == null) {
            lv8 lv8Var = this.a;
            if (lv8Var != null) {
                lv8Var.b();
                return;
            }
            return;
        }
        if (yl5.r5 == null && f9a.T0 == null) {
            yl5.O0(launchActivity, k5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            jv8 jv8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new vh9(this, jv8Var, (byte) 6));
            cn.g3(new hz6((byte) 21));
        }
    }

    @Override // iv8
    public final int p() {
        return 10;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // iv8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int p0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        fh2 d = d();
        if (d != null) {
            ArrayList arrayList = d.f;
            if (!arrayList.isEmpty()) {
                f = ((gh2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // iv8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        jv8 jv8Var = this.e;
        this.e = null;
        this.b.a = null;
        b();
        if (jv8Var != null) {
            jv8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // iv8
    public final boolean s() {
        return false;
    }

    @Override // iv8
    public final p6a s0() {
        return null;
    }

    @Override // iv8
    public final float t0() {
        return 0.0f;
    }

    @Override // iv8
    public final boolean y() {
        return true;
    }

    @Override // iv8
    public final boolean z(boolean z, float f, lha lhaVar) {
        return false;
    }

    @Override // iv8
    public final void W() {
    }

    @Override // iv8
    public final void a() {
    }

    @Override // iv8
    public final void i() {
    }

    @Override // iv8
    public final void F0(int i) {
    }

    @Override // iv8
    public final void Z(float f) {
    }

    @Override // iv8
    public final void c(long j) {
    }

    @Override // iv8
    public final void u0(int i, ArrayList arrayList) {
    }

    @Override // iv8
    public final void z0(Canvas canvas, int i, int i2) {
    }
}
