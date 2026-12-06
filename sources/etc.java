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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class etc implements dl8 {
    public static etc h;
    public gl8 a;
    public wa1 b;
    public long c;
    public boolean d;
    public final jra e = new jra((Object) this, (byte) 15);
    public boolean f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (msc.m1 == null && dtc.d() == null) ? false : true;
        if (sharedInstance == null || !z) {
            etc etcVar = h;
            if (etcVar != null) {
                h = null;
                gl8 gl8Var = etcVar.a;
                if (gl8Var != null) {
                    etcVar.a = null;
                    gl8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        etc etcVar2 = h;
        if (etcVar2 == null) {
            etcVar2 = new etc();
            h = etcVar2;
        }
        gl8 gl8Var2 = etcVar2.a;
        if (gl8Var2 == null || !gl8Var2.f()) {
            etcVar2.a = ke3.b().h(etcVar2);
        }
        gl8 gl8Var3 = etcVar2.a;
        if (gl8Var3.c == 2) {
            gl8Var3.e();
            return;
        }
        dtc d = msc.m1 == null ? dtc.d() : null;
        gl8 gl8Var4 = etcVar2.a;
        ?? r5 = d != null ? 1 : 0;
        boolean z2 = d != null && d.e;
        byte b = gl8Var4.c;
        if (b != 3) {
            gl8Var4.g = r5;
            gl8Var4.h = z2;
            if (b == 2) {
                gl8Var4.d = r5;
            } else {
                gl8Var4.c = r5;
            }
            gl8Var4.b.d();
        }
        etcVar2.a.e();
    }

    @Override // dl8
    public final boolean A() {
        return false;
    }

    @Override // dl8
    public final void A0(int i, ArrayList arrayList) {
        qa1.a(i, arrayList, false);
    }

    @Override // dl8
    public final boolean H0() {
        return true;
    }

    @Override // dl8
    public final boolean I() {
        return true;
    }

    @Override // dl8
    public final boolean J(boolean z, float f, f6a f6aVar) {
        return false;
    }

    @Override // dl8
    public final boolean K() {
        return false;
    }

    @Override // dl8
    public final boolean K0() {
        return true;
    }

    @Override // dl8
    public final void L0(int i) {
        qa1.b(i, false);
        ul.f3(new eva((byte) 14), 300L);
    }

    @Override // dl8
    public final void N(Rect rect) {
        rect.setEmpty();
    }

    @Override // dl8
    public final View O(LaunchActivity launchActivity) {
        return new wa1(launchActivity);
    }

    @Override // dl8
    public final void P(View view) {
        ul.r(this.e);
        if (this.b == view) {
            this.b = null;
        }
        wa1 wa1Var = (wa1) view;
        wa1Var.f.b();
        wa1Var.a.d.e();
    }

    @Override // dl8
    public final void S(View view) {
        wa1 wa1Var;
        msc mscVar = msc.m1;
        if (mscVar == null || (wa1Var = this.b) != view || this.f) {
            return;
        }
        this.f = true;
        wa1Var.getClass();
        wa1Var.r = SystemClock.elapsedRealtime();
        wa1Var.b();
        mscVar.k1 = this.b.a;
        mscVar.l1 = true;
        mscVar.y();
        try {
            ((WindowManager) mscVar.b.getSystemService("window")).removeView(mscVar.u0);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // dl8
    public final View T() {
        return null;
    }

    @Override // dl8
    public final boolean U() {
        msc mscVar = msc.m1;
        return mscVar != null && mscVar.d0.isAttachedToWindow();
    }

    @Override // dl8
    public final int W() {
        return 0;
    }

    @Override // dl8
    public final int Z() {
        int i;
        if (!wa1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        fuc a = a();
        if (a == null || (i = a.e) <= 0) {
            return 9;
        }
        return i;
    }

    public final fuc a() {
        guc gucVar;
        wa1 wa1Var = this.b;
        if (wa1Var != null) {
            fuc fucVar = wa1Var.a.d;
            if (fucVar.e > 0) {
                return fucVar;
            }
        }
        msc mscVar = msc.m1;
        if (mscVar != null && (gucVar = mscVar.d0) != null) {
            return gucVar.d;
        }
        dtc d = dtc.d();
        if (d != null) {
            return d.s.d;
        }
        return null;
    }

    @Override // dl8
    public final boolean d0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return (sharedInstance == null || sharedInstance.isHangingUp() || sharedInstance.getCallState() == 11 || sharedInstance.getCallState() == 10) ? false : true;
    }

    @Override // dl8
    public final boolean e0() {
        return false;
    }

    @Override // dl8
    public final boolean g() {
        return true;
    }

    @Override // dl8
    public final long getDuration() {
        return 0L;
    }

    @Override // dl8
    public final xm8 i0() {
        return null;
    }

    @Override // dl8
    public final long k() {
        return 0L;
    }

    @Override // dl8
    public final boolean k0() {
        return false;
    }

    @Override // dl8
    public final void l(View view) {
        qa1.a = false;
        ul.r(this.e);
        this.b = null;
        msc mscVar = msc.m1;
        if (mscVar != null) {
            try {
                if (mscVar.u0.getParent() == null) {
                    WindowManager windowManager = (WindowManager) mscVar.b.getSystemService("window");
                    fsc fscVar = mscVar.u0;
                    fscVar.getClass();
                    windowManager.addView(fscVar, puc.a());
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
            mscVar.l1 = false;
            mscVar.k1 = null;
            mscVar.y();
            mscVar.u0.invalidate();
            return;
        }
        if (dtc.d() != null) {
            dtc d = dtc.d();
            mxb mxbVar = d.a;
            try {
                if (mxbVar.getParent() == null) {
                    d.c.addView(mxbVar, d.d);
                }
            } catch (Exception e2) {
                if4.g(e2, true);
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.setSinks(d.r.d, d.s.d);
            }
        }
    }

    @Override // dl8
    public final void m0() {
        this.a = null;
        if (h == this) {
            h = null;
        }
        msc mscVar = msc.m1;
        if (mscVar != null) {
            mscVar.G0 = true;
            mscVar.d0.d.e();
            mscVar.e0.d.e();
            mscVar.c0.e();
            mscVar.b();
            mscVar.u0.d();
            msc.m1 = null;
            c();
        }
        dtc.b();
    }

    @Override // dl8
    public final int q() {
        return 10;
    }

    @Override // dl8
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // dl8
    public final void t0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        qa1.a = (sharedInstance == null || sharedInstance.getVideoState(false) == 0) ? false : true;
        wa1 wa1Var = (wa1) view;
        this.b = wa1Var;
        wa1Var.b();
        this.c = qa1.c();
        this.d = wa1.a(VoIPService.getSharedInstance());
        jra jraVar = this.e;
        ul.r(jraVar);
        ul.f3(jraVar, 500L);
        this.f = false;
        if (msc.m1 != null || dtc.d() == null) {
            return;
        }
        dtc d = dtc.d();
        guc gucVar = this.b.a;
        d.getClass();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        if (sharedInstance2 != null) {
            sharedInstance2.setSinks(d.r.d, gucVar.d);
        }
        try {
            d.c.removeView(d.a);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // dl8
    public final int x0() {
        int i;
        if (!wa1.a(VoIPService.getSharedInstance())) {
            return 1;
        }
        fuc a = a();
        if (a == null || (i = a.f) <= 0) {
            return 16;
        }
        return i;
    }

    @Override // dl8
    public final float y0() {
        return 0.0f;
    }

    @Override // dl8
    public final void V(hl8 hl8Var) {
    }

    @Override // dl8
    public final void Y() {
    }

    @Override // dl8
    public final void a0(float f) {
    }

    @Override // dl8
    public final void b() {
    }

    @Override // dl8
    public final void f(long j) {
    }

    @Override // dl8
    public final void i() {
    }

    @Override // dl8
    public final void v0() {
    }

    @Override // dl8
    public final void E0(Canvas canvas, int i, int i2) {
    }
}
