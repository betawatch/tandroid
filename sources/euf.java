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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class euf implements sj8 {
    public static euf h;
    public vj8 a;
    public sa1 b;
    public long c;
    public boolean d;
    public final o6a e = new o6a(this, 21);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (mtf.p1 == null && duf.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            euf eufVar = h;
            if (eufVar != null) {
                h = null;
                vj8 vj8Var = eufVar.a;
                if (vj8Var != null) {
                    eufVar.a = null;
                    vj8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        euf eufVar2 = h;
        if (eufVar2 == null) {
            eufVar2 = new euf();
            h = eufVar2;
        }
        vj8 vj8Var2 = eufVar2.a;
        if (vj8Var2 == null || !vj8Var2.f()) {
            eufVar2.a = gd3.c().h(eufVar2);
        }
        vj8 vj8Var3 = eufVar2.a;
        if (vj8Var3.c == 2) {
            vj8Var3.e();
            return;
        }
        duf d = mtf.p1 == null ? duf.d() : null;
        vj8 vj8Var4 = eufVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = vj8Var4.c;
        if (b != 3) {
            vj8Var4.g = r5;
            vj8Var4.h = z2;
            if (b == 2) {
                vj8Var4.d = r5;
            } else {
                vj8Var4.c = r5;
            }
            vj8Var4.b.d();
        }
        eufVar2.a.e();
    }

    @Override // sj8
    public final boolean B(boolean z, float f, d3a d3aVar) {
        return false;
    }

    @Override // sj8
    public final boolean D() {
        return false;
    }

    @Override // sj8
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override // sj8
    public final View J(LaunchActivity launchActivity) {
        return new sa1(launchActivity);
    }

    @Override // sj8
    public final void K(View view) {
        pm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        sa1 sa1Var = (sa1) view;
        sa1Var.f.b();
        sa1Var.a.d.e();
    }

    @Override // sj8
    public final boolean M() {
        return false;
    }

    @Override // sj8
    public final void N(View view) {
        sa1 sa1Var;
        mtf mtfVar = mtf.p1;
        if (mtfVar == null || (sa1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        sa1Var.getClass();
        sa1Var.r = SystemClock.elapsedRealtime();
        sa1Var.b();
        mtfVar.n1 = this.b.a;
        mtfVar.o1 = true;
        mtfVar.y();
        try {
            ((WindowManager) mtfVar.b.getSystemService("window")).removeView(mtfVar.x0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // sj8
    public final View O() {
        return null;
    }

    @Override // sj8
    public final boolean P() {
        mtf mtfVar = mtf.p1;
        return mtfVar != null && mtfVar.g0.isAttachedToWindow();
    }

    @Override // sj8
    public final int S() {
        return 0;
    }

    @Override // sj8
    public final int X() {
        int i;
        if (!sa1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        due a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // sj8
    public final boolean Z() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    public final due a() {
        hvf hvfVar;
        sa1 sa1Var = this.b;
        if (sa1Var != null) {
            gvf gvfVar = sa1Var.a.d;
            if (gvfVar.e > 0) {
                return gvfVar;
            }
        }
        mtf mtfVar = mtf.p1;
        if (mtfVar != null && (hvfVar = mtfVar.g0) != null) {
            return hvfVar.d;
        }
        duf d = duf.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // sj8
    public final boolean c0() {
        return false;
    }

    @Override // sj8
    public final nl8 d0() {
        return null;
    }

    @Override // sj8
    public final boolean e0() {
        return false;
    }

    @Override // sj8
    public final void f0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        mtf mtfVar = mtf.p1;
        if (mtfVar != null) {
            mtfVar.J0 = true;
            mtfVar.g0.d.e();
            mtfVar.h0.d.e();
            mtfVar.f0.e();
            mtfVar.b();
            mtfVar.x0.d();
            mtf.p1 = null;
            b();
        }
        duf.b();
    }

    @Override // sj8
    public final boolean g() {
        return true;
    }

    @Override // sj8
    public final long getDuration() {
        return 0L;
    }

    @Override // sj8
    public final void i0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        q5h.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        sa1 sa1Var = (sa1) view;
        this.b = sa1Var;
        sa1Var.b();
        this.c = q5h.c();
        this.d = sa1.a(VoIPService.getSharedInstance());
        o6a o6aVar = this.e;
        pm.r(o6aVar);
        pm.i3(o6aVar, 500L);
        this.f = false;
        if (mtf.p1 != null || duf.d() == null) {
            return;
        }
        duf d = duf.d();
        hvf hvfVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, hvfVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // sj8
    public final long k() {
        return 0L;
    }

    @Override // sj8
    public final void l(View view) {
        q5h.a = false;
        pm.r(this.e);
        this.b = null;
        mtf mtfVar = mtf.p1;
        if (mtfVar != null) {
            try {
                if (mtfVar.x0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) mtfVar.b.getSystemService("window");
                    htf htfVar = mtfVar.x0;
                    htfVar.getClass();
                    windowManager.addView(htfVar, qvf.a());
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            mtfVar.o1 = false;
            mtfVar.n1 = null;
            mtfVar.y();
            mtfVar.x0.invalidate();
            return;
        }
        if (duf.d() != null) {
            duf d = duf.d();
            c4a c4aVar = d.a;
            try {
                if (c4aVar.getParent() == null) {
                    d.c.addView(c4aVar, d.d);
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // sj8
    public final int m() {
        return 10;
    }

    @Override // sj8
    public final int m0() {
        int i;
        if (!sa1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        due a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // sj8
    public final ts9 p0() {
        return null;
    }

    @Override // sj8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // sj8
    public final float q0() {
        return 0.0f;
    }

    @Override // sj8
    public final void r0(int i, ArrayList arrayList) {
        q5h.a(i, arrayList, false);
    }

    @Override // sj8
    public final boolean t() {
        return false;
    }

    @Override // sj8
    public final boolean u0() {
        return false;
    }

    @Override // sj8
    public final boolean w0() {
        return true;
    }

    @Override // sj8
    public final boolean x() {
        return true;
    }

    @Override // sj8
    public final boolean y0() {
        return true;
    }

    @Override // sj8
    public final void z0(int i) {
        q5h.b(i, false);
        pm.i3(new doa((byte) 16), 300L);
    }

    @Override // sj8
    public final void U() {
    }

    @Override // sj8
    public final void e() {
    }

    @Override // sj8
    public final void i() {
    }

    @Override // sj8
    public final void k0() {
    }

    @Override // sj8
    public final void R(wj8 wj8Var) {
    }

    @Override // sj8
    public final void Y(float f) {
    }

    @Override // sj8
    public final void f(long j) {
    }

    @Override // sj8
    public final void t0(Canvas canvas, int i, int i2) {
    }
}
