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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ntc implements am8 {
    public static ntc h;
    public dm8 a;
    public bb1 b;
    public long c;
    public boolean d;
    public final osa e = new osa((Object) this, (byte) 14);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (vsc.m1 == null && mtc.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            ntc ntcVar = h;
            if (ntcVar != null) {
                h = null;
                dm8 dm8Var = ntcVar.a;
                if (dm8Var != null) {
                    ntcVar.a = null;
                    dm8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        ntc ntcVar2 = h;
        if (ntcVar2 == null) {
            ntcVar2 = new ntc();
            h = ntcVar2;
        }
        dm8 dm8Var2 = ntcVar2.a;
        if (dm8Var2 == null || !dm8Var2.f()) {
            ntcVar2.a = ne3.b().h(ntcVar2);
        }
        dm8 dm8Var3 = ntcVar2.a;
        if (dm8Var3.c == 2) {
            dm8Var3.e();
            return;
        }
        mtc d = vsc.m1 == null ? mtc.d() : null;
        dm8 dm8Var4 = ntcVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = dm8Var4.c;
        if (b != 3) {
            dm8Var4.g = r5;
            dm8Var4.h = z2;
            if (b == 2) {
                dm8Var4.d = r5;
            } else {
                dm8Var4.c = r5;
            }
            dm8Var4.b.d();
        }
        ntcVar2.a.e();
    }

    @Override // am8
    public final void B0(int i, ArrayList arrayList) {
        va1.a(i, arrayList, false);
    }

    @Override // am8
    public final boolean G() {
        return true;
    }

    @Override // am8
    public final boolean H(boolean z, float f, t6a t6aVar) {
        return false;
    }

    @Override // am8
    public final boolean H0() {
        return true;
    }

    @Override // am8
    public final boolean I() {
        return false;
    }

    @Override // am8
    public final boolean K0() {
        return true;
    }

    @Override // am8
    public final void L(Rect rect) {
        rect.setEmpty();
    }

    @Override // am8
    public final void L0(int i) {
        va1.b(i, false);
        am.g3(new fta((byte) 15), 300L);
    }

    @Override // am8
    public final View M(LaunchActivity launchActivity) {
        return new bb1(launchActivity);
    }

    @Override // am8
    public final void N(View view) {
        am.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        bb1 bb1Var = (bb1) view;
        bb1Var.f.b();
        bb1Var.a.d.e();
    }

    @Override // am8
    public final void Q(View view) {
        bb1 bb1Var;
        vsc vscVar = vsc.m1;
        if (vscVar == null || (bb1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        bb1Var.getClass();
        bb1Var.r = SystemClock.elapsedRealtime();
        bb1Var.b();
        vscVar.k1 = this.b.a;
        vscVar.l1 = true;
        vscVar.y();
        try {
            ((WindowManager) vscVar.b.getSystemService("window")).removeView(vscVar.u0);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // am8
    public final View R() {
        return null;
    }

    @Override // am8
    public final boolean S() {
        vsc vscVar = vsc.m1;
        return vscVar != null && vscVar.d0.isAttachedToWindow();
    }

    @Override // am8
    public final int U() {
        return 0;
    }

    @Override // am8
    public final int X() {
        int i;
        if (!bb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        ouc a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    public final ouc a() {
        puc pucVar;
        bb1 bb1Var = this.b;
        if (bb1Var != null) {
            ouc oucVar = bb1Var.a.d;
            if (oucVar.e > 0) {
                return oucVar;
            }
        }
        vsc vscVar = vsc.m1;
        if (vscVar != null && (pucVar = vscVar.d0) != null) {
            return pucVar.d;
        }
        mtc d = mtc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // am8
    public final boolean a0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // am8
    public final boolean b0() {
        return false;
    }

    @Override // am8
    public final un8 e0() {
        return null;
    }

    @Override // am8
    public final boolean f() {
        return true;
    }

    @Override // am8
    public final long getDuration() {
        return 0L;
    }

    @Override // am8
    public final boolean j0() {
        return false;
    }

    @Override // am8
    public final long k() {
        return 0L;
    }

    @Override // am8
    public final void l(View view) {
        va1.a = false;
        am.r(this.e);
        this.b = null;
        vsc vscVar = vsc.m1;
        if (vscVar != null) {
            try {
                if (vscVar.u0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) vscVar.b.getSystemService("window");
                    osc oscVar = vscVar.u0;
                    oscVar.getClass();
                    windowManager.addView(oscVar, yuc.a());
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
            vscVar.l1 = false;
            vscVar.k1 = null;
            vscVar.y();
            vscVar.u0.invalidate();
            return;
        }
        if (mtc.d() != null) {
            mtc d = mtc.d();
            y2b y2bVar = d.a;
            try {
                if (y2bVar.getParent() == null) {
                    d.c.addView(y2bVar, d.d);
                }
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // am8
    public final void l0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        vsc vscVar = vsc.m1;
        if (vscVar != null) {
            vscVar.G0 = true;
            vscVar.d0.d.e();
            vscVar.e0.d.e();
            vscVar.c0.e();
            vscVar.b();
            vscVar.u0.d();
            vsc.m1 = null;
            c();
        }
        mtc.b();
    }

    @Override // am8
    public final int p() {
        return 10;
    }

    @Override // am8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // am8
    public final void s0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        va1.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        bb1 bb1Var = (bb1) view;
        this.b = bb1Var;
        bb1Var.b();
        this.c = va1.c();
        this.d = bb1.a(VoIPService.getSharedInstance());
        osa osaVar = this.e;
        am.r(osaVar);
        am.g3(osaVar, 500L);
        this.f = false;
        if (vsc.m1 != null || mtc.d() == null) {
            return;
        }
        mtc d = mtc.d();
        puc pucVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, pucVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // am8
    public final int v0() {
        int i;
        if (!bb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        ouc a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // am8
    public final float x0() {
        return 0.0f;
    }

    @Override // am8
    public final boolean z() {
        return false;
    }

    @Override // am8
    public final void T(em8 em8Var) {
    }

    @Override // am8
    public final void W() {
    }

    @Override // am8
    public final void Y(float f) {
    }

    @Override // am8
    public final void b() {
    }

    @Override // am8
    public final void e(long j) {
    }

    @Override // am8
    public final void i() {
    }

    @Override // am8
    public final void t0() {
    }

    @Override // am8
    public final void E0(Canvas canvas, int i, int i2) {
    }
}
