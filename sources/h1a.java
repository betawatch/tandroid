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
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h1a implements mo8, ax7 {
    public static h1a w;
    public po8 a;
    public u3c c;
    public boolean d;
    public no8 e;
    public g1a f;
    public f1a h;
    public final int r;
    public long s;
    public final e1a b = new e1a(this);
    public final hw6 n = new hw6(this, (byte) 27);

    public h1a(int i) {
        this.r = i;
        ex7.f(i).a(this, ex7.x2);
        ex7.f(i).a(this, ex7.C2);
    }

    public static oe2 c() {
        r3c r3cVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        oe2 oe2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || oe2Var == null || (r3cVar = oe2Var.b) == null || !r3cVar.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return oe2Var;
    }

    public static boolean e() {
        po8 po8Var;
        h1a h1aVar = w;
        return (h1aVar == null || (po8Var = h1aVar.a) == null || !po8Var.g()) ? false : true;
    }

    public static void f(Activity activity) {
        qo8 i;
        if (c() != null) {
            h1a h1aVar = w;
            if (h1aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                h1a h1aVar2 = new h1a(sharedInstance != null ? sharedInstance.getAccount() : t9f.w0);
                w = h1aVar2;
                h1aVar = h1aVar2;
            }
            po8 po8Var = h1aVar.a;
            if (po8Var == null || !po8Var.f()) {
                h1aVar.a = xe3.b().h(h1aVar);
            }
            po8 po8Var2 = h1aVar.a;
            if (po8Var2.c != 0 || (i = po8Var2.i(activity, null, true)) == null) {
                return;
            }
            no8 no8Var = new no8(i);
            h1aVar.e = no8Var;
            h1aVar.b.a = no8Var;
            h1aVar.a();
            h1aVar.s = SystemClock.elapsedRealtime();
            hw6 hw6Var = h1aVar.n;
            nm.r(hw6Var);
            nm.i3(hw6Var, 700L);
            og5 og5Var = og5.r5;
            if (og5Var != null) {
                og5Var.dismiss();
            }
            d1a d1aVar = d1a.T0;
            if (d1aVar != null) {
                d1aVar.dismiss();
            }
            nm.h3(new ln6((byte) 24));
        }
    }

    public static void j(boolean z) {
        og5 og5Var = og5.r5;
        if (og5Var != null && og5Var.getWindow() != null) {
            og5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        d1a d1aVar = d1a.T0;
        if (d1aVar == null || d1aVar.getWindow() == null) {
            return;
        }
        d1aVar.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void m() {
        oe2 c = c();
        h1a h1aVar = w;
        if (c != null) {
            if (h1aVar == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                h1aVar = new h1a(sharedInstance != null ? sharedInstance.getAccount() : t9f.w0);
                w = h1aVar;
            }
            po8 po8Var = h1aVar.a;
            if (po8Var == null || !po8Var.f()) {
                h1aVar.a = xe3.b().h(h1aVar);
            }
            w.a();
            w.a.e();
            return;
        }
        if (h1aVar != null) {
            w = null;
            int i = h1aVar.r;
            ex7.f(i).n(h1aVar, ex7.x2);
            ex7.f(i).n(h1aVar, ex7.C2);
            po8 po8Var2 = h1aVar.a;
            if (po8Var2 != null) {
                h1aVar.a = null;
                po8Var2.h();
            }
            h1aVar.h();
        }
    }

    @Override // mo8
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    @Override // mo8
    public final View C(LaunchActivity launchActivity) {
        return new g1a(this, launchActivity);
    }

    @Override // mo8
    public final void D(View view) {
        if (view == this.f) {
            j(false);
        }
        g1a g1aVar = this.f;
        if (view == g1aVar) {
            g1aVar.b = false;
            nm.r(g1aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        g1a g1aVar2 = (g1a) view;
        g1aVar2.b = false;
        nm.r(g1aVar2.e);
        g1aVar2.a.d.e();
    }

    @Override // mo8
    public final boolean E() {
        return false;
    }

    @Override // mo8
    public final void F(View view) {
        j(true);
    }

    @Override // mo8
    public final View G() {
        return null;
    }

    @Override // mo8
    public final boolean H() {
        return d1a.T0 != null && og5.s5;
    }

    @Override // mo8
    public final void I(qo8 qo8Var) {
        no8 no8Var = new no8(qo8Var);
        this.e = no8Var;
        this.b.a = no8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        hw6 hw6Var = this.n;
        nm.r(hw6Var);
        nm.i3(hw6Var, 700L);
    }

    @Override // mo8
    public final int J() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // mo8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int L() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        oe2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((pe2) arrayList.get(0)).c;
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

    @Override // mo8
    public final boolean P() {
        return c() != null;
    }

    @Override // mo8
    public final boolean Q() {
        return false;
    }

    @Override // mo8
    public final hq8 S() {
        return null;
    }

    @Override // mo8
    public final boolean T() {
        return false;
    }

    @Override // mo8
    public final void U() {
        this.a = null;
        if (this.f != null) {
            j(false);
        }
        h();
        nm.h3(new ln6((byte) 24));
        nm.h3(new ln6((byte) 23));
    }

    @Override // mo8
    public final void X(View view) {
        g1a g1aVar = (g1a) view;
        this.f = g1aVar;
        if (!g1aVar.b) {
            g1aVar.b = true;
            nm.i3(g1aVar.e, 500L);
        }
        g1aVar.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // mo8
    public final void Y() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (sharedInstance == null || launchActivity == null || c() == null) {
            po8 po8Var = this.a;
            if (po8Var != null) {
                po8Var.b();
                return;
            }
            return;
        }
        if (og5.r5 == null && d1a.T0 == null) {
            og5.O0(launchActivity, j5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            no8 no8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new yn9(this, no8Var, (byte) 4));
            nm.h3(new ln6((byte) 24));
        }
    }

    public final void a() {
        u3c u3cVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        oe2 c = c();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || c == null || c.f.isEmpty()) {
            u3cVar = null;
        } else {
            pe2 pe2Var = (pe2) c.f.get(0);
            u3cVar = pe2Var.a;
            z = pe2Var.b;
        }
        u3c u3cVar2 = this.c;
        if (u3cVar == u3cVar2 && z == this.d) {
            return;
        }
        if (u3cVar2 != null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.removeExtraRemoteSink(this.c, this.d, this.b);
            }
            this.c = null;
        }
        if (u3cVar == null || sharedInstance == null || !sharedInstance.addExtraRemoteSink(u3cVar, z, this.b)) {
            return;
        }
        this.c = u3cVar;
        this.d = z;
        StringBuilder sb = new StringBuilder("bound ");
        sb.append(z ? u3cVar.presentationEndpoint : u3cVar.videoEndpoint);
        String sb2 = sb.toString();
        if (z21.a) {
            ug4.b("rtmp pip: ".concat(sb2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // mo8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        oe2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((pe2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // mo8
    public final sy9 b0() {
        return null;
    }

    @Override // mo8
    public final float d0() {
        return 0.0f;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.x2 || i == ex7.C2) {
            a();
            g1a g1aVar = this.f;
            if (g1aVar != null) {
                g1aVar.a();
            }
        }
    }

    @Override // mo8
    public final boolean g() {
        return true;
    }

    @Override // mo8
    public final long getDuration() {
        return 0L;
    }

    public final void h() {
        nm.r(this.n);
        f1a f1aVar = this.h;
        if (f1aVar != null) {
            f1aVar.a.J();
            VideoFrame videoFrame = f1aVar.b;
            if (videoFrame != null) {
                videoFrame.release();
                f1aVar.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        no8 no8Var = this.e;
        if (no8Var != null) {
            no8Var.a();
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

    @Override // mo8
    public final boolean j0() {
        return false;
    }

    @Override // mo8
    public final long k() {
        return 0L;
    }

    @Override // mo8
    public final boolean k0() {
        return true;
    }

    @Override // mo8
    public final void l(View view) {
        j(false);
        g1a g1aVar = this.f;
        if (view == g1aVar) {
            g1aVar.b = false;
            nm.r(g1aVar.e);
            this.f = null;
            this.b.b = null;
            a();
        }
    }

    @Override // mo8
    public final boolean l0() {
        return false;
    }

    @Override // mo8
    public final int q() {
        return 10;
    }

    @Override // mo8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        no8 no8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (no8Var != null) {
            no8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // mo8
    public final boolean s() {
        return false;
    }

    @Override // mo8
    public final boolean u() {
        return true;
    }

    @Override // mo8
    public final boolean x(boolean z, float f, e9a e9aVar) {
        return false;
    }

    @Override // mo8
    public final boolean z() {
        return false;
    }

    @Override // mo8
    public final void K() {
    }

    @Override // mo8
    public final void b() {
    }

    @Override // mo8
    public final void i() {
    }

    @Override // mo8
    public final void N(float f) {
    }

    @Override // mo8
    public final void d(long j) {
    }

    @Override // mo8
    public final void m0(int i) {
    }

    @Override // mo8
    public final void g0(int i, ArrayList arrayList) {
    }

    @Override // mo8
    public final void i0(Canvas canvas, int i, int i2) {
    }
}
