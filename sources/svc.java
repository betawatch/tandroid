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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class svc implements gn8 {
    public static svc h;
    public jn8 a;
    public eb1 b;
    public long c;
    public boolean d;
    public final dua e = new dua((Object) this, (byte) 15);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (avc.m1 == null && rvc.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            svc svcVar = h;
            if (svcVar != null) {
                h = null;
                jn8 jn8Var = svcVar.a;
                if (jn8Var != null) {
                    svcVar.a = null;
                    jn8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        svc svcVar2 = h;
        if (svcVar2 == null) {
            svcVar2 = new svc();
            h = svcVar2;
        }
        jn8 jn8Var2 = svcVar2.a;
        if (jn8Var2 == null || !jn8Var2.f()) {
            svcVar2.a = bf3.c().k(svcVar2);
        }
        jn8 jn8Var3 = svcVar2.a;
        if (jn8Var3.c == 2) {
            jn8Var3.e();
            return;
        }
        rvc d = avc.m1 == null ? rvc.d() : null;
        jn8 jn8Var4 = svcVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = jn8Var4.c;
        if (b != 3) {
            jn8Var4.g = r5;
            jn8Var4.h = z2;
            if (b == 2) {
                jn8Var4.d = r5;
            } else {
                jn8Var4.c = r5;
            }
            jn8Var4.b.d();
        }
        svcVar2.a.e();
    }

    @Override // gn8
    public final void A0(View view) {
        eb1 eb1Var;
        avc avcVar = avc.m1;
        if (avcVar == null || (eb1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        eb1Var.getClass();
        eb1Var.r = SystemClock.elapsedRealtime();
        eb1Var.b();
        avcVar.k1 = this.b.a;
        avcVar.l1 = true;
        avcVar.y();
        try {
            ((WindowManager) avcVar.b.getSystemService("window")).removeView(avcVar.u0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // gn8
    public final boolean C2() {
        return true;
    }

    @Override // gn8
    public final void D2(int i) {
        ya1.b(i, false);
        bm.g3(new jxa((byte) 14), 300L);
    }

    @Override // gn8
    public final View E0() {
        return null;
    }

    @Override // gn8
    public final boolean F() {
        return false;
    }

    @Override // gn8
    public final boolean J0() {
        avc avcVar = avc.m1;
        return avcVar != null && avcVar.d0.isAttachedToWindow();
    }

    @Override // gn8
    public final void K1(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ya1.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        eb1 eb1Var = (eb1) view;
        this.b = eb1Var;
        eb1Var.b();
        this.c = ya1.c();
        this.d = eb1.a(VoIPService.getSharedInstance());
        dua duaVar = this.e;
        bm.r(duaVar);
        bm.g3(duaVar, 500L);
        this.f = false;
        if (avc.m1 != null || rvc.d() == null) {
            return;
        }
        rvc d = rvc.d();
        vwc vwcVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, vwcVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // gn8
    public final int L0() {
        return 0;
    }

    @Override // gn8
    public final int R1() {
        int i;
        if (!eb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        uwc a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // gn8
    public final boolean S() {
        return true;
    }

    @Override // gn8
    public final boolean T(boolean z, float f, d8a d8aVar) {
        return false;
    }

    @Override // gn8
    public final boolean U() {
        return false;
    }

    @Override // gn8
    public final int U0() {
        int i;
        if (!eb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        uwc a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // gn8
    public final float Z1() {
        return 0.0f;
    }

    public final uwc a() {
        vwc vwcVar;
        eb1 eb1Var = this.b;
        if (eb1Var != null) {
            uwc uwcVar = eb1Var.a.d;
            if (uwcVar.e > 0) {
                return uwcVar;
            }
        }
        avc avcVar = avc.m1;
        if (avcVar != null && (vwcVar = avcVar.d0) != null) {
            return vwcVar.d;
        }
        rvc d = rvc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // gn8
    public final boolean d1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // gn8
    public final boolean g1() {
        return false;
    }

    @Override // gn8
    public final long getDuration() {
        return 0L;
    }

    @Override // gn8
    public final boolean k() {
        return true;
    }

    @Override // gn8
    public final ap8 m1() {
        return null;
    }

    @Override // gn8
    public final void m2(int i, ArrayList arrayList) {
        ya1.a(i, arrayList, false);
    }

    @Override // gn8
    public final long n() {
        return 0L;
    }

    @Override // gn8
    public final void o(View view) {
        ya1.a = false;
        bm.r(this.e);
        this.b = null;
        avc avcVar = avc.m1;
        if (avcVar != null) {
            try {
                if (avcVar.u0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) avcVar.b.getSystemService("window");
                    tuc tucVar = avcVar.u0;
                    tucVar.getClass();
                    windowManager.addView(tucVar, fxc.a());
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
            avcVar.l1 = false;
            avcVar.k1 = null;
            avcVar.y();
            avcVar.u0.invalidate();
            return;
        }
        if (rvc.d() != null) {
            rvc d = rvc.d();
            q4b q4bVar = d.a;
            try {
                if (q4bVar.getParent() == null) {
                    d.c.addView(q4bVar, d.d);
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // gn8
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override // gn8
    public final View r0(LaunchActivity launchActivity) {
        return new eb1(launchActivity);
    }

    @Override // gn8
    public final boolean r1() {
        return false;
    }

    @Override // gn8
    public final void s0(View view) {
        bm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        eb1 eb1Var = (eb1) view;
        eb1Var.f.b();
        eb1Var.a.d.e();
    }

    @Override // gn8
    public final int v() {
        return 10;
    }

    @Override // gn8
    public final void v1() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        avc avcVar = avc.m1;
        if (avcVar != null) {
            avcVar.G0 = true;
            avcVar.d0.d.e();
            avcVar.e0.d.e();
            avcVar.c0.e();
            avcVar.b();
            avcVar.u0.d();
            avc.m1 = null;
            b();
        }
        rvc.b();
    }

    @Override // gn8
    public final boolean v2() {
        return true;
    }

    @Override // gn8
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // gn8
    public final void K0(kn8 kn8Var) {
    }

    @Override // gn8
    public final void O1() {
    }

    @Override // gn8
    public final void P0() {
    }

    @Override // gn8
    public final void W0(float f) {
    }

    @Override // gn8
    public final void f() {
    }

    @Override // gn8
    public final void g(long j) {
    }

    @Override // gn8
    public final void l() {
    }

    @Override // gn8
    public final void p2(Canvas canvas, int i, int i2) {
    }
}
