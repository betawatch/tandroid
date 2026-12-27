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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class en5 implements eu8 {
    public static en5 e;
    public hu8 a;
    public bn5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, vg2 vg2Var) {
        ij5 ij5Var;
        ArrayList arrayList = vg2Var.f;
        ArrayList arrayList2 = new ArrayList();
        nl5 nl5Var = nl5.r5;
        wg2 wg2Var = null;
        if (nl5Var != null && (ij5Var = nl5Var.S3) != null && ij5Var.b) {
            wg2Var = ij5Var.e;
        }
        if (wg2Var != null && d(vg2Var, wg2Var, j)) {
            arrayList2.add(wg2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            wg2 wg2Var2 = (wg2) arrayList.get(i);
            if (wg2Var2 != wg2Var && d(vg2Var, wg2Var2, j)) {
                arrayList2.add(wg2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean d(vg2 vg2Var, wg2 wg2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (wg2Var == vg2Var.z || (groupCallParticipant = wg2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long F1 = hh7.F1(groupCallParticipant.peer);
        if (F1 == j || vg2Var.d.f(F1) == null) {
            return false;
        }
        boolean z = wg2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = wg2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void e() {
        hu8 hu8Var;
        en5 en5Var = e;
        if (en5Var == null || (hu8Var = en5Var.a) == null || !hu8Var.f()) {
            return;
        }
        um5 um5Var = um5.i0;
        hu8 hu8Var2 = e.a;
        boolean z = false;
        ?? r4 = um5Var != null ? 1 : 0;
        if (um5Var != null && um5Var.r) {
            z = true;
        }
        byte b = hu8Var2.c;
        if (b != 3) {
            hu8Var2.g = r4;
            hu8Var2.h = z;
            if (b == 2) {
                hu8Var2.d = r4;
            } else {
                hu8Var2.c = r4;
            }
            hu8Var2.b.d();
        }
    }

    public static void f() {
        d8a.l();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            en5 en5Var = e;
            if (en5Var != null) {
                e = null;
                hu8 hu8Var = en5Var.a;
                if (hu8Var != null) {
                    en5Var.a = null;
                    hu8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        en5 en5Var2 = e;
        if (en5Var2 == null) {
            en5Var2 = new en5();
            en5Var2.c = 1.0f;
            e = en5Var2;
        }
        hu8 hu8Var2 = en5Var2.a;
        if (hu8Var2 == null || !hu8Var2.f()) {
            e.a = qh3.c().h(e);
            e();
        }
        en5 en5Var3 = e;
        if (en5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            vg2 vg2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && vg2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), vg2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    wg2 wg2Var = (wg2) a.get(i);
                    float f = wg2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = wg2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = wg2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(en5Var3.d)) {
                    en5Var3.d = sb2;
                    en5Var3.c = j0h.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // eu8
    public final boolean A() {
        return false;
    }

    @Override // eu8
    public final boolean D0() {
        return true;
    }

    @Override // eu8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // eu8
    public final View F(LaunchActivity launchActivity) {
        return new bn5(this, launchActivity);
    }

    @Override // eu8
    public final void G(View view) {
        ((bn5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // eu8
    public final boolean G0() {
        return true;
    }

    @Override // eu8
    public final boolean H() {
        return false;
    }

    @Override // eu8
    public final void H0(int i) {
        hc1.b(i, true);
        an.i3(new wt3((byte) 14), 300L);
    }

    @Override // eu8
    public final View J() {
        return null;
    }

    @Override // eu8
    public final boolean L() {
        return nl5.r5 != null && nl5.s5;
    }

    @Override // eu8
    public final int N() {
        return 0;
    }

    @Override // eu8
    public final int R() {
        bn5 bn5Var = this.b;
        return Math.round((bn5Var != null ? bn5Var.n : this.c) * 1000.0f);
    }

    @Override // eu8
    public final boolean U() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        vg2 vg2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || vg2Var == null || sharedInstance.isHangingUp() || vg2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = vg2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
    }

    @Override // eu8
    public final boolean V() {
        return false;
    }

    @Override // eu8
    public final zv8 X() {
        return null;
    }

    @Override // eu8
    public final boolean a0() {
        return true;
    }

    @Override // eu8
    public final void e0() {
        this.a = null;
        nl5 nl5Var = nl5.r5;
        if (nl5Var != null && nl5Var.getWindow() != null) {
            nl5Var.getWindow().getDecorView().setVisibility(0);
        }
        an.h3(new wt3((byte) 14));
    }

    @Override // eu8
    public final boolean g() {
        return true;
    }

    @Override // eu8
    public final long getDuration() {
        return 0L;
    }

    @Override // eu8
    public final void i0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        hc1.a = z;
        this.b = (bn5) view;
        nl5 nl5Var = nl5.r5;
        if (nl5Var != null) {
            nl5Var.i1();
            if (nl5Var.getWindow() != null) {
                nl5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        bn5 bn5Var = this.b;
        if (!bn5Var.w) {
            bn5Var.w = true;
            bn5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            bn5Var.K = hc1.c();
            bn5Var.f.a();
            bn5Var.i(true);
            an.i3(bn5Var.M, 250L);
        }
        um5.k(view.getContext());
    }

    @Override // eu8
    public final long j() {
        return 0L;
    }

    @Override // eu8
    public final void m(View view) {
        hc1.a = false;
        ((bn5) view).h();
        bn5 bn5Var = this.b;
        if (bn5Var == view) {
            this.c = bn5Var.n;
            this.b = null;
        }
        nl5 nl5Var = nl5.r5;
        if (nl5Var != null) {
            if (nl5Var.getWindow() != null) {
                nl5Var.getWindow().getDecorView().setVisibility(0);
            }
            nl5Var.j1();
        }
        um5.k(view.getContext());
    }

    @Override // eu8
    public final int p() {
        return 10;
    }

    @Override // eu8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // eu8
    public final int q0() {
        return 1000;
    }

    @Override // eu8
    public final h5a r0() {
        return null;
    }

    @Override // eu8
    public final boolean t() {
        return false;
    }

    @Override // eu8
    public final float t0() {
        return 0.0f;
    }

    @Override // eu8
    public final void w0(int i, ArrayList arrayList) {
        hc1.a(i, arrayList, true);
    }

    @Override // eu8
    public final boolean y() {
        return true;
    }

    @Override // eu8
    public final boolean z(boolean z, float f, ega egaVar) {
        return false;
    }

    @Override // eu8
    public final boolean z0() {
        return false;
    }

    @Override // eu8
    public final void P() {
    }

    @Override // eu8
    public final void b() {
    }

    @Override // eu8
    public final void i() {
    }

    @Override // eu8
    public final void p0() {
    }

    @Override // eu8
    public final void I(View view) {
    }

    @Override // eu8
    public final void M(iu8 iu8Var) {
    }

    @Override // eu8
    public final void S(float f) {
    }

    @Override // eu8
    public final void c(long j) {
    }

    @Override // eu8
    public final void x0(Canvas canvas, int i, int i2) {
    }
}
