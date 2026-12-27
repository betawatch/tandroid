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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tre implements ev8 {
    public static tre h;
    public hv8 a;
    public oc1 b;
    public long c;
    public boolean d;
    public final d3b e = new d3b(this, (byte) 16);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void d() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (yqe.p1 == null && sre.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            tre treVar = h;
            if (treVar != null) {
                h = null;
                hv8 hv8Var = treVar.a;
                if (hv8Var != null) {
                    treVar.a = null;
                    hv8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        tre treVar2 = h;
        if (treVar2 == null) {
            treVar2 = new tre();
            h = treVar2;
        }
        hv8 hv8Var2 = treVar2.a;
        if (hv8Var2 == null || !hv8Var2.f()) {
            treVar2.a = rh3.c().h(treVar2);
        }
        hv8 hv8Var3 = treVar2.a;
        if (hv8Var3.c == 2) {
            hv8Var3.e();
            return;
        }
        sre d = yqe.p1 == null ? sre.d() : null;
        hv8 hv8Var4 = treVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = hv8Var4.c;
        if (b != 3) {
            hv8Var4.g = r5;
            hv8Var4.h = z2;
            if (b == 2) {
                hv8Var4.d = r5;
            } else {
                hv8Var4.c = r5;
            }
            hv8Var4.b.d();
        }
        treVar2.a.e();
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
        return new oc1(launchActivity);
    }

    @Override // ev8
    public final boolean F0() {
        return true;
    }

    @Override // ev8
    public final void G(View view) {
        an.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        oc1 oc1Var = (oc1) view;
        oc1Var.f.b();
        oc1Var.a.d.e();
    }

    @Override // ev8
    public final boolean H() {
        return false;
    }

    @Override // ev8
    public final void H0(int i) {
        ic1.b(i, false);
        an.i3(new wbb((byte) 12), 300L);
    }

    @Override // ev8
    public final void I(View view) {
        oc1 oc1Var;
        yqe yqeVar = yqe.p1;
        if (yqeVar == null || (oc1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        oc1Var.getClass();
        oc1Var.r = SystemClock.elapsedRealtime();
        oc1Var.b();
        yqeVar.n1 = this.b.a;
        yqeVar.o1 = true;
        yqeVar.y();
        try {
            ((WindowManager) yqeVar.b.getSystemService("window")).removeView(yqeVar.x0);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // ev8
    public final View J() {
        return null;
    }

    @Override // ev8
    public final boolean L() {
        yqe yqeVar = yqe.p1;
        return yqeVar != null && yqeVar.g0.isAttachedToWindow();
    }

    @Override // ev8
    public final int N() {
        return 0;
    }

    @Override // ev8
    public final int R() {
        int i;
        if (!oc1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        rqd a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // ev8
    public final boolean U() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // ev8
    public final boolean V() {
        return false;
    }

    @Override // ev8
    public final zw8 X() {
        return null;
    }

    public final rqd a() {
        xse xseVar;
        oc1 oc1Var = this.b;
        if (oc1Var != null) {
            wse wseVar = oc1Var.a.d;
            if (wseVar.e > 0) {
                return wseVar;
            }
        }
        yqe yqeVar = yqe.p1;
        if (yqeVar != null && (xseVar = yqeVar.g0) != null) {
            return xseVar.d;
        }
        sre d = sre.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // ev8
    public final boolean a0() {
        return false;
    }

    @Override // ev8
    public final void e0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        yqe yqeVar = yqe.p1;
        if (yqeVar != null) {
            yqeVar.J0 = true;
            yqeVar.g0.d.e();
            yqeVar.h0.d.e();
            yqeVar.f0.e();
            yqeVar.b();
            yqeVar.x0.d();
            yqe.p1 = null;
            d();
        }
        sre.b();
    }

    @Override // ev8
    public final boolean g() {
        return true;
    }

    @Override // ev8
    public final long getDuration() {
        return 0L;
    }

    @Override // ev8
    public final void i0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ic1.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        oc1 oc1Var = (oc1) view;
        this.b = oc1Var;
        oc1Var.b();
        this.c = ic1.c();
        this.d = oc1.a(VoIPService.getSharedInstance());
        d3b d3bVar = this.e;
        an.r(d3bVar);
        an.i3(d3bVar, 500L);
        this.f = false;
        if (yqe.p1 != null || sre.d() == null) {
            return;
        }
        sre d = sre.d();
        xse xseVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, xseVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // ev8
    public final long j() {
        return 0L;
    }

    @Override // ev8
    public final void m(View view) {
        ic1.a = false;
        an.r(this.e);
        this.b = null;
        yqe yqeVar = yqe.p1;
        if (yqeVar != null) {
            try {
                if (yqeVar.x0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) yqeVar.b.getSystemService("window");
                    rqe rqeVar = yqeVar.x0;
                    rqeVar.getClass();
                    windowManager.addView(rqeVar, gte.a());
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
            yqeVar.o1 = false;
            yqeVar.n1 = null;
            yqeVar.y();
            yqeVar.x0.invalidate();
            return;
        }
        if (sre.d() != null) {
            sre d = sre.d();
            mtd mtdVar = d.a;
            try {
                if (mtdVar.getParent() == null) {
                    d.c.addView(mtdVar, d.d);
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // ev8
    public final int p() {
        return 10;
    }

    @Override // ev8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // ev8
    public final int q0() {
        int i;
        if (!oc1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        rqd a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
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
    public final void w0(int i, ArrayList arrayList) {
        ic1.a(i, arrayList, false);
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
    public final void p0() {
    }

    @Override // ev8
    public final void M(iv8 iv8Var) {
    }

    @Override // ev8
    public final void S(float f) {
    }

    @Override // ev8
    public final void c(long j) {
    }

    @Override // ev8
    public final void x0(Canvas canvas, int i, int i2) {
    }
}
