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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ioc implements ug8 {
    public static ioc h;
    public xg8 a;
    public sa1 b;
    public long c;
    public boolean d;
    public final mpa e = new mpa(this, (byte) 14);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (pnc.m1 == null && hoc.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            ioc iocVar = h;
            if (iocVar != null) {
                h = null;
                xg8 xg8Var = iocVar.a;
                if (xg8Var != null) {
                    iocVar.a = null;
                    xg8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        ioc iocVar2 = h;
        if (iocVar2 == null) {
            iocVar2 = new ioc();
            h = iocVar2;
        }
        xg8 xg8Var2 = iocVar2.a;
        if (xg8Var2 == null || !xg8Var2.f()) {
            iocVar2.a = nd3.b().k(iocVar2);
        }
        xg8 xg8Var3 = iocVar2.a;
        if (xg8Var3.c == 2) {
            xg8Var3.e();
            return;
        }
        hoc d = pnc.m1 == null ? hoc.d() : null;
        xg8 xg8Var4 = iocVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = xg8Var4.c;
        if (b != 3) {
            xg8Var4.g = r5;
            xg8Var4.h = z2;
            if (b == 2) {
                xg8Var4.d = r5;
            } else {
                xg8Var4.c = r5;
            }
            xg8Var4.b.d();
        }
        iocVar2.a.e();
    }

    @Override // ug8
    public final void B0(int i) {
        ma1.b(i, false);
        hm.d3(new jva((byte) 11), 300L);
    }

    @Override // ug8
    public final boolean D() {
        return true;
    }

    @Override // ug8
    public final boolean F(boolean z, float f, v1a v1aVar) {
        return false;
    }

    @Override // ug8
    public final boolean G() {
        return false;
    }

    @Override // ug8
    public final void I(Rect rect) {
        rect.setEmpty();
    }

    @Override // ug8
    public final View J(LaunchActivity launchActivity) {
        return new sa1(launchActivity);
    }

    @Override // ug8
    public final void K(View view) {
        hm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        sa1 sa1Var = (sa1) view;
        sa1Var.f.b();
        sa1Var.a.d.e();
    }

    @Override // ug8
    public final void M(View view) {
        sa1 sa1Var;
        pnc pncVar = pnc.m1;
        if (pncVar == null || (sa1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        sa1Var.getClass();
        sa1Var.r = SystemClock.elapsedRealtime();
        sa1Var.b();
        pncVar.k1 = this.b.a;
        pncVar.l1 = true;
        pncVar.y();
        try {
            ((WindowManager) pncVar.b.getSystemService("window")).removeView(pncVar.u0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // ug8
    public final View O() {
        return null;
    }

    @Override // ug8
    public final boolean P() {
        pnc pncVar = pnc.m1;
        return pncVar != null && pncVar.d0.isAttachedToWindow();
    }

    @Override // ug8
    public final int R() {
        return 0;
    }

    @Override // ug8
    public final int T() {
        int i;
        if (!sa1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        jpc a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // ug8
    public final boolean W() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // ug8
    public final boolean X() {
        return false;
    }

    @Override // ug8
    public final oi8 Z() {
        return null;
    }

    public final jpc a() {
        kpc kpcVar;
        sa1 sa1Var = this.b;
        if (sa1Var != null) {
            jpc jpcVar = sa1Var.a.d;
            if (jpcVar.e > 0) {
                return jpcVar;
            }
        }
        pnc pncVar = pnc.m1;
        if (pncVar != null && (kpcVar = pncVar.d0) != null) {
            return kpcVar.d;
        }
        hoc d = hoc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // ug8
    public final boolean b0() {
        return false;
    }

    @Override // ug8
    public final void e0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        pnc pncVar = pnc.m1;
        if (pncVar != null) {
            pncVar.G0 = true;
            pncVar.d0.d.e();
            pncVar.e0.d.e();
            pncVar.c0.e();
            pncVar.b();
            pncVar.u0.d();
            pnc.m1 = null;
            c();
        }
        hoc.b();
    }

    @Override // ug8
    public final long getDuration() {
        return 0L;
    }

    @Override // ug8
    public final boolean i() {
        return true;
    }

    @Override // ug8
    public final long k() {
        return 0L;
    }

    @Override // ug8
    public final void l(View view) {
        ma1.a = false;
        hm.r(this.e);
        this.b = null;
        pnc pncVar = pnc.m1;
        if (pncVar != null) {
            try {
                if (pncVar.u0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) pncVar.b.getSystemService("window");
                    inc incVar = pncVar.u0;
                    incVar.getClass();
                    windowManager.addView(incVar, tpc.a());
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
            pncVar.l1 = false;
            pncVar.k1 = null;
            pncVar.y();
            pncVar.u0.invalidate();
            return;
        }
        if (hoc.d() != null) {
            hoc d = hoc.d();
            vsb vsbVar = d.a;
            try {
                if (vsbVar.getParent() == null) {
                    d.c.addView(vsbVar, d.d);
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // ug8
    public final void m0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ma1.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        sa1 sa1Var = (sa1) view;
        this.b = sa1Var;
        sa1Var.b();
        this.c = ma1.c();
        this.d = sa1.a(VoIPService.getSharedInstance());
        mpa mpaVar = this.e;
        hm.r(mpaVar);
        hm.d3(mpaVar, 500L);
        this.f = false;
        if (pnc.m1 != null || hoc.d() == null) {
            return;
        }
        hoc d = hoc.d();
        kpc kpcVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, kpcVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // ug8
    public final int o0() {
        int i;
        if (!sa1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        jpc a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // ug8
    public final float p0() {
        return 0.0f;
    }

    @Override // ug8
    public final int q() {
        return 10;
    }

    @Override // ug8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // ug8
    public final void r0(int i, ArrayList arrayList) {
        ma1.a(i, arrayList, false);
    }

    @Override // ug8
    public final boolean v() {
        return false;
    }

    @Override // ug8
    public final boolean y0() {
        return true;
    }

    @Override // ug8
    public final boolean z0() {
        return true;
    }

    @Override // ug8
    public final void S() {
    }

    @Override // ug8
    public final void b() {
    }

    @Override // ug8
    public final void j() {
    }

    @Override // ug8
    public final void n0() {
    }

    @Override // ug8
    public final void Q(yg8 yg8Var) {
    }

    @Override // ug8
    public final void U(float f) {
    }

    @Override // ug8
    public final void g(long j) {
    }

    @Override // ug8
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
