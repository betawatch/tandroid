// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gn5 implements ev8 {
    public static gn5 e;
    public hv8 a;
    public dn5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, wg2 wg2Var) {
        kj5 kj5Var;
        ArrayList arrayList = wg2Var.f;
        ArrayList arrayList2 = new ArrayList();
        pl5 pl5Var = pl5.r5;
        xg2 xg2Var = null;
        if (pl5Var != null && (kj5Var = pl5Var.S3) != null && kj5Var.b) {
            xg2Var = kj5Var.e;
        }
        if (xg2Var != null && d(wg2Var, xg2Var, j)) {
            arrayList2.add(xg2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            xg2 xg2Var2 = (xg2) arrayList.get(i);
            if (xg2Var2 != xg2Var && d(wg2Var, xg2Var2, j)) {
                arrayList2.add(xg2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean d(wg2 wg2Var, xg2 xg2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (xg2Var == wg2Var.z || (groupCallParticipant = xg2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long F1 = vh7.F1(groupCallParticipant.peer);
        if (F1 == j || wg2Var.d.f(F1) == null) {
            return false;
        }
        boolean z = xg2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = xg2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void e() {
        hv8 hv8Var;
        gn5 gn5Var = e;
        if (gn5Var == null || (hv8Var = gn5Var.a) == null || !hv8Var.f()) {
            return;
        }
        wm5 wm5Var = wm5.i0;
        hv8 hv8Var2 = e.a;
        boolean z = false;
        ?? r4 = wm5Var != null ? 1 : 0;
        if (wm5Var != null && wm5Var.r) {
            z = true;
        }
        byte b = hv8Var2.c;
        if (b != 3) {
            hv8Var2.g = r4;
            hv8Var2.h = z;
            if (b == 2) {
                hv8Var2.d = r4;
            } else {
                hv8Var2.c = r4;
            }
            hv8Var2.b.d();
        }
    }

    public static void f() {
        c9a.l();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            gn5 gn5Var = e;
            if (gn5Var != null) {
                e = null;
                hv8 hv8Var = gn5Var.a;
                if (hv8Var != null) {
                    gn5Var.a = null;
                    hv8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        gn5 gn5Var2 = e;
        if (gn5Var2 == null) {
            gn5Var2 = new gn5();
            gn5Var2.c = 1.0f;
            e = gn5Var2;
        }
        hv8 hv8Var2 = gn5Var2.a;
        if (hv8Var2 == null || !hv8Var2.f()) {
            e.a = rh3.c().h(e);
            e();
        }
        gn5 gn5Var3 = e;
        if (gn5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            wg2 wg2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && wg2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), wg2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    xg2 xg2Var = (xg2) a.get(i);
                    float f = xg2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = xg2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = xg2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(gn5Var3.d)) {
                    gn5Var3.d = sb2;
                    gn5Var3.c = w1h.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // ev8
    public final boolean A() {
        return false;
    }

    @Override // ev8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // ev8
    public final boolean E0() {
        return true;
    }

    @Override // ev8
    public final View F(LaunchActivity launchActivity) {
        return new dn5(this, launchActivity);
    }

    @Override // ev8
    public final boolean F0() {
        return true;
    }

    @Override // ev8
    public final void G(View view) {
        ((dn5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // ev8
    public final boolean H() {
        return false;
    }

    @Override // ev8
    public final void H0(int i) {
        ic1.b(i, true);
        an.i3(new xt3((byte) 14), 300L);
    }

    @Override // ev8
    public final View J() {
        return null;
    }

    @Override // ev8
    public final boolean L() {
        return pl5.r5 != null && pl5.s5;
    }

    @Override // ev8
    public final int N() {
        return 0;
    }

    @Override // ev8
    public final int R() {
        dn5 dn5Var = this.b;
        return Math.round((dn5Var != null ? dn5Var.n : this.c) * 1000.0f);
    }

    @Override // ev8
    public final boolean U() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        wg2 wg2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || wg2Var == null || sharedInstance.isHangingUp() || wg2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = wg2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
    }

    @Override // ev8
    public final boolean V() {
        return false;
    }

    @Override // ev8
    public final zw8 X() {
        return null;
    }

    @Override // ev8
    public final boolean a0() {
        return true;
    }

    @Override // ev8
    public final void e0() {
        this.a = null;
        pl5 pl5Var = pl5.r5;
        if (pl5Var != null && pl5Var.getWindow() != null) {
            pl5Var.getWindow().getDecorView().setVisibility(0);
        }
        an.h3(new xt3((byte) 14));
    }

    @Override // ev8
    public final boolean g() {
        return true;
    }

    @Override // ev8
    public final long getDuration() {
        return 0L;
    }

    @Override // ev8
    public final void i0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ic1.a = z;
        this.b = (dn5) view;
        pl5 pl5Var = pl5.r5;
        if (pl5Var != null) {
            pl5Var.i1();
            if (pl5Var.getWindow() != null) {
                pl5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        dn5 dn5Var = this.b;
        if (!dn5Var.w) {
            dn5Var.w = true;
            dn5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            dn5Var.K = ic1.c();
            dn5Var.f.a();
            dn5Var.i(true);
            an.i3(dn5Var.M, 250L);
        }
        wm5.k(view.getContext());
    }

    @Override // ev8
    public final long j() {
        return 0L;
    }

    @Override // ev8
    public final void m(View view) {
        ic1.a = false;
        ((dn5) view).h();
        dn5 dn5Var = this.b;
        if (dn5Var == view) {
            this.c = dn5Var.n;
            this.b = null;
        }
        pl5 pl5Var = pl5.r5;
        if (pl5Var != null) {
            if (pl5Var.getWindow() != null) {
                pl5Var.getWindow().getDecorView().setVisibility(0);
            }
            pl5Var.j1();
        }
        wm5.k(view.getContext());
    }

    @Override // ev8
    public final int p() {
        return 10;
    }

    @Override // ev8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // ev8
    public final int q0() {
        return 1000;
    }

    @Override // ev8
    public final g6a s0() {
        return null;
    }

    @Override // ev8
    public final boolean t() {
        return false;
    }

    @Override // ev8
    public final float t0() {
        return 0.0f;
    }

    @Override // ev8
    public final void w0(int i, ArrayList arrayList) {
        ic1.a(i, arrayList, true);
    }

    @Override // ev8
    public final boolean y() {
        return true;
    }

    @Override // ev8
    public final boolean y0() {
        return false;
    }

    @Override // ev8
    public final boolean z(boolean z, float f, dha dhaVar) {
        return false;
    }

    @Override // ev8
    public final void P() {
    }

    @Override // ev8
    public final void b() {
    }

    @Override // ev8
    public final void i() {
    }

    @Override // ev8
    public final void p0() {
    }

    @Override // ev8
    public final void I(View view) {
    }

    @Override // ev8
    public final void M(iv8 iv8Var) {
    }

    @Override // ev8
    public final void S(float f) {
    }

    @Override // ev8
    public final void c(long j) {
    }

    @Override // ev8
    public final void x0(Canvas canvas, int i, int i2) {
    }
}
