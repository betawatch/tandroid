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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ovc implements dn8 {
    public static ovc h;
    public gn8 a;
    public eb1 b;
    public long c;
    public boolean d;
    public final aua e = new aua((Object) this, (byte) 15);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (wuc.m1 == null && nvc.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            ovc ovcVar = h;
            if (ovcVar != null) {
                h = null;
                gn8 gn8Var = ovcVar.a;
                if (gn8Var != null) {
                    ovcVar.a = null;
                    gn8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        ovc ovcVar2 = h;
        if (ovcVar2 == null) {
            ovcVar2 = new ovc();
            h = ovcVar2;
        }
        gn8 gn8Var2 = ovcVar2.a;
        if (gn8Var2 == null || !gn8Var2.f()) {
            ovcVar2.a = bf3.c().k(ovcVar2);
        }
        gn8 gn8Var3 = ovcVar2.a;
        if (gn8Var3.c == 2) {
            gn8Var3.e();
            return;
        }
        nvc d = wuc.m1 == null ? nvc.d() : null;
        gn8 gn8Var4 = ovcVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = gn8Var4.c;
        if (b != 3) {
            gn8Var4.g = r5;
            gn8Var4.h = z2;
            if (b == 2) {
                gn8Var4.d = r5;
            } else {
                gn8Var4.c = r5;
            }
            gn8Var4.b.d();
        }
        ovcVar2.a.e();
    }

    @Override // dn8
    public final void A0(View view) {
        eb1 eb1Var;
        wuc wucVar = wuc.m1;
        if (wucVar == null || (eb1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        eb1Var.getClass();
        eb1Var.r = SystemClock.elapsedRealtime();
        eb1Var.b();
        wucVar.k1 = this.b.a;
        wucVar.l1 = true;
        wucVar.y();
        try {
            ((WindowManager) wucVar.b.getSystemService("window")).removeView(wucVar.u0);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // dn8
    public final boolean C2() {
        return true;
    }

    @Override // dn8
    public final void D2(int i) {
        ya1.b(i, false);
        bm.g3(new gxa((byte) 14), 300L);
    }

    @Override // dn8
    public final View E0() {
        return null;
    }

    @Override // dn8
    public final boolean F() {
        return false;
    }

    @Override // dn8
    public final boolean J0() {
        wuc wucVar = wuc.m1;
        return wucVar != null && wucVar.d0.isAttachedToWindow();
    }

    @Override // dn8
    public final void K1(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ya1.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        eb1 eb1Var = (eb1) view;
        this.b = eb1Var;
        eb1Var.b();
        this.c = ya1.c();
        this.d = eb1.a(VoIPService.getSharedInstance());
        aua auaVar = this.e;
        bm.r(auaVar);
        bm.g3(auaVar, 500L);
        this.f = false;
        if (wuc.m1 != null || nvc.d() == null) {
            return;
        }
        nvc d = nvc.d();
        qwc qwcVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, qwcVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // dn8
    public final int L0() {
        return 0;
    }

    @Override // dn8
    public final int R1() {
        int i;
        if (!eb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        pwc a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // dn8
    public final boolean S() {
        return true;
    }

    @Override // dn8
    public final boolean T(boolean z, float f, a8a a8aVar) {
        return false;
    }

    @Override // dn8
    public final boolean U() {
        return false;
    }

    @Override // dn8
    public final int U0() {
        int i;
        if (!eb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        pwc a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // dn8
    public final float Z1() {
        return 0.0f;
    }

    public final pwc a() {
        qwc qwcVar;
        eb1 eb1Var = this.b;
        if (eb1Var != null) {
            pwc pwcVar = eb1Var.a.d;
            if (pwcVar.e > 0) {
                return pwcVar;
            }
        }
        wuc wucVar = wuc.m1;
        if (wucVar != null && (qwcVar = wucVar.d0) != null) {
            return qwcVar.d;
        }
        nvc d = nvc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // dn8
    public final boolean d1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // dn8
    public final boolean g1() {
        return false;
    }

    @Override // dn8
    public final long getDuration() {
        return 0L;
    }

    @Override // dn8
    public final boolean k() {
        return true;
    }

    @Override // dn8
    public final xo8 m1() {
        return null;
    }

    @Override // dn8
    public final void m2(int i, ArrayList arrayList) {
        ya1.a(i, arrayList, false);
    }

    @Override // dn8
    public final long n() {
        return 0L;
    }

    @Override // dn8
    public final void o(View view) {
        ya1.a = false;
        bm.r(this.e);
        this.b = null;
        wuc wucVar = wuc.m1;
        if (wucVar != null) {
            try {
                if (wucVar.u0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) wucVar.b.getSystemService("window");
                    puc pucVar = wucVar.u0;
                    pucVar.getClass();
                    windowManager.addView(pucVar, axc.a());
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
            wucVar.l1 = false;
            wucVar.k1 = null;
            wucVar.y();
            wucVar.u0.invalidate();
            return;
        }
        if (nvc.d() != null) {
            nvc d = nvc.d();
            n4b n4bVar = d.a;
            try {
                if (n4bVar.getParent() == null) {
                    d.c.addView(n4bVar, d.d);
                }
            } catch (Exception e2) {
                bg4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // dn8
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override // dn8
    public final View r0(LaunchActivity launchActivity) {
        return new eb1(launchActivity);
    }

    @Override // dn8
    public final boolean r1() {
        return false;
    }

    @Override // dn8
    public final void s0(View view) {
        bm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        eb1 eb1Var = (eb1) view;
        eb1Var.f.b();
        eb1Var.a.d.e();
    }

    @Override // dn8
    public final int v() {
        return 10;
    }

    @Override // dn8
    public final void v1() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        wuc wucVar = wuc.m1;
        if (wucVar != null) {
            wucVar.G0 = true;
            wucVar.d0.d.e();
            wucVar.e0.d.e();
            wucVar.c0.e();
            wucVar.b();
            wucVar.u0.d();
            wuc.m1 = null;
            b();
        }
        nvc.b();
    }

    @Override // dn8
    public final boolean v2() {
        return true;
    }

    @Override // dn8
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // dn8
    public final void K0(hn8 hn8Var) {
    }

    @Override // dn8
    public final void O1() {
    }

    @Override // dn8
    public final void P0() {
    }

    @Override // dn8
    public final void W0(float f) {
    }

    @Override // dn8
    public final void f() {
    }

    @Override // dn8
    public final void g(long j) {
    }

    @Override // dn8
    public final void l() {
    }

    @Override // dn8
    public final void p2(Canvas canvas, int i, int i2) {
    }
}
