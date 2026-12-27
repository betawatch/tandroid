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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eqe implements eu8 {
    public static eqe h;
    public hu8 a;
    public nc1 b;
    public long c;
    public boolean d;
    public final e2b e = new e2b(this, (byte) 16);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void d() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (jpe.p1 == null && dqe.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            eqe eqeVar = h;
            if (eqeVar != null) {
                h = null;
                hu8 hu8Var = eqeVar.a;
                if (hu8Var != null) {
                    eqeVar.a = null;
                    hu8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        eqe eqeVar2 = h;
        if (eqeVar2 == null) {
            eqeVar2 = new eqe();
            h = eqeVar2;
        }
        hu8 hu8Var2 = eqeVar2.a;
        if (hu8Var2 == null || !hu8Var2.f()) {
            eqeVar2.a = qh3.c().h(eqeVar2);
        }
        hu8 hu8Var3 = eqeVar2.a;
        if (hu8Var3.c == 2) {
            hu8Var3.e();
            return;
        }
        dqe d = jpe.p1 == null ? dqe.d() : null;
        hu8 hu8Var4 = eqeVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = hu8Var4.c;
        if (b != 3) {
            hu8Var4.g = r5;
            hu8Var4.h = z2;
            if (b == 2) {
                hu8Var4.d = r5;
            } else {
                hu8Var4.c = r5;
            }
            hu8Var4.b.d();
        }
        eqeVar2.a.e();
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
        return new nc1(launchActivity);
    }

    @Override // eu8
    public final void G(View view) {
        an.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        nc1 nc1Var = (nc1) view;
        nc1Var.f.b();
        nc1Var.a.d.e();
    }

    @Override // eu8
    public final boolean G0() {
        return true;
    }

    @Override // eu8
    public final boolean H() {
        return false;
    }

    @Override // eu8
    public final void H0(int i) {
        hc1.b(i, false);
        an.i3(new xab((byte) 12), 300L);
    }

    @Override // eu8
    public final void I(View view) {
        nc1 nc1Var;
        jpe jpeVar = jpe.p1;
        if (jpeVar == null || (nc1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        nc1Var.getClass();
        nc1Var.r = SystemClock.elapsedRealtime();
        nc1Var.b();
        jpeVar.n1 = this.b.a;
        jpeVar.o1 = true;
        jpeVar.y();
        try {
            ((WindowManager) jpeVar.b.getSystemService("window")).removeView(jpeVar.x0);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // eu8
    public final View J() {
        return null;
    }

    @Override // eu8
    public final boolean L() {
        jpe jpeVar = jpe.p1;
        return jpeVar != null && jpeVar.g0.isAttachedToWindow();
    }

    @Override // eu8
    public final int N() {
        return 0;
    }

    @Override // eu8
    public final int R() {
        int i;
        if (!nc1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        ipd a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // eu8
    public final boolean U() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // eu8
    public final boolean V() {
        return false;
    }

    @Override // eu8
    public final zv8 X() {
        return null;
    }

    public final ipd a() {
        ire ireVar;
        nc1 nc1Var = this.b;
        if (nc1Var != null) {
            hre hreVar = nc1Var.a.d;
            if (hreVar.e > 0) {
                return hreVar;
            }
        }
        jpe jpeVar = jpe.p1;
        if (jpeVar != null && (ireVar = jpeVar.g0) != null) {
            return ireVar.d;
        }
        dqe d = dqe.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // eu8
    public final boolean a0() {
        return false;
    }

    @Override // eu8
    public final void e0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        jpe jpeVar = jpe.p1;
        if (jpeVar != null) {
            jpeVar.J0 = true;
            jpeVar.g0.d.e();
            jpeVar.h0.d.e();
            jpeVar.f0.e();
            jpeVar.b();
            jpeVar.x0.d();
            jpe.p1 = null;
            d();
        }
        dqe.b();
    }

    @Override // eu8
    public final boolean g() {
        return true;
    }

    @Override // eu8
    public final long getDuration() {
        return 0L;
    }

    @Override // eu8
    public final void i0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        hc1.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        nc1 nc1Var = (nc1) view;
        this.b = nc1Var;
        nc1Var.b();
        this.c = hc1.c();
        this.d = nc1.a(VoIPService.getSharedInstance());
        e2b e2bVar = this.e;
        an.r(e2bVar);
        an.i3(e2bVar, 500L);
        this.f = false;
        if (jpe.p1 != null || dqe.d() == null) {
            return;
        }
        dqe d = dqe.d();
        ire ireVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, ireVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // eu8
    public final long j() {
        return 0L;
    }

    @Override // eu8
    public final void m(View view) {
        hc1.a = false;
        an.r(this.e);
        this.b = null;
        jpe jpeVar = jpe.p1;
        if (jpeVar != null) {
            try {
                if (jpeVar.x0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) jpeVar.b.getSystemService("window");
                    cpe cpeVar = jpeVar.x0;
                    cpeVar.getClass();
                    windowManager.addView(cpeVar, rre.a());
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
            jpeVar.o1 = false;
            jpeVar.n1 = null;
            jpeVar.y();
            jpeVar.x0.invalidate();
            return;
        }
        if (dqe.d() != null) {
            dqe d = dqe.d();
            dsd dsdVar = d.a;
            try {
                if (dsdVar.getParent() == null) {
                    d.c.addView(dsdVar, d.d);
                }
            } catch (Exception e2) {
                lk4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // eu8
    public final int p() {
        return 10;
    }

    @Override // eu8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // eu8
    public final int q0() {
        int i;
        if (!nc1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        ipd a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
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
    public final void w0(int i, ArrayList arrayList) {
        hc1.a(i, arrayList, false);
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
    public final void p0() {
    }

    @Override // eu8
    public final void M(iu8 iu8Var) {
    }

    @Override // eu8
    public final void S(float f) {
    }

    @Override // eu8
    public final void c(long j) {
    }

    @Override // eu8
    public final void x0(Canvas canvas, int i, int i2) {
    }
}
