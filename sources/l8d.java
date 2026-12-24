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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l8d implements iv8 {
    public static l8d h;
    public lv8 a;
    public uc1 b;
    public long c;
    public boolean d;
    public final l3b e = new l3b(this, (byte) 16);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void d() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (r7d.p1 == null && k8d.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            l8d l8dVar = h;
            if (l8dVar != null) {
                h = null;
                lv8 lv8Var = l8dVar.a;
                if (lv8Var != null) {
                    l8dVar.a = null;
                    lv8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        l8d l8dVar2 = h;
        if (l8dVar2 == null) {
            l8dVar2 = new l8d();
            h = l8dVar2;
        }
        lv8 lv8Var2 = l8dVar2.a;
        if (lv8Var2 == null || !lv8Var2.f()) {
            l8dVar2.a = zh3.c().h(l8dVar2);
        }
        lv8 lv8Var3 = l8dVar2.a;
        if (lv8Var3.c == 2) {
            lv8Var3.e();
            return;
        }
        k8d d = r7d.p1 == null ? k8d.d() : null;
        lv8 lv8Var4 = l8dVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = lv8Var4.c;
        if (b != 3) {
            lv8Var4.g = r5;
            lv8Var4.h = z2;
            if (b == 2) {
                lv8Var4.d = r5;
            } else {
                lv8Var4.c = r5;
            }
            lv8Var4.b.d();
        }
        l8dVar2.a.e();
    }

    @Override // iv8
    public final boolean A0() {
        return false;
    }

    @Override // iv8
    public final boolean B() {
        return false;
    }

    @Override // iv8
    public final boolean C0() {
        return true;
    }

    @Override // iv8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // iv8
    public final boolean E0() {
        return true;
    }

    @Override // iv8
    public final void F0(int i) {
        oc1.b(i, false);
        cn.h3(new ccb((byte) 13), 300L);
    }

    @Override // iv8
    public final View H(LaunchActivity launchActivity) {
        return new uc1(launchActivity);
    }

    @Override // iv8
    public final void I(View view) {
        cn.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        uc1 uc1Var = (uc1) view;
        uc1Var.f.b();
        uc1Var.a.d.e();
    }

    @Override // iv8
    public final boolean N() {
        return false;
    }

    @Override // iv8
    public final void O(View view) {
        uc1 uc1Var;
        r7d r7dVar = r7d.p1;
        if (r7dVar == null || (uc1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        uc1Var.getClass();
        uc1Var.r = SystemClock.elapsedRealtime();
        uc1Var.b();
        r7dVar.n1 = this.b.a;
        r7dVar.o1 = true;
        r7dVar.y();
        try {
            ((WindowManager) r7dVar.b.getSystemService("window")).removeView(r7dVar.x0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // iv8
    public final View Q() {
        return null;
    }

    @Override // iv8
    public final boolean R() {
        r7d r7dVar = r7d.p1;
        return r7dVar != null && r7dVar.g0.isAttachedToWindow();
    }

    @Override // iv8
    public final int T() {
        return 0;
    }

    @Override // iv8
    public final int Y() {
        int i;
        if (!uc1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        p9d b = b();
        if (b == null || (i = b.e) <= 0) {
            return 9;
        }
        return i;
    }

    @Override // iv8
    public final boolean a0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    public final p9d b() {
        r9d r9dVar;
        uc1 uc1Var = this.b;
        if (uc1Var != null) {
            p9d p9dVar = uc1Var.a.d;
            if (p9dVar.e > 0) {
                return p9dVar;
            }
        }
        r7d r7dVar = r7d.p1;
        if (r7dVar != null && (r9dVar = r7dVar.g0) != null) {
            return r9dVar.d;
        }
        k8d d = k8d.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // iv8
    public final boolean b0() {
        return false;
    }

    @Override // iv8
    public final ex8 c0() {
        return null;
    }

    @Override // iv8
    public final boolean d0() {
        return false;
    }

    @Override // iv8
    public final boolean g() {
        return true;
    }

    @Override // iv8
    public final long getDuration() {
        return 0L;
    }

    @Override // iv8
    public final void h0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        r7d r7dVar = r7d.p1;
        if (r7dVar != null) {
            r7dVar.J0 = true;
            r7dVar.g0.d.e();
            r7dVar.h0.d.e();
            r7dVar.f0.e();
            r7dVar.b();
            r7dVar.x0.d();
            r7d.p1 = null;
            d();
        }
        k8d.b();
    }

    @Override // iv8
    public final void j0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        oc1.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        uc1 uc1Var = (uc1) view;
        this.b = uc1Var;
        uc1Var.b();
        this.c = oc1.c();
        this.d = uc1.a(VoIPService.getSharedInstance());
        l3b l3bVar = this.e;
        cn.r(l3bVar);
        cn.h3(l3bVar, 500L);
        this.f = false;
        if (r7d.p1 != null || k8d.d() == null) {
            return;
        }
        k8d d = k8d.d();
        r9d r9dVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, r9dVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // iv8
    public final long k() {
        return 0L;
    }

    @Override // iv8
    public final void l(View view) {
        oc1.a = false;
        cn.r(this.e);
        this.b = null;
        r7d r7dVar = r7d.p1;
        if (r7dVar != null) {
            try {
                if (r7dVar.x0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) r7dVar.b.getSystemService("window");
                    k7d k7dVar = r7dVar.x0;
                    k7dVar.getClass();
                    windowManager.addView(k7dVar, aad.a());
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            r7dVar.o1 = false;
            r7dVar.n1 = null;
            r7dVar.y();
            r7dVar.x0.invalidate();
            return;
        }
        if (k8d.d() != null) {
            k8d d = k8d.d();
            kac kacVar = d.a;
            try {
                if (kacVar.getParent() == null) {
                    d.c.addView(kacVar, d.d);
                }
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // iv8
    public final int p() {
        return 10;
    }

    @Override // iv8
    public final int p0() {
        int i;
        if (!uc1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        p9d b = b();
        if (b == null || (i = b.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // iv8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // iv8
    public final boolean s() {
        return false;
    }

    @Override // iv8
    public final p6a s0() {
        return null;
    }

    @Override // iv8
    public final float t0() {
        return 0.0f;
    }

    @Override // iv8
    public final void u0(int i, ArrayList arrayList) {
        oc1.a(i, arrayList, false);
    }

    @Override // iv8
    public final boolean y() {
        return true;
    }

    @Override // iv8
    public final boolean z(boolean z, float f, lha lhaVar) {
        return false;
    }

    @Override // iv8
    public final void W() {
    }

    @Override // iv8
    public final void a() {
    }

    @Override // iv8
    public final void i() {
    }

    @Override // iv8
    public final void n0() {
    }

    @Override // iv8
    public final void S(mv8 mv8Var) {
    }

    @Override // iv8
    public final void Z(float f) {
    }

    @Override // iv8
    public final void c(long j) {
    }

    @Override // iv8
    public final void z0(Canvas canvas, int i, int i2) {
    }
}
