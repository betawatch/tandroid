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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pg5 implements km8 {
    public static pg5 e;
    public nm8 a;
    public mg5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, ue2 ue2Var) {
        tc5 tc5Var;
        ArrayList arrayList = ue2Var.f;
        ArrayList arrayList2 = new ArrayList();
        xe5 xe5Var = xe5.o5;
        ve2 ve2Var = null;
        if (xe5Var != null && (tc5Var = xe5Var.P3) != null && tc5Var.b) {
            ve2Var = tc5Var.e;
        }
        if (ve2Var != null && c(ue2Var, ve2Var, j)) {
            arrayList2.add(ve2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ve2 ve2Var2 = (ve2) arrayList.get(i);
            if (ve2Var2 != ve2Var && c(ue2Var, ve2Var2, j)) {
                arrayList2.add(ve2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(ue2 ue2Var, ve2 ve2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (ve2Var == ue2Var.z || (groupCallParticipant = ve2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long C1 = pa7.C1(groupCallParticipant.peer);
        if (C1 == j || ue2Var.d.f(C1) == null) {
            return false;
        }
        boolean z = ve2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = ve2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void d() {
        nm8 nm8Var;
        pg5 pg5Var = e;
        if (pg5Var == null || (nm8Var = pg5Var.a) == null || !nm8Var.f()) {
            return;
        }
        fg5 fg5Var = fg5.f0;
        nm8 nm8Var2 = e.a;
        boolean z = false;
        ?? r4 = fg5Var != null ? 1 : 0;
        if (fg5Var != null && fg5Var.r) {
            z = true;
        }
        byte b = nm8Var2.c;
        if (b != 3) {
            nm8Var2.g = r4;
            nm8Var2.h = z;
            if (b == 2) {
                nm8Var2.d = r4;
            } else {
                nm8Var2.c = r4;
            }
            nm8Var2.b.d();
        }
    }

    public static void e() {
        hz9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            pg5 pg5Var = e;
            if (pg5Var != null) {
                e = null;
                nm8 nm8Var = pg5Var.a;
                if (nm8Var != null) {
                    pg5Var.a = null;
                    nm8Var.h();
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
        nm8 nm8Var2 = pg5Var2.a;
        if (nm8Var2 == null || !nm8Var2.f()) {
            e.a = pe3.b().h(e);
            d();
        }
        pg5 pg5Var3 = e;
        if (pg5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            ue2 ue2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && ue2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), ue2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    ve2 ve2Var = (ve2) a.get(i);
                    float f = ve2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = ve2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = ve2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(pg5Var3.d)) {
                    pg5Var3.d = sb2;
                    pg5Var3.c = n3f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // km8
    public final boolean B() {
        return false;
    }

    @Override // km8
    public final void B0(int i, ArrayList arrayList) {
        va1.a(i, arrayList, true);
    }

    @Override // km8
    public final boolean H0() {
        return true;
    }

    @Override // km8
    public final boolean I() {
        return true;
    }

    @Override // km8
    public final boolean J(boolean z, float f, z6a z6aVar) {
        return false;
    }

    @Override // km8
    public final boolean K() {
        return false;
    }

    @Override // km8
    public final boolean K0() {
        return true;
    }

    @Override // km8
    public final void L0(int i) {
        va1.b(i, true);
        bm.g3(new qo3((byte) 16), 300L);
    }

    @Override // km8
    public final void N(Rect rect) {
        rect.setEmpty();
    }

    @Override // km8
    public final View O(LaunchActivity launchActivity) {
        return new mg5(this, launchActivity);
    }

    @Override // km8
    public final void P(View view) {
        ((mg5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // km8
    public final View T() {
        return null;
    }

    @Override // km8
    public final boolean U() {
        return xe5.o5 != null && xe5.p5;
    }

    @Override // km8
    public final int W() {
        return 0;
    }

    @Override // km8
    public final int Z() {
        mg5 mg5Var = this.b;
        return Math.round((mg5Var != null ? mg5Var.n : this.c) * 1000.0f);
    }

    @Override // km8
    public final boolean d0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        ue2 ue2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || ue2Var == null || sharedInstance.isHangingUp() || ue2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = ue2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
    }

    @Override // km8
    public final boolean e0() {
        return false;
    }

    @Override // km8
    public final boolean g() {
        return true;
    }

    @Override // km8
    public final long getDuration() {
        return 0L;
    }

    @Override // km8
    public final eo8 h0() {
        return null;
    }

    @Override // km8
    public final long k() {
        return 0L;
    }

    @Override // km8
    public final boolean k0() {
        return true;
    }

    @Override // km8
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

    @Override // km8
    public final void m0() {
        this.a = null;
        xe5 xe5Var = xe5.o5;
        if (xe5Var != null && xe5Var.getWindow() != null) {
            xe5Var.getWindow().getDecorView().setVisibility(0);
        }
        bm.f3(new qo3((byte) 16));
    }

    @Override // km8
    public final int q() {
        return 10;
    }

    @Override // km8
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // km8
    public final void t0(View view) {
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
            bm.g3(mg5Var.J, 250L);
        }
        fg5.k(view.getContext());
    }

    @Override // km8
    public final int x0() {
        return 1000;
    }

    @Override // km8
    public final float y0() {
        return 0.0f;
    }

    @Override // km8
    public final void S(View view) {
    }

    @Override // km8
    public final void V(om8 om8Var) {
    }

    @Override // km8
    public final void Y() {
    }

    @Override // km8
    public final void a0(float f) {
    }

    @Override // km8
    public final void b() {
    }

    @Override // km8
    public final void f(long j) {
    }

    @Override // km8
    public final void i() {
    }

    @Override // km8
    public final void v0() {
    }

    @Override // km8
    public final void D0(Canvas canvas, int i, int i2) {
    }
}
