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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pg5 implements am8 {
    public static pg5 e;
    public dm8 a;
    public mg5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, te2 te2Var) {
        tc5 tc5Var;
        ArrayList arrayList = te2Var.f;
        ArrayList arrayList2 = new ArrayList();
        xe5 xe5Var = xe5.o5;
        ue2 ue2Var = null;
        if (xe5Var != null && (tc5Var = xe5Var.P3) != null && tc5Var.b) {
            ue2Var = tc5Var.e;
        }
        if (ue2Var != null && c(te2Var, ue2Var, j)) {
            arrayList2.add(ue2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ue2 ue2Var2 = (ue2) arrayList.get(i);
            if (ue2Var2 != ue2Var && c(te2Var, ue2Var2, j)) {
                arrayList2.add(ue2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(te2 te2Var, ue2 ue2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (ue2Var == te2Var.z || (groupCallParticipant = ue2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long C1 = ca7.C1(groupCallParticipant.peer);
        if (C1 == j || te2Var.d.f(C1) == null) {
            return false;
        }
        boolean z = ue2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = ue2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void d() {
        dm8 dm8Var;
        pg5 pg5Var = e;
        if (pg5Var == null || (dm8Var = pg5Var.a) == null || !dm8Var.f()) {
            return;
        }
        fg5 fg5Var = fg5.f0;
        dm8 dm8Var2 = e.a;
        boolean z = false;
        ?? r4 = fg5Var != null ? 1 : 0;
        if (fg5Var != null && fg5Var.r) {
            z = true;
        }
        byte b = dm8Var2.c;
        if (b != 3) {
            dm8Var2.g = r4;
            dm8Var2.h = z;
            if (b == 2) {
                dm8Var2.d = r4;
            } else {
                dm8Var2.c = r4;
            }
            dm8Var2.b.d();
        }
    }

    public static void g() {
        yy9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            pg5 pg5Var = e;
            if (pg5Var != null) {
                e = null;
                dm8 dm8Var = pg5Var.a;
                if (dm8Var != null) {
                    pg5Var.a = null;
                    dm8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        pg5 pg5Var2 = e;
        if (pg5Var2 == null) {
            pg5Var2 = new pg5();
            pg5Var2.c = 1.0f;
            e = pg5Var2;
        }
        dm8 dm8Var2 = pg5Var2.a;
        if (dm8Var2 == null || !dm8Var2.f()) {
            e.a = ne3.b().h(e);
            d();
        }
        pg5 pg5Var3 = e;
        if (pg5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            te2 te2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && te2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), te2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    ue2 ue2Var = (ue2) a.get(i);
                    float f = ue2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = ue2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = ue2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(pg5Var3.d)) {
                    pg5Var3.d = sb2;
                    pg5Var3.c = e3f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // am8
    public final void B0(int i, ArrayList arrayList) {
        va1.a(i, arrayList, true);
    }

    @Override // am8
    public final boolean G() {
        return true;
    }

    @Override // am8
    public final boolean H(boolean z, float f, t6a t6aVar) {
        return false;
    }

    @Override // am8
    public final boolean H0() {
        return true;
    }

    @Override // am8
    public final boolean I() {
        return false;
    }

    @Override // am8
    public final boolean K0() {
        return true;
    }

    @Override // am8
    public final void L(Rect rect) {
        rect.setEmpty();
    }

    @Override // am8
    public final void L0(int i) {
        va1.b(i, true);
        am.g3(new po3((byte) 16), 300L);
    }

    @Override // am8
    public final View M(LaunchActivity launchActivity) {
        return new mg5(this, launchActivity);
    }

    @Override // am8
    public final void N(View view) {
        ((mg5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // am8
    public final View R() {
        return null;
    }

    @Override // am8
    public final boolean S() {
        return xe5.o5 != null && xe5.p5;
    }

    @Override // am8
    public final int U() {
        return 0;
    }

    @Override // am8
    public final int X() {
        mg5 mg5Var = this.b;
        return Math.round((mg5Var != null ? mg5Var.n : this.c) * 1000.0f);
    }

    @Override // am8
    public final boolean a0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        te2 te2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || te2Var == null || sharedInstance.isHangingUp() || te2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = te2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
    }

    @Override // am8
    public final boolean b0() {
        return false;
    }

    @Override // am8
    public final un8 e0() {
        return null;
    }

    @Override // am8
    public final boolean f() {
        return true;
    }

    @Override // am8
    public final long getDuration() {
        return 0L;
    }

    @Override // am8
    public final boolean j0() {
        return true;
    }

    @Override // am8
    public final long k() {
        return 0L;
    }

    @Override // am8
    public final void l(View view) {
        va1.a = false;
        ((mg5) view).h();
        mg5 mg5Var = this.b;
        if (mg5Var == view) {
            this.c = mg5Var.n;
            this.b = null;
        }
        xe5 xe5Var = xe5.o5;
        if (xe5Var != null) {
            if (xe5Var.getWindow() != null) {
                xe5Var.getWindow().getDecorView().setVisibility(0);
            }
            xe5Var.i1();
        }
        fg5.k(view.getContext());
    }

    @Override // am8
    public final void l0() {
        this.a = null;
        xe5 xe5Var = xe5.o5;
        if (xe5Var != null && xe5Var.getWindow() != null) {
            xe5Var.getWindow().getDecorView().setVisibility(0);
        }
        am.f3(new po3((byte) 16));
    }

    @Override // am8
    public final int p() {
        return 10;
    }

    @Override // am8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // am8
    public final void s0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        va1.a = z;
        this.b = (mg5) view;
        xe5 xe5Var = xe5.o5;
        if (xe5Var != null) {
            xe5Var.h1();
            if (xe5Var.getWindow() != null) {
                xe5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        mg5 mg5Var = this.b;
        if (!mg5Var.w) {
            mg5Var.w = true;
            mg5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            mg5Var.H = va1.c();
            mg5Var.f.a();
            mg5Var.i(true);
            am.g3(mg5Var.J, 250L);
        }
        fg5.k(view.getContext());
    }

    @Override // am8
    public final int v0() {
        return 1000;
    }

    @Override // am8
    public final float x0() {
        return 0.0f;
    }

    @Override // am8
    public final boolean z() {
        return false;
    }

    @Override // am8
    public final void Q(View view) {
    }

    @Override // am8
    public final void T(em8 em8Var) {
    }

    @Override // am8
    public final void W() {
    }

    @Override // am8
    public final void Y(float f) {
    }

    @Override // am8
    public final void b() {
    }

    @Override // am8
    public final void e(long j) {
    }

    @Override // am8
    public final void i() {
    }

    @Override // am8
    public final void t0() {
    }

    @Override // am8
    public final void E0(Canvas canvas, int i, int i2) {
    }
}
