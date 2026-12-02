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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class nqc implements yi8 {
    public static nqc h;
    public cj8 a;
    public ea1 b;
    public long c;
    public boolean d;
    public final apa e = new apa((Object) this, (byte) 16);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (vpc.m1 == null && mqc.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            nqc nqcVar = h;
            if (nqcVar != null) {
                h = null;
                cj8 cj8Var = nqcVar.a;
                if (cj8Var != null) {
                    nqcVar.a = null;
                    cj8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        nqc nqcVar2 = h;
        if (nqcVar2 == null) {
            nqcVar2 = new nqc();
            h = nqcVar2;
        }
        cj8 cj8Var2 = nqcVar2.a;
        if (cj8Var2 == null || !cj8Var2.f()) {
            nqcVar2.a = ld3.b().h(nqcVar2);
        }
        cj8 cj8Var3 = nqcVar2.a;
        if (cj8Var3.c == 2) {
            cj8Var3.e();
            return;
        }
        mqc d = vpc.m1 == null ? mqc.d() : null;
        cj8 cj8Var4 = nqcVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = cj8Var4.c;
        if (b != 3) {
            cj8Var4.g = r5;
            cj8Var4.h = z2;
            if (b == 2) {
                cj8Var4.d = r5;
            } else {
                cj8Var4.c = r5;
            }
            cj8Var4.b.d();
        }
        nqcVar2.a.e();
    }

    @Override // yi8
    public final boolean B() {
        return true;
    }

    @Override // yi8
    public final boolean B0() {
        return true;
    }

    @Override // yi8
    public final boolean C(boolean z, float f, x3a x3aVar) {
        return false;
    }

    @Override // yi8
    public final boolean D() {
        return false;
    }

    @Override // yi8
    public final void D0(int i) {
        y91.b(i, false);
        gl.e3(new oxa((byte) 12), 300L);
    }

    @Override // yi8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // yi8
    public final View F(LaunchActivity launchActivity) {
        return new ea1(launchActivity);
    }

    @Override // yi8
    public final void G(View view) {
        gl.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        ea1 ea1Var = (ea1) view;
        ea1Var.f.b();
        ea1Var.a.d.e();
    }

    @Override // yi8
    public final void K(View view) {
        ea1 ea1Var;
        vpc vpcVar = vpc.m1;
        if (vpcVar == null || (ea1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        ea1Var.getClass();
        ea1Var.r = SystemClock.elapsedRealtime();
        ea1Var.b();
        vpcVar.k1 = this.b.a;
        vpcVar.l1 = true;
        vpcVar.y();
        try {
            ((WindowManager) vpcVar.b.getSystemService("window")).removeView(vpcVar.u0);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // yi8
    public final View L() {
        return null;
    }

    @Override // yi8
    public final boolean M() {
        vpc vpcVar = vpc.m1;
        return vpcVar != null && vpcVar.d0.isAttachedToWindow();
    }

    @Override // yi8
    public final int O() {
        return 0;
    }

    @Override // yi8
    public final int R() {
        int i;
        if (!ea1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        orc a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // yi8
    public final boolean T() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // yi8
    public final boolean U() {
        return false;
    }

    @Override // yi8
    public final tk8 Y() {
        return null;
    }

    public final orc a() {
        prc prcVar;
        ea1 ea1Var = this.b;
        if (ea1Var != null) {
            orc orcVar = ea1Var.a.d;
            if (orcVar.e > 0) {
                return orcVar;
            }
        }
        vpc vpcVar = vpc.m1;
        if (vpcVar != null && (prcVar = vpcVar.d0) != null) {
            return prcVar.d;
        }
        mqc d = mqc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // yi8
    public final boolean b0() {
        return false;
    }

    @Override // yi8
    public final void d0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        vpc vpcVar = vpc.m1;
        if (vpcVar != null) {
            vpcVar.G0 = true;
            vpcVar.d0.d.e();
            vpcVar.e0.d.e();
            vpcVar.c0.e();
            vpcVar.b();
            vpcVar.u0.d();
            vpc.m1 = null;
            c();
        }
        mqc.b();
    }

    @Override // yi8
    public final boolean g() {
        return true;
    }

    @Override // yi8
    public final void g0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        y91.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        ea1 ea1Var = (ea1) view;
        this.b = ea1Var;
        ea1Var.b();
        this.c = y91.c();
        this.d = ea1.a(VoIPService.getSharedInstance());
        apa apaVar = this.e;
        gl.r(apaVar);
        gl.e3(apaVar, 500L);
        this.f = false;
        if (vpc.m1 != null || mqc.d() == null) {
            return;
        }
        mqc d = mqc.d();
        prc prcVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, prcVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // yi8
    public final long getDuration() {
        return 0L;
    }

    @Override // yi8
    public final long k() {
        return 0L;
    }

    @Override // yi8
    public final void l(View view) {
        y91.a = false;
        gl.r(this.e);
        this.b = null;
        vpc vpcVar = vpc.m1;
        if (vpcVar != null) {
            try {
                if (vpcVar.u0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) vpcVar.b.getSystemService("window");
                    opc opcVar = vpcVar.u0;
                    opcVar.getClass();
                    windowManager.addView(opcVar, yrc.a());
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
            vpcVar.l1 = false;
            vpcVar.k1 = null;
            vpcVar.y();
            vpcVar.u0.invalidate();
            return;
        }
        if (mqc.d() != null) {
            mqc d = mqc.d();
            xub xubVar = d.a;
            try {
                if (xubVar.getParent() == null) {
                    d.c.addView(xubVar, d.d);
                }
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // yi8
    public final int n0() {
        int i;
        if (!ea1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        orc a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // yi8
    public final float o0() {
        return 0.0f;
    }

    @Override // yi8
    public final int p() {
        return 10;
    }

    @Override // yi8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // yi8
    public final void t0(int i, ArrayList arrayList) {
        y91.a(i, arrayList, false);
    }

    @Override // yi8
    public final boolean u() {
        return false;
    }

    @Override // yi8
    public final boolean y0() {
        return true;
    }

    @Override // yi8
    public final void Q() {
    }

    @Override // yi8
    public final void b() {
    }

    @Override // yi8
    public final void j() {
    }

    @Override // yi8
    public final void m0() {
    }

    @Override // yi8
    public final void N(dj8 dj8Var) {
    }

    @Override // yi8
    public final void S(float f) {
    }

    @Override // yi8
    public final void d(long j) {
    }

    @Override // yi8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
