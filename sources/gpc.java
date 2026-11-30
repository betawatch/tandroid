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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gpc implements th8 {
    public static gpc h;
    public wh8 a;
    public s91 b;
    public long c;
    public boolean d;
    public final mqa e = new mqa(this, (byte) 14);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (noc.m1 == null && fpc.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            gpc gpcVar = h;
            if (gpcVar != null) {
                h = null;
                wh8 wh8Var = gpcVar.a;
                if (wh8Var != null) {
                    gpcVar.a = null;
                    wh8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        gpc gpcVar2 = h;
        if (gpcVar2 == null) {
            gpcVar2 = new gpc();
            h = gpcVar2;
        }
        wh8 wh8Var2 = gpcVar2.a;
        if (wh8Var2 == null || !wh8Var2.f()) {
            gpcVar2.a = rc3.b().k(gpcVar2);
        }
        wh8 wh8Var3 = gpcVar2.a;
        if (wh8Var3.c == 2) {
            wh8Var3.e();
            return;
        }
        fpc d = noc.m1 == null ? fpc.d() : null;
        wh8 wh8Var4 = gpcVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = wh8Var4.c;
        if (b != 3) {
            wh8Var4.g = r5;
            wh8Var4.h = z2;
            if (b == 2) {
                wh8Var4.d = r5;
            } else {
                wh8Var4.c = r5;
            }
            wh8Var4.b.d();
        }
        gpcVar2.a.e();
    }

    @Override // th8
    public final void B0(int i) {
        m91.b(i, false);
        hl.e3(new jwa((byte) 12), 300L);
    }

    @Override // th8
    public final boolean D() {
        return true;
    }

    @Override // th8
    public final boolean F(boolean z, float f, u2a u2aVar) {
        return false;
    }

    @Override // th8
    public final boolean G() {
        return false;
    }

    @Override // th8
    public final void I(Rect rect) {
        rect.setEmpty();
    }

    @Override // th8
    public final View J(LaunchActivity launchActivity) {
        return new s91(launchActivity);
    }

    @Override // th8
    public final void K(View view) {
        hl.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        s91 s91Var = (s91) view;
        s91Var.f.b();
        s91Var.a.d.e();
    }

    @Override // th8
    public final void M(View view) {
        s91 s91Var;
        noc nocVar = noc.m1;
        if (nocVar == null || (s91Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        s91Var.getClass();
        s91Var.r = SystemClock.elapsedRealtime();
        s91Var.b();
        nocVar.k1 = this.b.a;
        nocVar.l1 = true;
        nocVar.y();
        try {
            ((WindowManager) nocVar.b.getSystemService("window")).removeView(nocVar.u0);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // th8
    public final View O() {
        return null;
    }

    @Override // th8
    public final boolean P() {
        noc nocVar = noc.m1;
        return nocVar != null && nocVar.d0.isAttachedToWindow();
    }

    @Override // th8
    public final int R() {
        return 0;
    }

    @Override // th8
    public final int T() {
        int i;
        if (!s91.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        jqc a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // th8
    public final boolean W() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // th8
    public final boolean X() {
        return false;
    }

    @Override // th8
    public final nj8 Z() {
        return null;
    }

    public final jqc a() {
        kqc kqcVar;
        s91 s91Var = this.b;
        if (s91Var != null) {
            jqc jqcVar = s91Var.a.d;
            if (jqcVar.e > 0) {
                return jqcVar;
            }
        }
        noc nocVar = noc.m1;
        if (nocVar != null && (kqcVar = nocVar.d0) != null) {
            return kqcVar.d;
        }
        fpc d = fpc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // th8
    public final boolean b0() {
        return false;
    }

    @Override // th8
    public final void e0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        noc nocVar = noc.m1;
        if (nocVar != null) {
            nocVar.G0 = true;
            nocVar.d0.d.e();
            nocVar.e0.d.e();
            nocVar.c0.e();
            nocVar.b();
            nocVar.u0.d();
            noc.m1 = null;
            c();
        }
        fpc.b();
    }

    @Override // th8
    public final long getDuration() {
        return 0L;
    }

    @Override // th8
    public final boolean i() {
        return true;
    }

    @Override // th8
    public final long k() {
        return 0L;
    }

    @Override // th8
    public final void l(View view) {
        m91.a = false;
        hl.r(this.e);
        this.b = null;
        noc nocVar = noc.m1;
        if (nocVar != null) {
            try {
                if (nocVar.u0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) nocVar.b.getSystemService("window");
                    goc gocVar = nocVar.u0;
                    gocVar.getClass();
                    windowManager.addView(gocVar, tqc.a());
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
            nocVar.l1 = false;
            nocVar.k1 = null;
            nocVar.y();
            nocVar.u0.invalidate();
            return;
        }
        if (fpc.d() != null) {
            fpc d = fpc.d();
            qtb qtbVar = d.a;
            try {
                if (qtbVar.getParent() == null) {
                    d.c.addView(qtbVar, d.d);
                }
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // th8
    public final void m0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        m91.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        s91 s91Var = (s91) view;
        this.b = s91Var;
        s91Var.b();
        this.c = m91.c();
        this.d = s91.a(VoIPService.getSharedInstance());
        mqa mqaVar = this.e;
        hl.r(mqaVar);
        hl.e3(mqaVar, 500L);
        this.f = false;
        if (noc.m1 != null || fpc.d() == null) {
            return;
        }
        fpc d = fpc.d();
        kqc kqcVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, kqcVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // th8
    public final int o0() {
        int i;
        if (!s91.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        jqc a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // th8
    public final float p0() {
        return 0.0f;
    }

    @Override // th8
    public final int q() {
        return 10;
    }

    @Override // th8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // th8
    public final void r0(int i, ArrayList arrayList) {
        m91.a(i, arrayList, false);
    }

    @Override // th8
    public final boolean v() {
        return false;
    }

    @Override // th8
    public final boolean y0() {
        return true;
    }

    @Override // th8
    public final boolean z0() {
        return true;
    }

    @Override // th8
    public final void Q(xh8 xh8Var) {
    }

    @Override // th8
    public final void S() {
    }

    @Override // th8
    public final void U(float f) {
    }

    @Override // th8
    public final void b() {
    }

    @Override // th8
    public final void g(long j) {
    }

    @Override // th8
    public final void j() {
    }

    @Override // th8
    public final void n0() {
    }

    @Override // th8
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
