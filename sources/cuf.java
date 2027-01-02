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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cuf implements yg8 {
    public static cuf h;
    public bh8 a;
    public ma1 b;
    public long c;
    public boolean d;
    public final wq9 e = new wq9(this, 25);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (ktf.p1 == null && buf.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            cuf cufVar = h;
            if (cufVar != null) {
                h = null;
                bh8 bh8Var = cufVar.a;
                if (bh8Var != null) {
                    cufVar.a = null;
                    bh8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        cuf cufVar2 = h;
        if (cufVar2 == null) {
            cufVar2 = new cuf();
            h = cufVar2;
        }
        bh8 bh8Var2 = cufVar2.a;
        if (bh8Var2 == null || !bh8Var2.f()) {
            cufVar2.a = cc3.b().i(cufVar2);
        }
        bh8 bh8Var3 = cufVar2.a;
        if (bh8Var3.c == 2) {
            bh8Var3.e();
            return;
        }
        buf d = ktf.p1 == null ? buf.d() : null;
        bh8 bh8Var4 = cufVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = bh8Var4.c;
        if (b != 3) {
            bh8Var4.g = r5;
            bh8Var4.h = z2;
            if (b == 2) {
                bh8Var4.d = r5;
            } else {
                bh8Var4.c = r5;
            }
            bh8Var4.b.c();
        }
        cufVar2.a.e();
    }

    @Override // yg8
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    @Override // yg8
    public final View D(LaunchActivity launchActivity) {
        return new ma1(launchActivity);
    }

    @Override // yg8
    public final void E(View view) {
        pm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        ma1 ma1Var = (ma1) view;
        ma1Var.f.b();
        ma1Var.a.d.e();
    }

    @Override // yg8
    public final boolean F() {
        return false;
    }

    @Override // yg8
    public final void G(View view) {
        ma1 ma1Var;
        ktf ktfVar = ktf.p1;
        if (ktfVar == null || (ma1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        ma1Var.getClass();
        ma1Var.r = SystemClock.elapsedRealtime();
        ma1Var.b();
        ktfVar.n1 = this.b.a;
        ktfVar.o1 = true;
        ktfVar.y();
        try {
            ((WindowManager) ktfVar.b.getSystemService("window")).removeView(ktfVar.x0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // yg8
    public final View H() {
        return null;
    }

    @Override // yg8
    public final boolean K() {
        ktf ktfVar = ktf.p1;
        return ktfVar != null && ktfVar.g0.isAttachedToWindow();
    }

    @Override // yg8
    public final int M() {
        return 0;
    }

    @Override // yg8
    public final int Q() {
        int i;
        if (!ma1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        hue a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // yg8
    public final boolean S() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // yg8
    public final boolean T() {
        return false;
    }

    @Override // yg8
    public final ti8 V() {
        return null;
    }

    @Override // yg8
    public final boolean W() {
        return false;
    }

    @Override // yg8
    public final void X() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        ktf ktfVar = ktf.p1;
        if (ktfVar != null) {
            ktfVar.J0 = true;
            ktfVar.g0.d.e();
            ktfVar.h0.d.e();
            ktfVar.f0.e();
            ktfVar.b();
            ktfVar.x0.d();
            ktf.p1 = null;
            c();
        }
        buf.b();
    }

    public final hue a() {
        fvf fvfVar;
        ma1 ma1Var = this.b;
        if (ma1Var != null) {
            evf evfVar = ma1Var.a.d;
            if (evfVar.e > 0) {
                return evfVar;
            }
        }
        ktf ktfVar = ktf.p1;
        if (ktfVar != null && (fvfVar = ktfVar.g0) != null) {
            return fvfVar.d;
        }
        buf d = buf.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // yg8
    public final void a0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        n5h.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        ma1 ma1Var = (ma1) view;
        this.b = ma1Var;
        ma1Var.b();
        this.c = n5h.c();
        this.d = ma1.a(VoIPService.getSharedInstance());
        wq9 wq9Var = this.e;
        pm.r(wq9Var);
        pm.i3(wq9Var, 500L);
        this.f = false;
        if (ktf.p1 != null || buf.d() == null) {
            return;
        }
        buf d = buf.d();
        fvf fvfVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, fvfVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // yg8
    public final int f0() {
        int i;
        if (!ma1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        hue a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // yg8
    public final ko9 g0() {
        return null;
    }

    @Override // yg8
    public final long getDuration() {
        return 0L;
    }

    @Override // yg8
    public final float h0() {
        return 0.0f;
    }

    @Override // yg8
    public final boolean j() {
        return true;
    }

    @Override // yg8
    public final void j0(int i, ArrayList arrayList) {
        n5h.a(i, arrayList, false);
    }

    @Override // yg8
    public final long l() {
        return 0L;
    }

    @Override // yg8
    public final void p(View view) {
        n5h.a = false;
        pm.r(this.e);
        this.b = null;
        ktf ktfVar = ktf.p1;
        if (ktfVar != null) {
            try {
                if (ktfVar.x0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) ktfVar.b.getSystemService("window");
                    ftf ftfVar = ktfVar.x0;
                    ftfVar.getClass();
                    windowManager.addView(ftfVar, ovf.a());
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
            ktfVar.o1 = false;
            ktfVar.n1 = null;
            ktfVar.y();
            ktfVar.x0.invalidate();
            return;
        }
        if (buf.d() != null) {
            buf d = buf.d();
            sz9 sz9Var = d.a;
            try {
                if (sz9Var.getParent() == null) {
                    d.c.addView(sz9Var, d.d);
                }
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // yg8
    public final boolean p0() {
        return false;
    }

    @Override // yg8
    public final int r() {
        return 10;
    }

    @Override // yg8
    public final boolean r0() {
        return true;
    }

    @Override // yg8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // yg8
    public final boolean s0() {
        return true;
    }

    @Override // yg8
    public final boolean u() {
        return false;
    }

    @Override // yg8
    public final boolean v() {
        return true;
    }

    @Override // yg8
    public final void v0(int i) {
        n5h.b(i, false);
        pm.i3(new hja((byte) 16), 300L);
    }

    @Override // yg8
    public final boolean y(boolean z, float f, ty9 ty9Var) {
        return false;
    }

    @Override // yg8
    public final boolean z() {
        return false;
    }

    @Override // yg8
    public final void O() {
    }

    @Override // yg8
    public final void b() {
    }

    @Override // yg8
    public final void e0() {
    }

    @Override // yg8
    public final void k() {
    }

    @Override // yg8
    public final void L(ch8 ch8Var) {
    }

    @Override // yg8
    public final void R(float f) {
    }

    @Override // yg8
    public final void f(long j) {
    }

    @Override // yg8
    public final void l0(Canvas canvas, int i, int i2) {
    }
}
