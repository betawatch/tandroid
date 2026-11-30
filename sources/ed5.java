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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ed5 implements th8 {
    public static ed5 e;
    public wh8 a;
    public bd5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, ed2 ed2Var) {
        h95 h95Var;
        ArrayList arrayList = ed2Var.f;
        ArrayList arrayList2 = new ArrayList();
        lb5 lb5Var = lb5.s5;
        fd2 fd2Var = null;
        if (lb5Var != null && (h95Var = lb5Var.T3) != null && h95Var.b) {
            fd2Var = h95Var.e;
        }
        if (fd2Var != null && c(ed2Var, fd2Var, j)) {
            arrayList2.add(fd2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            fd2 fd2Var2 = (fd2) arrayList.get(i);
            if (fd2Var2 != fd2Var && c(ed2Var, fd2Var2, j)) {
                arrayList2.add(fd2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(ed2 ed2Var, fd2 fd2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (fd2Var == ed2Var.z || (groupCallParticipant = fd2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long B1 = a77.B1(groupCallParticipant.peer);
        if (B1 == j || ed2Var.d.f(B1) == null) {
            return false;
        }
        boolean z = fd2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = fd2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void d() {
        wh8 wh8Var;
        ed5 ed5Var = e;
        if (ed5Var == null || (wh8Var = ed5Var.a) == null || !wh8Var.f()) {
            return;
        }
        tc5 tc5Var = tc5.f0;
        wh8 wh8Var2 = e.a;
        boolean z = false;
        ?? r4 = tc5Var != null ? 1 : 0;
        if (tc5Var != null && tc5Var.r) {
            z = true;
        }
        byte b = wh8Var2.c;
        if (b != 3) {
            wh8Var2.g = r4;
            wh8Var2.h = z;
            if (b == 2) {
                wh8Var2.d = r4;
            } else {
                wh8Var2.c = r4;
            }
            wh8Var2.b.d();
        }
    }

    public static void e() {
        av9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            ed5 ed5Var = e;
            if (ed5Var != null) {
                e = null;
                wh8 wh8Var = ed5Var.a;
                if (wh8Var != null) {
                    ed5Var.a = null;
                    wh8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        ed5 ed5Var2 = e;
        if (ed5Var2 == null) {
            ed5Var2 = new ed5();
            ed5Var2.c = 1.0f;
            e = ed5Var2;
        }
        wh8 wh8Var2 = ed5Var2.a;
        if (wh8Var2 == null || !wh8Var2.f()) {
            e.a = rc3.b().k(e);
            d();
        }
        ed5 ed5Var3 = e;
        if (ed5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            ed2 ed2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && ed2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), ed2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    fd2 fd2Var = (fd2) a.get(i);
                    float f = fd2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = fd2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = fd2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(ed5Var3.d)) {
                    ed5Var3.d = sb2;
                    ed5Var3.c = tye.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // th8
    public final void B0(int i) {
        m91.b(i, true);
        hl.e3(new wm3((byte) 16), 300L);
    }

    @Override // th8
    public final boolean D() {
        return true;
    }

    @Override // th8
    public final boolean F(boolean z, float f, u2a u2aVar) {
        return false;
    }

    @Override // th8
    public final boolean G() {
        return false;
    }

    @Override // th8
    public final void I(Rect rect) {
        rect.setEmpty();
    }

    @Override // th8
    public final View J(LaunchActivity launchActivity) {
        return new bd5(this, launchActivity);
    }

    @Override // th8
    public final void K(View view) {
        ((bd5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // th8
    public final View O() {
        return null;
    }

    @Override // th8
    public final boolean P() {
        return lb5.s5 != null && lb5.t5;
    }

    @Override // th8
    public final int R() {
        return 0;
    }

    @Override // th8
    public final int T() {
        bd5 bd5Var = this.b;
        return Math.round((bd5Var != null ? bd5Var.n : this.c) * 1000.0f);
    }

    @Override // th8
    public final boolean W() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        ed2 ed2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || ed2Var == null || sharedInstance.isHangingUp() || ed2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = ed2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
    }

    @Override // th8
    public final boolean X() {
        return false;
    }

    @Override // th8
    public final nj8 Z() {
        return null;
    }

    @Override // th8
    public final boolean b0() {
        return true;
    }

    @Override // th8
    public final void e0() {
        this.a = null;
        lb5 lb5Var = lb5.s5;
        if (lb5Var != null && lb5Var.getWindow() != null) {
            lb5Var.getWindow().getDecorView().setVisibility(0);
        }
        hl.d3(new wm3((byte) 16));
    }

    @Override // th8
    public final long getDuration() {
        return 0L;
    }

    @Override // th8
    public final boolean i() {
        return true;
    }

    @Override // th8
    public final long k() {
        return 0L;
    }

    @Override // th8
    public final void l(View view) {
        m91.a = false;
        ((bd5) view).h();
        bd5 bd5Var = this.b;
        if (bd5Var == view) {
            this.c = bd5Var.n;
            this.b = null;
        }
        lb5 lb5Var = lb5.s5;
        if (lb5Var != null) {
            if (lb5Var.getWindow() != null) {
                lb5Var.getWindow().getDecorView().setVisibility(0);
            }
            lb5Var.o1();
        }
        tc5.k(view.getContext());
    }

    @Override // th8
    public final void m0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        m91.a = z;
        this.b = (bd5) view;
        lb5 lb5Var = lb5.s5;
        if (lb5Var != null) {
            lb5Var.n1();
            if (lb5Var.getWindow() != null) {
                lb5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        bd5 bd5Var = this.b;
        if (!bd5Var.w) {
            bd5Var.w = true;
            bd5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            bd5Var.H = m91.c();
            bd5Var.f.a();
            bd5Var.i(true);
            hl.e3(bd5Var.J, 250L);
        }
        tc5.k(view.getContext());
    }

    @Override // th8
    public final int o0() {
        return 1000;
    }

    @Override // th8
    public final float p0() {
        return 0.0f;
    }

    @Override // th8
    public final int q() {
        return 10;
    }

    @Override // th8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // th8
    public final void r0(int i, ArrayList arrayList) {
        m91.a(i, arrayList, true);
    }

    @Override // th8
    public final boolean v() {
        return false;
    }

    @Override // th8
    public final boolean y0() {
        return true;
    }

    @Override // th8
    public final boolean z0() {
        return true;
    }

    @Override // th8
    public final void M(View view) {
    }

    @Override // th8
    public final void Q(xh8 xh8Var) {
    }

    @Override // th8
    public final void S() {
    }

    @Override // th8
    public final void U(float f) {
    }

    @Override // th8
    public final void b() {
    }

    @Override // th8
    public final void g(long j) {
    }

    @Override // th8
    public final void j() {
    }

    @Override // th8
    public final void n0() {
    }

    @Override // th8
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
