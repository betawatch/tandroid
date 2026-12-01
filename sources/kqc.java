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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kqc implements xi8 {
    public static kqc h;
    public aj8 a;
    public ea1 b;
    public long c;
    public boolean d;
    public final zoa e = new zoa(this, (byte) 16);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (spc.m1 == null && jqc.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            kqc kqcVar = h;
            if (kqcVar != null) {
                h = null;
                aj8 aj8Var = kqcVar.a;
                if (aj8Var != null) {
                    kqcVar.a = null;
                    aj8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        kqc kqcVar2 = h;
        if (kqcVar2 == null) {
            kqcVar2 = new kqc();
            h = kqcVar2;
        }
        aj8 aj8Var2 = kqcVar2.a;
        if (aj8Var2 == null || !aj8Var2.f()) {
            kqcVar2.a = ld3.b().h(kqcVar2);
        }
        aj8 aj8Var3 = kqcVar2.a;
        if (aj8Var3.c == 2) {
            aj8Var3.e();
            return;
        }
        jqc d = spc.m1 == null ? jqc.d() : null;
        aj8 aj8Var4 = kqcVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = aj8Var4.c;
        if (b != 3) {
            aj8Var4.g = r5;
            aj8Var4.h = z2;
            if (b == 2) {
                aj8Var4.d = r5;
            } else {
                aj8Var4.c = r5;
            }
            aj8Var4.b.d();
        }
        kqcVar2.a.e();
    }

    @Override // xi8
    public final boolean B() {
        return true;
    }

    @Override // xi8
    public final boolean B0() {
        return true;
    }

    @Override // xi8
    public final boolean C(boolean z, float f, w3a w3aVar) {
        return false;
    }

    @Override // xi8
    public final boolean D() {
        return false;
    }

    @Override // xi8
    public final void D0(int i) {
        y91.b(i, false);
        gl.e3(new nxa((byte) 12), 300L);
    }

    @Override // xi8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // xi8
    public final View F(LaunchActivity launchActivity) {
        return new ea1(launchActivity);
    }

    @Override // xi8
    public final void G(View view) {
        gl.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        ea1 ea1Var = (ea1) view;
        ea1Var.f.b();
        ea1Var.a.d.e();
    }

    @Override // xi8
    public final void K(View view) {
        ea1 ea1Var;
        spc spcVar = spc.m1;
        if (spcVar == null || (ea1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        ea1Var.getClass();
        ea1Var.r = SystemClock.elapsedRealtime();
        ea1Var.b();
        spcVar.k1 = this.b.a;
        spcVar.l1 = true;
        spcVar.y();
        try {
            ((WindowManager) spcVar.b.getSystemService("window")).removeView(spcVar.u0);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // xi8
    public final View L() {
        return null;
    }

    @Override // xi8
    public final boolean M() {
        spc spcVar = spc.m1;
        return spcVar != null && spcVar.d0.isAttachedToWindow();
    }

    @Override // xi8
    public final int O() {
        return 0;
    }

    @Override // xi8
    public final int R() {
        int i;
        if (!ea1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        mrc a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // xi8
    public final boolean T() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // xi8
    public final boolean U() {
        return false;
    }

    @Override // xi8
    public final rk8 Y() {
        return null;
    }

    public final mrc a() {
        nrc nrcVar;
        ea1 ea1Var = this.b;
        if (ea1Var != null) {
            mrc mrcVar = ea1Var.a.d;
            if (mrcVar.e > 0) {
                return mrcVar;
            }
        }
        spc spcVar = spc.m1;
        if (spcVar != null && (nrcVar = spcVar.d0) != null) {
            return nrcVar.d;
        }
        jqc d = jqc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // xi8
    public final boolean b0() {
        return false;
    }

    @Override // xi8
    public final void d0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        spc spcVar = spc.m1;
        if (spcVar != null) {
            spcVar.G0 = true;
            spcVar.d0.d.e();
            spcVar.e0.d.e();
            spcVar.c0.e();
            spcVar.b();
            spcVar.u0.d();
            spc.m1 = null;
            c();
        }
        jqc.b();
    }

    @Override // xi8
    public final boolean g() {
        return true;
    }

    @Override // xi8
    public final void g0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        y91.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        ea1 ea1Var = (ea1) view;
        this.b = ea1Var;
        ea1Var.b();
        this.c = y91.c();
        this.d = ea1.a(VoIPService.getSharedInstance());
        zoa zoaVar = this.e;
        gl.r(zoaVar);
        gl.e3(zoaVar, 500L);
        this.f = false;
        if (spc.m1 != null || jqc.d() == null) {
            return;
        }
        jqc d = jqc.d();
        nrc nrcVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, nrcVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // xi8
    public final long getDuration() {
        return 0L;
    }

    @Override // xi8
    public final long k() {
        return 0L;
    }

    @Override // xi8
    public final void l(View view) {
        y91.a = false;
        gl.r(this.e);
        this.b = null;
        spc spcVar = spc.m1;
        if (spcVar != null) {
            try {
                if (spcVar.u0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) spcVar.b.getSystemService("window");
                    lpc lpcVar = spcVar.u0;
                    lpcVar.getClass();
                    windowManager.addView(lpcVar, wrc.a());
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
            spcVar.l1 = false;
            spcVar.k1 = null;
            spcVar.y();
            spcVar.u0.invalidate();
            return;
        }
        if (jqc.d() != null) {
            jqc d = jqc.d();
            vub vubVar = d.a;
            try {
                if (vubVar.getParent() == null) {
                    d.c.addView(vubVar, d.d);
                }
            } catch (Exception e2) {
                ae4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // xi8
    public final int n0() {
        int i;
        if (!ea1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        mrc a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // xi8
    public final float o0() {
        return 0.0f;
    }

    @Override // xi8
    public final int p() {
        return 10;
    }

    @Override // xi8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // xi8
    public final void t0(int i, ArrayList arrayList) {
        y91.a(i, arrayList, false);
    }

    @Override // xi8
    public final boolean u() {
        return false;
    }

    @Override // xi8
    public final boolean y0() {
        return true;
    }

    @Override // xi8
    public final void N(bj8 bj8Var) {
    }

    @Override // xi8
    public final void Q() {
    }

    @Override // xi8
    public final void S(float f) {
    }

    @Override // xi8
    public final void b() {
    }

    @Override // xi8
    public final void d(long j) {
    }

    @Override // xi8
    public final void j() {
    }

    @Override // xi8
    public final void m0() {
    }

    @Override // xi8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
