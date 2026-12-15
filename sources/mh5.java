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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mh5 implements dn8 {
    public static mh5 e;
    public gn8 a;
    public jh5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, ze2 ze2Var) {
        qd5 qd5Var;
        ArrayList arrayList = ze2Var.f;
        ArrayList arrayList2 = new ArrayList();
        uf5 uf5Var = uf5.o5;
        af2 af2Var = null;
        if (uf5Var != null && (qd5Var = uf5Var.P3) != null && qd5Var.b) {
            af2Var = qd5Var.e;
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
        long C1 = ab7.C1(groupCallParticipant.peer);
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
        gn8 gn8Var;
        mh5 mh5Var = e;
        if (mh5Var == null || (gn8Var = mh5Var.a) == null || !gn8Var.f()) {
            return;
        }
        ch5 ch5Var = ch5.f0;
        gn8 gn8Var2 = e.a;
        boolean z = false;
        ?? r4 = ch5Var != null ? 1 : 0;
        if (ch5Var != null && ch5Var.r) {
            z = true;
        }
        byte b = gn8Var2.c;
        if (b != 3) {
            gn8Var2.g = r4;
            gn8Var2.h = z;
            if (b == 2) {
                gn8Var2.d = r4;
            } else {
                gn8Var2.c = r4;
            }
            gn8Var2.b.d();
        }
    }

    public static void d() {
        g0a.i();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            mh5 mh5Var = e;
            if (mh5Var != null) {
                e = null;
                gn8 gn8Var = mh5Var.a;
                if (gn8Var != null) {
                    mh5Var.a = null;
                    gn8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        mh5 mh5Var2 = e;
        if (mh5Var2 == null) {
            mh5Var2 = new mh5();
            mh5Var2.c = 1.0f;
            e = mh5Var2;
        }
        gn8 gn8Var2 = mh5Var2.a;
        if (gn8Var2 == null || !gn8Var2.f()) {
            e.a = bf3.c().k(e);
            c();
        }
        mh5 mh5Var3 = e;
        if (mh5Var3.b == null) {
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
                if (!sb2.equals(mh5Var3.d)) {
                    mh5Var3.d = sb2;
                    mh5Var3.c = i5f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // dn8
    public final boolean C2() {
        return true;
    }

    @Override // dn8
    public final void D2(int i) {
        ya1.b(i, true);
        bm.g3(new fp3((byte) 15), 300L);
    }

    @Override // dn8
    public final View E0() {
        return null;
    }

    @Override // dn8
    public final boolean F() {
        return false;
    }

    @Override // dn8
    public final boolean J0() {
        return uf5.o5 != null && uf5.p5;
    }

    @Override // dn8
    public final void K1(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ya1.a = z;
        this.b = (jh5) view;
        uf5 uf5Var = uf5.o5;
        if (uf5Var != null) {
            uf5Var.h1();
            if (uf5Var.getWindow() != null) {
                uf5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        jh5 jh5Var = this.b;
        if (!jh5Var.w) {
            jh5Var.w = true;
            jh5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            jh5Var.H = ya1.c();
            jh5Var.f.a();
            jh5Var.i(true);
            bm.g3(jh5Var.J, 250L);
        }
        ch5.k(view.getContext());
    }

    @Override // dn8
    public final int L0() {
        return 0;
    }

    @Override // dn8
    public final int R1() {
        return 1000;
    }

    @Override // dn8
    public final boolean S() {
        return true;
    }

    @Override // dn8
    public final boolean T(boolean z, float f, a8a a8aVar) {
        return false;
    }

    @Override // dn8
    public final boolean U() {
        return false;
    }

    @Override // dn8
    public final int U0() {
        jh5 jh5Var = this.b;
        return Math.round((jh5Var != null ? jh5Var.n : this.c) * 1000.0f);
    }

    @Override // dn8
    public final float Z1() {
        return 0.0f;
    }

    @Override // dn8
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

    @Override // dn8
    public final boolean g1() {
        return false;
    }

    @Override // dn8
    public final long getDuration() {
        return 0L;
    }

    @Override // dn8
    public final boolean k() {
        return true;
    }

    @Override // dn8
    public final xo8 m1() {
        return null;
    }

    @Override // dn8
    public final void m2(int i, ArrayList arrayList) {
        ya1.a(i, arrayList, true);
    }

    @Override // dn8
    public final long n() {
        return 0L;
    }

    @Override // dn8
    public final void o(View view) {
        ya1.a = false;
        ((jh5) view).h();
        jh5 jh5Var = this.b;
        if (jh5Var == view) {
            this.c = jh5Var.n;
            this.b = null;
        }
        uf5 uf5Var = uf5.o5;
        if (uf5Var != null) {
            if (uf5Var.getWindow() != null) {
                uf5Var.getWindow().getDecorView().setVisibility(0);
            }
            uf5Var.i1();
        }
        ch5.k(view.getContext());
    }

    @Override // dn8
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override // dn8
    public final View r0(LaunchActivity launchActivity) {
        return new jh5(this, launchActivity);
    }

    @Override // dn8
    public final boolean r1() {
        return true;
    }

    @Override // dn8
    public final void s0(View view) {
        ((jh5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // dn8
    public final int v() {
        return 10;
    }

    @Override // dn8
    public final void v1() {
        this.a = null;
        uf5 uf5Var = uf5.o5;
        if (uf5Var != null && uf5Var.getWindow() != null) {
            uf5Var.getWindow().getDecorView().setVisibility(0);
        }
        bm.f3(new fp3((byte) 15));
    }

    @Override // dn8
    public final boolean v2() {
        return true;
    }

    @Override // dn8
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // dn8
    public final void A0(View view) {
    }

    @Override // dn8
    public final void K0(hn8 hn8Var) {
    }

    @Override // dn8
    public final void O1() {
    }

    @Override // dn8
    public final void P0() {
    }

    @Override // dn8
    public final void W0(float f) {
    }

    @Override // dn8
    public final void f() {
    }

    @Override // dn8
    public final void g(long j) {
    }

    @Override // dn8
    public final void l() {
    }

    @Override // dn8
    public final void p2(Canvas canvas, int i, int i2) {
    }
}
