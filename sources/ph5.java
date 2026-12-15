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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ph5 implements gn8 {
    public static ph5 e;
    public jn8 a;
    public mh5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, ze2 ze2Var) {
        td5 td5Var;
        ArrayList arrayList = ze2Var.f;
        ArrayList arrayList2 = new ArrayList();
        xf5 xf5Var = xf5.o5;
        af2 af2Var = null;
        if (xf5Var != null && (td5Var = xf5Var.P3) != null && td5Var.b) {
            af2Var = td5Var.e;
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
        long C1 = db7.C1(groupCallParticipant.peer);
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
        jn8 jn8Var;
        ph5 ph5Var = e;
        if (ph5Var == null || (jn8Var = ph5Var.a) == null || !jn8Var.f()) {
            return;
        }
        fh5 fh5Var = fh5.f0;
        jn8 jn8Var2 = e.a;
        boolean z = false;
        ?? r4 = fh5Var != null ? 1 : 0;
        if (fh5Var != null && fh5Var.r) {
            z = true;
        }
        byte b = jn8Var2.c;
        if (b != 3) {
            jn8Var2.g = r4;
            jn8Var2.h = z;
            if (b == 2) {
                jn8Var2.d = r4;
            } else {
                jn8Var2.c = r4;
            }
            jn8Var2.b.d();
        }
    }

    public static void d() {
        j0a.i();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            ph5 ph5Var = e;
            if (ph5Var != null) {
                e = null;
                jn8 jn8Var = ph5Var.a;
                if (jn8Var != null) {
                    ph5Var.a = null;
                    jn8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        ph5 ph5Var2 = e;
        if (ph5Var2 == null) {
            ph5Var2 = new ph5();
            ph5Var2.c = 1.0f;
            e = ph5Var2;
        }
        jn8 jn8Var2 = ph5Var2.a;
        if (jn8Var2 == null || !jn8Var2.f()) {
            e.a = bf3.c().k(e);
            c();
        }
        ph5 ph5Var3 = e;
        if (ph5Var3.b == null) {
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
                if (!sb2.equals(ph5Var3.d)) {
                    ph5Var3.d = sb2;
                    ph5Var3.c = m5f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // gn8
    public final boolean C2() {
        return true;
    }

    @Override // gn8
    public final void D2(int i) {
        ya1.b(i, true);
        bm.g3(new fp3((byte) 15), 300L);
    }

    @Override // gn8
    public final View E0() {
        return null;
    }

    @Override // gn8
    public final boolean F() {
        return false;
    }

    @Override // gn8
    public final boolean J0() {
        return xf5.o5 != null && xf5.p5;
    }

    @Override // gn8
    public final void K1(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ya1.a = z;
        this.b = (mh5) view;
        xf5 xf5Var = xf5.o5;
        if (xf5Var != null) {
            xf5Var.h1();
            if (xf5Var.getWindow() != null) {
                xf5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        mh5 mh5Var = this.b;
        if (!mh5Var.w) {
            mh5Var.w = true;
            mh5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            mh5Var.H = ya1.c();
            mh5Var.f.a();
            mh5Var.i(true);
            bm.g3(mh5Var.J, 250L);
        }
        fh5.k(view.getContext());
    }

    @Override // gn8
    public final int L0() {
        return 0;
    }

    @Override // gn8
    public final int R1() {
        return 1000;
    }

    @Override // gn8
    public final boolean S() {
        return true;
    }

    @Override // gn8
    public final boolean T(boolean z, float f, d8a d8aVar) {
        return false;
    }

    @Override // gn8
    public final boolean U() {
        return false;
    }

    @Override // gn8
    public final int U0() {
        mh5 mh5Var = this.b;
        return Math.round((mh5Var != null ? mh5Var.n : this.c) * 1000.0f);
    }

    @Override // gn8
    public final float Z1() {
        return 0.0f;
    }

    @Override // gn8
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

    @Override // gn8
    public final boolean g1() {
        return false;
    }

    @Override // gn8
    public final long getDuration() {
        return 0L;
    }

    @Override // gn8
    public final boolean k() {
        return true;
    }

    @Override // gn8
    public final ap8 m1() {
        return null;
    }

    @Override // gn8
    public final void m2(int i, ArrayList arrayList) {
        ya1.a(i, arrayList, true);
    }

    @Override // gn8
    public final long n() {
        return 0L;
    }

    @Override // gn8
    public final void o(View view) {
        ya1.a = false;
        ((mh5) view).h();
        mh5 mh5Var = this.b;
        if (mh5Var == view) {
            this.c = mh5Var.n;
            this.b = null;
        }
        xf5 xf5Var = xf5.o5;
        if (xf5Var != null) {
            if (xf5Var.getWindow() != null) {
                xf5Var.getWindow().getDecorView().setVisibility(0);
            }
            xf5Var.i1();
        }
        fh5.k(view.getContext());
    }

    @Override // gn8
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override // gn8
    public final View r0(LaunchActivity launchActivity) {
        return new mh5(this, launchActivity);
    }

    @Override // gn8
    public final boolean r1() {
        return true;
    }

    @Override // gn8
    public final void s0(View view) {
        ((mh5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // gn8
    public final int v() {
        return 10;
    }

    @Override // gn8
    public final void v1() {
        this.a = null;
        xf5 xf5Var = xf5.o5;
        if (xf5Var != null && xf5Var.getWindow() != null) {
            xf5Var.getWindow().getDecorView().setVisibility(0);
        }
        bm.f3(new fp3((byte) 15));
    }

    @Override // gn8
    public final boolean v2() {
        return true;
    }

    @Override // gn8
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // gn8
    public final void A0(View view) {
    }

    @Override // gn8
    public final void K0(kn8 kn8Var) {
    }

    @Override // gn8
    public final void O1() {
    }

    @Override // gn8
    public final void P0() {
    }

    @Override // gn8
    public final void W0(float f) {
    }

    @Override // gn8
    public final void f() {
    }

    @Override // gn8
    public final void g(long j) {
    }

    @Override // gn8
    public final void l() {
    }

    @Override // gn8
    public final void p2(Canvas canvas, int i, int i2) {
    }
}
