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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lf5 implements dl8 {
    public static lf5 e;
    public gl8 a;
    public if5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, qe2 qe2Var) {
        ob5 ob5Var;
        ArrayList arrayList = qe2Var.f;
        ArrayList arrayList2 = new ArrayList();
        td5 td5Var = td5.o5;
        re2 re2Var = null;
        if (td5Var != null && (ob5Var = td5Var.P3) != null && ob5Var.b) {
            re2Var = ob5Var.e;
        }
        if (re2Var != null && c(qe2Var, re2Var, j)) {
            arrayList2.add(re2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            re2 re2Var2 = (re2) arrayList.get(i);
            if (re2Var2 != re2Var && c(qe2Var, re2Var2, j)) {
                arrayList2.add(re2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(qe2 qe2Var, re2 re2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (re2Var == qe2Var.z || (groupCallParticipant = re2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long C1 = k97.C1(groupCallParticipant.peer);
        if (C1 == j || qe2Var.d.f(C1) == null) {
            return false;
        }
        boolean z = re2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = re2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void d() {
        gl8 gl8Var;
        lf5 lf5Var = e;
        if (lf5Var == null || (gl8Var = lf5Var.a) == null || !gl8Var.f()) {
            return;
        }
        af5 af5Var = af5.f0;
        gl8 gl8Var2 = e.a;
        boolean z = false;
        ?? r4 = af5Var != null ? 1 : 0;
        if (af5Var != null && af5Var.r) {
            z = true;
        }
        byte b = gl8Var2.c;
        if (b != 3) {
            gl8Var2.g = r4;
            gl8Var2.h = z;
            if (b == 2) {
                gl8Var2.d = r4;
            } else {
                gl8Var2.c = r4;
            }
            gl8Var2.b.d();
        }
    }

    public static void e() {
        my9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            lf5 lf5Var = e;
            if (lf5Var != null) {
                e = null;
                gl8 gl8Var = lf5Var.a;
                if (gl8Var != null) {
                    lf5Var.a = null;
                    gl8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        lf5 lf5Var2 = e;
        if (lf5Var2 == null) {
            lf5Var2 = new lf5();
            lf5Var2.c = 1.0f;
            e = lf5Var2;
        }
        gl8 gl8Var2 = lf5Var2.a;
        if (gl8Var2 == null || !gl8Var2.f()) {
            e.a = ke3.b().h(e);
            d();
        }
        lf5 lf5Var3 = e;
        if (lf5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            qe2 qe2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && qe2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), qe2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    re2 re2Var = (re2) a.get(i);
                    float f = re2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = re2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = re2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(lf5Var3.d)) {
                    lf5Var3.d = sb2;
                    lf5Var3.c = s2f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // dl8
    public final boolean A() {
        return false;
    }

    @Override // dl8
    public final void A0(int i, ArrayList arrayList) {
        qa1.a(i, arrayList, true);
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
        qa1.b(i, true);
        ul.f3(new no3((byte) 16), 300L);
    }

    @Override // dl8
    public final void N(Rect rect) {
        rect.setEmpty();
    }

    @Override // dl8
    public final View O(LaunchActivity launchActivity) {
        return new if5(this, launchActivity);
    }

    @Override // dl8
    public final void P(View view) {
        ((if5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // dl8
    public final View T() {
        return null;
    }

    @Override // dl8
    public final boolean U() {
        return td5.o5 != null && td5.p5;
    }

    @Override // dl8
    public final int W() {
        return 0;
    }

    @Override // dl8
    public final int Z() {
        if5 if5Var = this.b;
        return Math.round((if5Var != null ? if5Var.n : this.c) * 1000.0f);
    }

    @Override // dl8
    public final boolean d0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        qe2 qe2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || qe2Var == null || sharedInstance.isHangingUp() || qe2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = qe2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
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
        return true;
    }

    @Override // dl8
    public final void l(View view) {
        qa1.a = false;
        ((if5) view).h();
        if5 if5Var = this.b;
        if (if5Var == view) {
            this.c = if5Var.n;
            this.b = null;
        }
        td5 td5Var = td5.o5;
        if (td5Var != null) {
            if (td5Var.getWindow() != null) {
                td5Var.getWindow().getDecorView().setVisibility(0);
            }
            td5Var.i1();
        }
        af5.k(view.getContext());
    }

    @Override // dl8
    public final void m0() {
        this.a = null;
        td5 td5Var = td5.o5;
        if (td5Var != null && td5Var.getWindow() != null) {
            td5Var.getWindow().getDecorView().setVisibility(0);
        }
        ul.e3(new no3((byte) 16));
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
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        qa1.a = z;
        this.b = (if5) view;
        td5 td5Var = td5.o5;
        if (td5Var != null) {
            td5Var.h1();
            if (td5Var.getWindow() != null) {
                td5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        if5 if5Var = this.b;
        if (!if5Var.w) {
            if5Var.w = true;
            if5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            if5Var.H = qa1.c();
            if5Var.f.a();
            if5Var.i(true);
            ul.f3(if5Var.J, 250L);
        }
        af5.k(view.getContext());
    }

    @Override // dl8
    public final int x0() {
        return 1000;
    }

    @Override // dl8
    public final float y0() {
        return 0.0f;
    }

    @Override // dl8
    public final void S(View view) {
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
