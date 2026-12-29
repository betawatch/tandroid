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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bmf implements mo8 {
    public static bmf h;
    public po8 a;
    public hb1 b;
    public long c;
    public boolean d;
    public final oca e = new oca((Object) this, (byte) 20);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (jlf.p1 == null && amf.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            bmf bmfVar = h;
            if (bmfVar != null) {
                h = null;
                po8 po8Var = bmfVar.a;
                if (po8Var != null) {
                    bmfVar.a = null;
                    po8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        bmf bmfVar2 = h;
        if (bmfVar2 == null) {
            bmfVar2 = new bmf();
            h = bmfVar2;
        }
        po8 po8Var2 = bmfVar2.a;
        if (po8Var2 == null || !po8Var2.f()) {
            bmfVar2.a = xe3.b().h(bmfVar2);
        }
        po8 po8Var3 = bmfVar2.a;
        if (po8Var3.c == 2) {
            po8Var3.e();
            return;
        }
        amf d = jlf.p1 == null ? amf.d() : null;
        po8 po8Var4 = bmfVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = po8Var4.c;
        if (b != 3) {
            po8Var4.g = r5;
            po8Var4.h = z2;
            if (b == 2) {
                po8Var4.d = r5;
            } else {
                po8Var4.c = r5;
            }
            po8Var4.b.d();
        }
        bmfVar2.a.e();
    }

    @Override // mo8
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    @Override // mo8
    public final View C(LaunchActivity launchActivity) {
        return new hb1(launchActivity);
    }

    @Override // mo8
    public final void D(View view) {
        nm.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        hb1 hb1Var = (hb1) view;
        hb1Var.f.b();
        hb1Var.a.d.e();
    }

    @Override // mo8
    public final boolean E() {
        return false;
    }

    @Override // mo8
    public final void F(View view) {
        hb1 hb1Var;
        jlf jlfVar = jlf.p1;
        if (jlfVar == null || (hb1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        hb1Var.getClass();
        hb1Var.r = SystemClock.elapsedRealtime();
        hb1Var.b();
        jlfVar.n1 = this.b.a;
        jlfVar.o1 = true;
        jlfVar.y();
        try {
            ((WindowManager) jlfVar.b.getSystemService("window")).removeView(jlfVar.x0);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // mo8
    public final View G() {
        return null;
    }

    @Override // mo8
    public final boolean H() {
        jlf jlfVar = jlf.p1;
        return jlfVar != null && jlfVar.g0.isAttachedToWindow();
    }

    @Override // mo8
    public final int J() {
        return 0;
    }

    @Override // mo8
    public final int L() {
        int i;
        if (!hb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        ble a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // mo8
    public final boolean P() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // mo8
    public final boolean Q() {
        return false;
    }

    @Override // mo8
    public final hq8 S() {
        return null;
    }

    @Override // mo8
    public final boolean T() {
        return false;
    }

    @Override // mo8
    public final void U() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        jlf jlfVar = jlf.p1;
        if (jlfVar != null) {
            jlfVar.J0 = true;
            jlfVar.g0.d.e();
            jlfVar.h0.d.e();
            jlfVar.f0.e();
            jlfVar.b();
            jlfVar.x0.d();
            jlf.p1 = null;
            c();
        }
        amf.b();
    }

    @Override // mo8
    public final void X(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ixg.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        hb1 hb1Var = (hb1) view;
        this.b = hb1Var;
        hb1Var.b();
        this.c = ixg.c();
        this.d = hb1.a(VoIPService.getSharedInstance());
        oca ocaVar = this.e;
        nm.r(ocaVar);
        nm.i3(ocaVar, 500L);
        this.f = false;
        if (jlf.p1 != null || amf.d() == null) {
            return;
        }
        amf d = amf.d();
        enf enfVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, enfVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final ble a() {
        enf enfVar;
        hb1 hb1Var = this.b;
        if (hb1Var != null) {
            dnf dnfVar = hb1Var.a.d;
            if (dnfVar.e > 0) {
                return dnfVar;
            }
        }
        jlf jlfVar = jlf.p1;
        if (jlfVar != null && (enfVar = jlfVar.g0) != null) {
            return enfVar.d;
        }
        amf d = amf.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // mo8
    public final int a0() {
        int i;
        if (!hb1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        ble a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // mo8
    public final sy9 b0() {
        return null;
    }

    @Override // mo8
    public final float d0() {
        return 0.0f;
    }

    @Override // mo8
    public final boolean g() {
        return true;
    }

    @Override // mo8
    public final void g0(int i, ArrayList arrayList) {
        ixg.a(i, arrayList, false);
    }

    @Override // mo8
    public final long getDuration() {
        return 0L;
    }

    @Override // mo8
    public final boolean j0() {
        return false;
    }

    @Override // mo8
    public final long k() {
        return 0L;
    }

    @Override // mo8
    public final boolean k0() {
        return true;
    }

    @Override // mo8
    public final void l(View view) {
        ixg.a = false;
        nm.r(this.e);
        this.b = null;
        jlf jlfVar = jlf.p1;
        if (jlfVar != null) {
            try {
                if (jlfVar.x0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) jlfVar.b.getSystemService("window");
                    elf elfVar = jlfVar.x0;
                    elfVar.getClass();
                    windowManager.addView(elfVar, nnf.a());
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
            jlfVar.o1 = false;
            jlfVar.n1 = null;
            jlfVar.y();
            jlfVar.x0.invalidate();
            return;
        }
        if (amf.d() != null) {
            amf d = amf.d();
            daa daaVar = d.a;
            try {
                if (daaVar.getParent() == null) {
                    d.c.addView(daaVar, d.d);
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // mo8
    public final boolean l0() {
        return true;
    }

    @Override // mo8
    public final void m0(int i) {
        ixg.b(i, false);
        nm.i3(new uua((byte) 16), 300L);
    }

    @Override // mo8
    public final int q() {
        return 10;
    }

    @Override // mo8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // mo8
    public final boolean s() {
        return false;
    }

    @Override // mo8
    public final boolean u() {
        return true;
    }

    @Override // mo8
    public final boolean x(boolean z, float f, e9a e9aVar) {
        return false;
    }

    @Override // mo8
    public final boolean z() {
        return false;
    }

    @Override // mo8
    public final void K() {
    }

    @Override // mo8
    public final void Y() {
    }

    @Override // mo8
    public final void b() {
    }

    @Override // mo8
    public final void i() {
    }

    @Override // mo8
    public final void I(qo8 qo8Var) {
    }

    @Override // mo8
    public final void N(float f) {
    }

    @Override // mo8
    public final void d(long j) {
    }

    @Override // mo8
    public final void i0(Canvas canvas, int i, int i2) {
    }
}
