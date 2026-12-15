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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nh5 implements en8 {
    public static nh5 e;
    public hn8 a;
    public kh5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, ze2 ze2Var) {
        rd5 rd5Var;
        ArrayList arrayList = ze2Var.f;
        ArrayList arrayList2 = new ArrayList();
        vf5 vf5Var = vf5.o5;
        af2 af2Var = null;
        if (vf5Var != null && (rd5Var = vf5Var.P3) != null && rd5Var.b) {
            af2Var = rd5Var.e;
        }
        if (af2Var != null && b(ze2Var, af2Var, j)) {
            arrayList2.add(af2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            af2 af2Var2 = (af2) arrayList.get(i);
            if (af2Var2 != af2Var && b(ze2Var, af2Var2, j)) {
                arrayList2.add(af2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean b(ze2 ze2Var, af2 af2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (af2Var == ze2Var.z || (groupCallParticipant = af2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long C1 = bb7.C1(groupCallParticipant.peer);
        if (C1 == j || ze2Var.d.f(C1) == null) {
            return false;
        }
        boolean z = af2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = af2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void c() {
        hn8 hn8Var;
        nh5 nh5Var = e;
        if (nh5Var == null || (hn8Var = nh5Var.a) == null || !hn8Var.f()) {
            return;
        }
        dh5 dh5Var = dh5.f0;
        hn8 hn8Var2 = e.a;
        boolean z = false;
        ?? r4 = dh5Var != null ? 1 : 0;
        if (dh5Var != null && dh5Var.r) {
            z = true;
        }
        byte b = hn8Var2.c;
        if (b != 3) {
            hn8Var2.g = r4;
            hn8Var2.h = z;
            if (b == 2) {
                hn8Var2.d = r4;
            } else {
                hn8Var2.c = r4;
            }
            hn8Var2.b.d();
        }
    }

    public static void d() {
        h0a.i();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            nh5 nh5Var = e;
            if (nh5Var != null) {
                e = null;
                hn8 hn8Var = nh5Var.a;
                if (hn8Var != null) {
                    nh5Var.a = null;
                    hn8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        nh5 nh5Var2 = e;
        if (nh5Var2 == null) {
            nh5Var2 = new nh5();
            nh5Var2.c = 1.0f;
            e = nh5Var2;
        }
        hn8 hn8Var2 = nh5Var2.a;
        if (hn8Var2 == null || !hn8Var2.f()) {
            e.a = bf3.c().k(e);
            c();
        }
        nh5 nh5Var3 = e;
        if (nh5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            ze2 ze2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && ze2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), ze2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    af2 af2Var = (af2) a.get(i);
                    float f = af2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = af2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = af2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(nh5Var3.d)) {
                    nh5Var3.d = sb2;
                    nh5Var3.c = k5f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // en8
    public final boolean C2() {
        return true;
    }

    @Override // en8
    public final void D2(int i) {
        ya1.b(i, true);
        bm.g3(new fp3((byte) 15), 300L);
    }

    @Override // en8
    public final View E0() {
        return null;
    }

    @Override // en8
    public final boolean F() {
        return false;
    }

    @Override // en8
    public final boolean J0() {
        return vf5.o5 != null && vf5.p5;
    }

    @Override // en8
    public final void K1(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ya1.a = z;
        this.b = (kh5) view;
        vf5 vf5Var = vf5.o5;
        if (vf5Var != null) {
            vf5Var.h1();
            if (vf5Var.getWindow() != null) {
                vf5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        kh5 kh5Var = this.b;
        if (!kh5Var.w) {
            kh5Var.w = true;
            kh5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            kh5Var.H = ya1.c();
            kh5Var.f.a();
            kh5Var.i(true);
            bm.g3(kh5Var.J, 250L);
        }
        dh5.k(view.getContext());
    }

    @Override // en8
    public final int L0() {
        return 0;
    }

    @Override // en8
    public final int R1() {
        return 1000;
    }

    @Override // en8
    public final boolean S() {
        return true;
    }

    @Override // en8
    public final boolean T(boolean z, float f, b8a b8aVar) {
        return false;
    }

    @Override // en8
    public final boolean U() {
        return false;
    }

    @Override // en8
    public final int U0() {
        kh5 kh5Var = this.b;
        return Math.round((kh5Var != null ? kh5Var.n : this.c) * 1000.0f);
    }

    @Override // en8
    public final float Z1() {
        return 0.0f;
    }

    @Override // en8
    public final boolean d1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        ze2 ze2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || ze2Var == null || sharedInstance.isHangingUp() || ze2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = ze2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
    }

    @Override // en8
    public final boolean g1() {
        return false;
    }

    @Override // en8
    public final long getDuration() {
        return 0L;
    }

    @Override // en8
    public final boolean k() {
        return true;
    }

    @Override // en8
    public final yo8 m1() {
        return null;
    }

    @Override // en8
    public final void m2(int i, ArrayList arrayList) {
        ya1.a(i, arrayList, true);
    }

    @Override // en8
    public final long n() {
        return 0L;
    }

    @Override // en8
    public final void o(View view) {
        ya1.a = false;
        ((kh5) view).h();
        kh5 kh5Var = this.b;
        if (kh5Var == view) {
            this.c = kh5Var.n;
            this.b = null;
        }
        vf5 vf5Var = vf5.o5;
        if (vf5Var != null) {
            if (vf5Var.getWindow() != null) {
                vf5Var.getWindow().getDecorView().setVisibility(0);
            }
            vf5Var.i1();
        }
        dh5.k(view.getContext());
    }

    @Override // en8
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override // en8
    public final View r0(LaunchActivity launchActivity) {
        return new kh5(this, launchActivity);
    }

    @Override // en8
    public final boolean r1() {
        return true;
    }

    @Override // en8
    public final void s0(View view) {
        ((kh5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // en8
    public final int v() {
        return 10;
    }

    @Override // en8
    public final void v1() {
        this.a = null;
        vf5 vf5Var = vf5.o5;
        if (vf5Var != null && vf5Var.getWindow() != null) {
            vf5Var.getWindow().getDecorView().setVisibility(0);
        }
        bm.f3(new fp3((byte) 15));
    }

    @Override // en8
    public final boolean v2() {
        return true;
    }

    @Override // en8
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // en8
    public final void A0(View view) {
    }

    @Override // en8
    public final void K0(in8 in8Var) {
    }

    @Override // en8
    public final void O1() {
    }

    @Override // en8
    public final void P0() {
    }

    @Override // en8
    public final void W0(float f) {
    }

    @Override // en8
    public final void f() {
    }

    @Override // en8
    public final void g(long j) {
    }

    @Override // en8
    public final void l() {
    }

    @Override // en8
    public final void p2(Canvas canvas, int i, int i2) {
    }
}
