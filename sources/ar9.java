// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ar9 implements yg8, fq7 {
    public static ar9 w;
    public bh8 a;
    public pwb c;
    public boolean d;
    public zg8 e;
    public zq9 f;
    public yq9 h;
    public final int r;
    public long s;
    public final xq9 b = new xq9(this);
    public final wq9 n = new wq9(this, 0);

    public ar9(int i) {
        this.r = i;
        jq7.f(i).a(this, jq7.x2);
        jq7.f(i).a(this, jq7.C2);
    }

    public static jc2 c() {
        lwb lwbVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        jc2 jc2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        if (sharedInstance == null || jc2Var == null || (lwbVar = jc2Var.b) == null || !lwbVar.rtmp_stream || sharedInstance.isHangingUp()) {
            return null;
        }
        return jc2Var;
    }

    public static boolean d() {
        bh8 bh8Var;
        ar9 ar9Var = w;
        return (ar9Var == null || (bh8Var = ar9Var.a) == null || !bh8Var.g()) ? false : true;
    }

    public static void e(Activity activity) {
        ch8 i;
        if (c() != null) {
            ar9 ar9Var = w;
            if (ar9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                ar9 ar9Var2 = new ar9(sharedInstance != null ? sharedInstance.getAccount() : yhf.w0);
                w = ar9Var2;
                ar9Var = ar9Var2;
            }
            bh8 bh8Var = ar9Var.a;
            if (bh8Var == null || !bh8Var.f()) {
                ar9Var.a = cc3.b().i(ar9Var);
            }
            bh8 bh8Var2 = ar9Var.a;
            if (bh8Var2.c != 0 || (i = bh8Var2.i(activity, null, true)) == null) {
                return;
            }
            zg8 zg8Var = new zg8(i);
            ar9Var.e = zg8Var;
            ar9Var.b.a = zg8Var;
            ar9Var.a();
            ar9Var.s = SystemClock.elapsedRealtime();
            wq9 wq9Var = ar9Var.n;
            pm.r(wq9Var);
            pm.i3(wq9Var, 700L);
            vb5 vb5Var = vb5.r5;
            if (vb5Var != null) {
                vb5Var.dismiss();
            }
            vq9 vq9Var = vq9.T0;
            if (vq9Var != null) {
                vq9Var.dismiss();
            }
            pm.h3(new ph6((byte) 24));
        }
    }

    public static void h(boolean z) {
        vb5 vb5Var = vb5.r5;
        if (vb5Var != null && vb5Var.getWindow() != null) {
            vb5Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
        }
        vq9 vq9Var = vq9.T0;
        if (vq9Var == null || vq9Var.getWindow() == null) {
            return;
        }
        vq9Var.getWindow().getDecorView().setVisibility(z ? 4 : 0);
    }

    public static void i() {
        jc2 c = c();
        ar9 ar9Var = w;
        if (c != null) {
            if (ar9Var == null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                ar9Var = new ar9(sharedInstance != null ? sharedInstance.getAccount() : yhf.w0);
                w = ar9Var;
            }
            bh8 bh8Var = ar9Var.a;
            if (bh8Var == null || !bh8Var.f()) {
                ar9Var.a = cc3.b().i(ar9Var);
            }
            w.a();
            w.a.e();
            return;
        }
        if (ar9Var != null) {
            w = null;
            int i = ar9Var.r;
            jq7.f(i).n(ar9Var, jq7.x2);
            jq7.f(i).n(ar9Var, jq7.C2);
            bh8 bh8Var2 = ar9Var.a;
            if (bh8Var2 != null) {
                ar9Var.a = null;
                bh8Var2.h();
            }
            ar9Var.g();
        }
    }

    @Override // yg8
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    @Override // yg8
    public final View D(LaunchActivity launchActivity) {
        return new zq9(this, launchActivity);
    }

    @Override // yg8
    public final void E(View view) {
        if (view == this.f) {
            h(false);
        }
        zq9 zq9Var = this.f;
        if (view == zq9Var) {
            zq9Var.b = false;
            pm.r(zq9Var.e);
            this.f = null;
            this.b.b = null;
            a();
        }
        zq9 zq9Var2 = (zq9) view;
        zq9Var2.b = false;
        pm.r(zq9Var2.e);
        zq9Var2.a.d.e();
    }

    @Override // yg8
    public final boolean F() {
        return false;
    }

    @Override // yg8
    public final void G(View view) {
        h(true);
    }

    @Override // yg8
    public final View H() {
        return null;
    }

    @Override // yg8
    public final boolean K() {
        return vq9.T0 != null && vb5.s5;
    }

    @Override // yg8
    public final void L(ch8 ch8Var) {
        zg8 zg8Var = new zg8(ch8Var);
        this.e = zg8Var;
        this.b.a = zg8Var;
        a();
        this.s = SystemClock.elapsedRealtime();
        wq9 wq9Var = this.n;
        pm.r(wq9Var);
        pm.i3(wq9Var, 700L);
    }

    @Override // yg8
    public final int M() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    @Override // yg8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Q() {
        float f;
        if (this.b.c > 0) {
            return this.b.c;
        }
        jc2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((kc2) arrayList.get(0)).c;
                if (f <= 0.0f) {
                    return Math.round(f * 1000.0f);
                }
                return 16;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    @Override // yg8
    public final boolean S() {
        return c() != null;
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
        if (this.f != null) {
            h(false);
        }
        g();
        pm.h3(new ph6((byte) 24));
        pm.h3(new ph6((byte) 23));
    }

    public final void a() {
        pwb pwbVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        jc2 c = c();
        boolean z = false;
        if (!((this.b.a == null && this.b.b == null) ? false : true) || c == null || c.f.isEmpty()) {
            pwbVar = null;
        } else {
            kc2 kc2Var = (kc2) c.f.get(0);
            pwbVar = kc2Var.a;
            z = kc2Var.b;
        }
        pwb pwbVar2 = this.c;
        if (pwbVar == pwbVar2 && z == this.d) {
            return;
        }
        if (pwbVar2 != null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.removeExtraRemoteSink(this.c, this.d, this.b);
            }
            this.c = null;
        }
        if (pwbVar == null || sharedInstance == null || !sharedInstance.addExtraRemoteSink(pwbVar, z, this.b)) {
            return;
        }
        this.c = pwbVar;
        this.d = z;
        StringBuilder sb = new StringBuilder("bound ");
        sb.append(z ? pwbVar.presentationEndpoint : pwbVar.videoEndpoint);
        String sb2 = sb.toString();
        if (i21.a) {
            xc4.b("rtmp pip: ".concat(sb2));
        }
    }

    @Override // yg8
    public final void a0(View view) {
        zq9 zq9Var = (zq9) view;
        this.f = zq9Var;
        if (!zq9Var.b) {
            zq9Var.b = true;
            pm.i3(zq9Var.e, 500L);
        }
        zq9Var.a();
        this.b.b = this.f.a.d;
        a();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.x2 || i == jq7.C2) {
            a();
            zq9 zq9Var = this.f;
            if (zq9Var != null) {
                zq9Var.a();
            }
        }
    }

    @Override // yg8
    public final void e0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (sharedInstance == null || launchActivity == null || c() == null) {
            bh8 bh8Var = this.a;
            if (bh8Var != null) {
                bh8Var.b();
                return;
            }
            return;
        }
        if (vb5.r5 == null && vq9.T0 == null) {
            vb5.O0(launchActivity, l5.a(sharedInstance.getAccount()), null, null, false, null);
        }
        if (this.a != null) {
            zg8 zg8Var = this.e;
            this.e = null;
            this.b.a = null;
            this.a.a(new qe9(this, zg8Var, (byte) 4));
            pm.h3(new ph6((byte) 24));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
    @Override // yg8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f0() {
        float f;
        if (this.b.d > 0) {
            return this.b.d;
        }
        jc2 c = c();
        if (c != null) {
            ArrayList arrayList = c.f;
            if (!arrayList.isEmpty()) {
                f = ((kc2) arrayList.get(0)).c;
                return f <= 0.0f ? 1000 : 9;
            }
        }
        f = 0.0f;
        if (f <= 0.0f) {
        }
    }

    public final void g() {
        pm.r(this.n);
        yq9 yq9Var = this.h;
        if (yq9Var != null) {
            yq9Var.a.J();
            VideoFrame videoFrame = yq9Var.b;
            if (videoFrame != null) {
                videoFrame.release();
                yq9Var.b = null;
            }
            this.h = null;
        }
        this.b.a = null;
        this.b.b = null;
        zg8 zg8Var = this.e;
        if (zg8Var != null) {
            zg8Var.a();
            this.e = null;
        }
        if (this.c != null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                sharedInstance.removeExtraRemoteSink(this.c, this.d, this.b);
            }
            this.c = null;
        }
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
    public final long l() {
        return 0L;
    }

    @Override // yg8
    public final void p(View view) {
        h(false);
        zq9 zq9Var = this.f;
        if (view == zq9Var) {
            zq9Var.b = false;
            pm.r(zq9Var.e);
            this.f = null;
            this.b.b = null;
            a();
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
        zg8 zg8Var = this.e;
        this.e = null;
        this.b.a = null;
        a();
        if (zg8Var != null) {
            zg8Var.a();
        }
        surfaceTexture.release();
    }

    @Override // yg8
    public final boolean s0() {
        return false;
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
    public final void k() {
    }

    @Override // yg8
    public final void R(float f) {
    }

    @Override // yg8
    public final void f(long j) {
    }

    @Override // yg8
    public final void v0(int i) {
    }

    @Override // yg8
    public final void j0(int i, ArrayList arrayList) {
    }

    @Override // yg8
    public final void l0(Canvas canvas, int i, int i2) {
    }
}
