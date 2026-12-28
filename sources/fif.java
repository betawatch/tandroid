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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fif implements um8 {
    public static fif h;
    public xm8 a;
    public gb1 b;
    public long c;
    public boolean d;
    public final uaa e = new uaa(this, (byte) 20);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (lhf.p1 == null && eif.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            fif fifVar = h;
            if (fifVar != null) {
                h = null;
                xm8 xm8Var = fifVar.a;
                if (xm8Var != null) {
                    fifVar.a = null;
                    xm8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        fif fifVar2 = h;
        if (fifVar2 == null) {
            fifVar2 = new fif();
            h = fifVar2;
        }
        xm8 xm8Var2 = fifVar2.a;
        if (xm8Var2 == null || !xm8Var2.f()) {
            fifVar2.a = we3.b().h(fifVar2);
        }
        xm8 xm8Var3 = fifVar2.a;
        if (xm8Var3.c == 2) {
            xm8Var3.e();
            return;
        }
        eif d = lhf.p1 == null ? eif.d() : null;
        xm8 xm8Var4 = fifVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = xm8Var4.c;
        if (b != 3) {
            xm8Var4.g = r5;
            xm8Var4.h = z2;
            if (b == 2) {
                xm8Var4.d = r5;
            } else {
                xm8Var4.c = r5;
            }
            xm8Var4.b.d();
        }
        fifVar2.a.e();
    }

    @Override // um8
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    @Override // um8
    public final View C(LaunchActivity launchActivity) {
        return new gb1(launchActivity);
    }

    @Override // um8
    public final void D(View view) {
        nm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        gb1 gb1Var = (gb1) view;
        gb1Var.f.b();
        gb1Var.a.d.e();
    }

    @Override // um8
    public final boolean E() {
        return false;
    }

    @Override // um8
    public final void F(View view) {
        gb1 gb1Var;
        lhf lhfVar = lhf.p1;
        if (lhfVar == null || (gb1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        gb1Var.getClass();
        gb1Var.r = SystemClock.elapsedRealtime();
        gb1Var.b();
        lhfVar.n1 = this.b.a;
        lhfVar.o1 = true;
        lhfVar.y();
        try {
            ((WindowManager) lhfVar.b.getSystemService("window")).removeView(lhfVar.x0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // um8
    public final View G() {
        return null;
    }

    @Override // um8
    public final boolean H() {
        lhf lhfVar = lhf.p1;
        return lhfVar != null && lhfVar.g0.isAttachedToWindow();
    }

    @Override // um8
    public final int J() {
        return 0;
    }

    @Override // um8
    public final int L() {
        int i;
        if (!gb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        die a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // um8
    public final boolean P() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // um8
    public final boolean Q() {
        return false;
    }

    @Override // um8
    public final po8 S() {
        return null;
    }

    @Override // um8
    public final boolean T() {
        return false;
    }

    @Override // um8
    public final void U() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        lhf lhfVar = lhf.p1;
        if (lhfVar != null) {
            lhfVar.J0 = true;
            lhfVar.g0.d.e();
            lhfVar.h0.d.e();
            lhfVar.f0.e();
            lhfVar.b();
            lhfVar.x0.d();
            lhf.p1 = null;
            c();
        }
        eif.b();
    }

    @Override // um8
    public final void X(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ttg.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        gb1 gb1Var = (gb1) view;
        this.b = gb1Var;
        gb1Var.b();
        this.c = ttg.c();
        this.d = gb1.a(VoIPService.getSharedInstance());
        uaa uaaVar = this.e;
        nm.r(uaaVar);
        nm.i3(uaaVar, 500L);
        this.f = false;
        if (lhf.p1 != null || eif.d() == null) {
            return;
        }
        eif d = eif.d();
        jjf jjfVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, jjfVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // um8
    public final int Z() {
        int i;
        if (!gb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        die a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    public final die a() {
        jjf jjfVar;
        gb1 gb1Var = this.b;
        if (gb1Var != null) {
            ijf ijfVar = gb1Var.a.d;
            if (ijfVar.e > 0) {
                return ijfVar;
            }
        }
        lhf lhfVar = lhf.p1;
        if (lhfVar != null && (jjfVar = lhfVar.g0) != null) {
            return jjfVar.d;
        }
        eif d = eif.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // um8
    public final yw9 a0() {
        return null;
    }

    @Override // um8
    public final float b0() {
        return 0.0f;
    }

    @Override // um8
    public final void d0(int i, ArrayList arrayList) {
        ttg.a(i, arrayList, false);
    }

    @Override // um8
    public final boolean g() {
        return true;
    }

    @Override // um8
    public final long getDuration() {
        return 0L;
    }

    @Override // um8
    public final boolean i0() {
        return false;
    }

    @Override // um8
    public final boolean j0() {
        return true;
    }

    @Override // um8
    public final long k() {
        return 0L;
    }

    @Override // um8
    public final boolean k0() {
        return true;
    }

    @Override // um8
    public final void l(View view) {
        ttg.a = false;
        nm.r(this.e);
        this.b = null;
        lhf lhfVar = lhf.p1;
        if (lhfVar != null) {
            try {
                if (lhfVar.x0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) lhfVar.b.getSystemService("window");
                    ghf ghfVar = lhfVar.x0;
                    ghfVar.getClass();
                    windowManager.addView(ghfVar, sjf.a());
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
            lhfVar.o1 = false;
            lhfVar.n1 = null;
            lhfVar.y();
            lhfVar.x0.invalidate();
            return;
        }
        if (eif.d() != null) {
            eif d = eif.d();
            i8a i8aVar = d.a;
            try {
                if (i8aVar.getParent() == null) {
                    d.c.addView(i8aVar, d.d);
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // um8
    public final void l0(int i) {
        ttg.b(i, false);
        nm.i3(new u0b((byte) 12), 300L);
    }

    @Override // um8
    public final int q() {
        return 10;
    }

    @Override // um8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // um8
    public final boolean s() {
        return false;
    }

    @Override // um8
    public final boolean u() {
        return true;
    }

    @Override // um8
    public final boolean x(boolean z, float f, j7a j7aVar) {
        return false;
    }

    @Override // um8
    public final boolean z() {
        return false;
    }

    @Override // um8
    public final void K() {
    }

    @Override // um8
    public final void Y() {
    }

    @Override // um8
    public final void b() {
    }

    @Override // um8
    public final void i() {
    }

    @Override // um8
    public final void I(ym8 ym8Var) {
    }

    @Override // um8
    public final void N(float f) {
    }

    @Override // um8
    public final void d(long j) {
    }

    @Override // um8
    public final void h0(Canvas canvas, int i, int i2) {
    }
}
