// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class irc implements oj8 {
    public static irc h;
    public sj8 a;
    public qa1 b;
    public long c;
    public boolean d;
    public final ppa e = new ppa(this, (byte) 16);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (qqc.m1 == null && hrc.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            irc ircVar = h;
            if (ircVar != null) {
                h = null;
                sj8 sj8Var = ircVar.a;
                if (sj8Var != null) {
                    ircVar.a = null;
                    sj8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        irc ircVar2 = h;
        if (ircVar2 == null) {
            ircVar2 = new irc();
            h = ircVar2;
        }
        sj8 sj8Var2 = ircVar2.a;
        if (sj8Var2 == null || !sj8Var2.f()) {
            ircVar2.a = ee3.b().h(ircVar2);
        }
        sj8 sj8Var3 = ircVar2.a;
        if (sj8Var3.c == 2) {
            sj8Var3.e();
            return;
        }
        hrc d = qqc.m1 == null ? hrc.d() : null;
        sj8 sj8Var4 = ircVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = sj8Var4.c;
        if (b != 3) {
            sj8Var4.g = r5;
            sj8Var4.h = z2;
            if (b == 2) {
                sj8Var4.d = r5;
            } else {
                sj8Var4.c = r5;
            }
            sj8Var4.b.d();
        }
        ircVar2.a.e();
    }

    @Override // oj8
    public final boolean B() {
        return true;
    }

    @Override // oj8
    public final boolean B0() {
        return true;
    }

    @Override // oj8
    public final boolean C(boolean z, float f, n4a n4aVar) {
        return false;
    }

    @Override // oj8
    public final void C0(int i) {
        ka1.b(i, false);
        ol.e3(new hya((byte) 12), 300L);
    }

    @Override // oj8
    public final boolean D() {
        return false;
    }

    @Override // oj8
    public final void F(Rect rect) {
        rect.setEmpty();
    }

    @Override // oj8
    public final View G(LaunchActivity launchActivity) {
        return new qa1(launchActivity);
    }

    @Override // oj8
    public final void H(View view) {
        ol.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        qa1 qa1Var = (qa1) view;
        qa1Var.f.b();
        qa1Var.a.d.e();
    }

    @Override // oj8
    public final void L(View view) {
        qa1 qa1Var;
        qqc qqcVar = qqc.m1;
        if (qqcVar == null || (qa1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        qa1Var.getClass();
        qa1Var.r = SystemClock.elapsedRealtime();
        qa1Var.b();
        qqcVar.k1 = this.b.a;
        qqcVar.l1 = true;
        qqcVar.y();
        try {
            ((WindowManager) qqcVar.b.getSystemService("window")).removeView(qqcVar.u0);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // oj8
    public final View M() {
        return null;
    }

    @Override // oj8
    public final boolean N() {
        qqc qqcVar = qqc.m1;
        return qqcVar != null && qqcVar.d0.isAttachedToWindow();
    }

    @Override // oj8
    public final int P() {
        return 0;
    }

    @Override // oj8
    public final int S() {
        int i;
        if (!qa1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        jsc a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // oj8
    public final boolean W() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // oj8
    public final boolean X() {
        return false;
    }

    public final jsc a() {
        ksc kscVar;
        qa1 qa1Var = this.b;
        if (qa1Var != null) {
            jsc jscVar = qa1Var.a.d;
            if (jscVar.e > 0) {
                return jscVar;
            }
        }
        qqc qqcVar = qqc.m1;
        if (qqcVar != null && (kscVar = qqcVar.d0) != null) {
            return kscVar.d;
        }
        hrc d = hrc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // oj8
    public final jl8 a0() {
        return null;
    }

    @Override // oj8
    public final boolean c0() {
        return false;
    }

    @Override // oj8
    public final void e0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        qqc qqcVar = qqc.m1;
        if (qqcVar != null) {
            qqcVar.G0 = true;
            qqcVar.d0.d.e();
            qqcVar.e0.d.e();
            qqcVar.c0.e();
            qqcVar.b();
            qqcVar.u0.d();
            qqc.m1 = null;
            c();
        }
        hrc.b();
    }

    @Override // oj8
    public final boolean g() {
        return true;
    }

    @Override // oj8
    public final long getDuration() {
        return 0L;
    }

    @Override // oj8
    public final long k() {
        return 0L;
    }

    @Override // oj8
    public final void l(View view) {
        ka1.a = false;
        ol.r(this.e);
        this.b = null;
        qqc qqcVar = qqc.m1;
        if (qqcVar != null) {
            try {
                if (qqcVar.u0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) qqcVar.b.getSystemService("window");
                    jqc jqcVar = qqcVar.u0;
                    jqcVar.getClass();
                    windowManager.addView(jqcVar, tsc.a());
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
            qqcVar.l1 = false;
            qqcVar.k1 = null;
            qqcVar.y();
            qqcVar.u0.invalidate();
            return;
        }
        if (hrc.d() != null) {
            hrc d = hrc.d();
            qvb qvbVar = d.a;
            try {
                if (qvbVar.getParent() == null) {
                    d.c.addView(qvbVar, d.d);
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // oj8
    public final void l0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ka1.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        qa1 qa1Var = (qa1) view;
        this.b = qa1Var;
        qa1Var.b();
        this.c = ka1.c();
        this.d = qa1.a(VoIPService.getSharedInstance());
        ppa ppaVar = this.e;
        ol.r(ppaVar);
        ol.e3(ppaVar, 500L);
        this.f = false;
        if (qqc.m1 != null || hrc.d() == null) {
            return;
        }
        hrc d = hrc.d();
        ksc kscVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, kscVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // oj8
    public final int o0() {
        int i;
        if (!qa1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        jsc a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // oj8
    public final int p() {
        return 10;
    }

    @Override // oj8
    public final float q0() {
        return 0.0f;
    }

    @Override // oj8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // oj8
    public final void t0(int i, ArrayList arrayList) {
        ka1.a(i, arrayList, false);
    }

    @Override // oj8
    public final boolean u() {
        return false;
    }

    @Override // oj8
    public final boolean x0() {
        return true;
    }

    @Override // oj8
    public final void O(tj8 tj8Var) {
    }

    @Override // oj8
    public final void R() {
    }

    @Override // oj8
    public final void T(float f) {
    }

    @Override // oj8
    public final void b() {
    }

    @Override // oj8
    public final void d(long j) {
    }

    @Override // oj8
    public final void j() {
    }

    @Override // oj8
    public final void n0() {
    }

    @Override // oj8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
