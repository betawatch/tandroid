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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gvc implements an8 {
    public static gvc h;
    public dn8 a;
    public eb1 b;
    public long c;
    public boolean d;
    public final xta e = new xta((Object) this, (byte) 14);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (ouc.m1 == null && fvc.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            gvc gvcVar = h;
            if (gvcVar != null) {
                h = null;
                dn8 dn8Var = gvcVar.a;
                if (dn8Var != null) {
                    gvcVar.a = null;
                    dn8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        gvc gvcVar2 = h;
        if (gvcVar2 == null) {
            gvcVar2 = new gvc();
            h = gvcVar2;
        }
        dn8 dn8Var2 = gvcVar2.a;
        if (dn8Var2 == null || !dn8Var2.f()) {
            gvcVar2.a = bf3.c().k(gvcVar2);
        }
        dn8 dn8Var3 = gvcVar2.a;
        if (dn8Var3.c == 2) {
            dn8Var3.e();
            return;
        }
        fvc d = ouc.m1 == null ? fvc.d() : null;
        dn8 dn8Var4 = gvcVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = dn8Var4.c;
        if (b != 3) {
            dn8Var4.g = r5;
            dn8Var4.h = z2;
            if (b == 2) {
                dn8Var4.d = r5;
            } else {
                dn8Var4.c = r5;
            }
            dn8Var4.b.d();
        }
        gvcVar2.a.e();
    }

    @Override // an8
    public final void A0(View view) {
        eb1 eb1Var;
        ouc oucVar = ouc.m1;
        if (oucVar == null || (eb1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        eb1Var.getClass();
        eb1Var.r = SystemClock.elapsedRealtime();
        eb1Var.b();
        oucVar.k1 = this.b.a;
        oucVar.l1 = true;
        oucVar.y();
        try {
            ((WindowManager) oucVar.b.getSystemService("window")).removeView(oucVar.u0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // an8
    public final boolean C2() {
        return true;
    }

    @Override // an8
    public final void D2(int i) {
        ya1.b(i, false);
        bm.g3(new dxa((byte) 14), 300L);
    }

    @Override // an8
    public final View E0() {
        return null;
    }

    @Override // an8
    public final boolean F() {
        return false;
    }

    @Override // an8
    public final boolean J0() {
        ouc oucVar = ouc.m1;
        return oucVar != null && oucVar.d0.isAttachedToWindow();
    }

    @Override // an8
    public final void K1(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ya1.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        eb1 eb1Var = (eb1) view;
        this.b = eb1Var;
        eb1Var.b();
        this.c = ya1.c();
        this.d = eb1.a(VoIPService.getSharedInstance());
        xta xtaVar = this.e;
        bm.r(xtaVar);
        bm.g3(xtaVar, 500L);
        this.f = false;
        if (ouc.m1 != null || fvc.d() == null) {
            return;
        }
        fvc d = fvc.d();
        iwc iwcVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, iwcVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // an8
    public final int L0() {
        return 0;
    }

    @Override // an8
    public final int R1() {
        int i;
        if (!eb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        hwc a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // an8
    public final boolean S() {
        return true;
    }

    @Override // an8
    public final boolean T(boolean z, float f, x7a x7aVar) {
        return false;
    }

    @Override // an8
    public final boolean U() {
        return false;
    }

    @Override // an8
    public final int U0() {
        int i;
        if (!eb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        hwc a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // an8
    public final float Z1() {
        return 0.0f;
    }

    public final hwc a() {
        iwc iwcVar;
        eb1 eb1Var = this.b;
        if (eb1Var != null) {
            hwc hwcVar = eb1Var.a.d;
            if (hwcVar.e > 0) {
                return hwcVar;
            }
        }
        ouc oucVar = ouc.m1;
        if (oucVar != null && (iwcVar = oucVar.d0) != null) {
            return iwcVar.d;
        }
        fvc d = fvc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // an8
    public final boolean d1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // an8
    public final boolean g1() {
        return false;
    }

    @Override // an8
    public final long getDuration() {
        return 0L;
    }

    @Override // an8
    public final boolean k() {
        return true;
    }

    @Override // an8
    public final uo8 m1() {
        return null;
    }

    @Override // an8
    public final void m2(int i, ArrayList arrayList) {
        ya1.a(i, arrayList, false);
    }

    @Override // an8
    public final long n() {
        return 0L;
    }

    @Override // an8
    public final void o(View view) {
        ya1.a = false;
        bm.r(this.e);
        this.b = null;
        ouc oucVar = ouc.m1;
        if (oucVar != null) {
            try {
                if (oucVar.u0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) oucVar.b.getSystemService("window");
                    huc hucVar = oucVar.u0;
                    hucVar.getClass();
                    windowManager.addView(hucVar, swc.a());
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
            oucVar.l1 = false;
            oucVar.k1 = null;
            oucVar.y();
            oucVar.u0.invalidate();
            return;
        }
        if (fvc.d() != null) {
            fvc d = fvc.d();
            k4b k4bVar = d.a;
            try {
                if (k4bVar.getParent() == null) {
                    d.c.addView(k4bVar, d.d);
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // an8
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override // an8
    public final View r0(LaunchActivity launchActivity) {
        return new eb1(launchActivity);
    }

    @Override // an8
    public final boolean r1() {
        return false;
    }

    @Override // an8
    public final void s0(View view) {
        bm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        eb1 eb1Var = (eb1) view;
        eb1Var.f.b();
        eb1Var.a.d.e();
    }

    @Override // an8
    public final int v() {
        return 10;
    }

    @Override // an8
    public final void v1() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        ouc oucVar = ouc.m1;
        if (oucVar != null) {
            oucVar.G0 = true;
            oucVar.d0.d.e();
            oucVar.e0.d.e();
            oucVar.c0.e();
            oucVar.b();
            oucVar.u0.d();
            ouc.m1 = null;
            b();
        }
        fvc.b();
    }

    @Override // an8
    public final boolean v2() {
        return true;
    }

    @Override // an8
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // an8
    public final void K0(en8 en8Var) {
    }

    @Override // an8
    public final void O1() {
    }

    @Override // an8
    public final void P0() {
    }

    @Override // an8
    public final void W0(float f) {
    }

    @Override // an8
    public final void f() {
    }

    @Override // an8
    public final void g(long j) {
    }

    @Override // an8
    public final void l() {
    }

    @Override // an8
    public final void p2(Canvas canvas, int i, int i2) {
    }
}
