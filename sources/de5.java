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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class de5 implements xi8 {
    public static de5 e;
    public aj8 a;
    public ae5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, yd2 yd2Var) {
        fa5 fa5Var;
        ArrayList arrayList = yd2Var.f;
        ArrayList arrayList2 = new ArrayList();
        jc5 jc5Var = jc5.o5;
        zd2 zd2Var = null;
        if (jc5Var != null && (fa5Var = jc5Var.P3) != null && fa5Var.b) {
            zd2Var = fa5Var.e;
        }
        if (zd2Var != null && c(yd2Var, zd2Var, j)) {
            arrayList2.add(zd2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            zd2 zd2Var2 = (zd2) arrayList.get(i);
            if (zd2Var2 != zd2Var && c(yd2Var, zd2Var2, j)) {
                arrayList2.add(zd2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(yd2 yd2Var, zd2 zd2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (zd2Var == yd2Var.z || (groupCallParticipant = zd2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long B1 = a87.B1(groupCallParticipant.peer);
        if (B1 == j || yd2Var.d.f(B1) == null) {
            return false;
        }
        boolean z = zd2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = zd2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void e() {
        aj8 aj8Var;
        de5 de5Var = e;
        if (de5Var == null || (aj8Var = de5Var.a) == null || !aj8Var.f()) {
            return;
        }
        sd5 sd5Var = sd5.f0;
        aj8 aj8Var2 = e.a;
        boolean z = false;
        ?? r4 = sd5Var != null ? 1 : 0;
        if (sd5Var != null && sd5Var.r) {
            z = true;
        }
        byte b = aj8Var2.c;
        if (b != 3) {
            aj8Var2.g = r4;
            aj8Var2.h = z;
            if (b == 2) {
                aj8Var2.d = r4;
            } else {
                aj8Var2.c = r4;
            }
            aj8Var2.b.d();
        }
    }

    public static void f() {
        cw9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            de5 de5Var = e;
            if (de5Var != null) {
                e = null;
                aj8 aj8Var = de5Var.a;
                if (aj8Var != null) {
                    de5Var.a = null;
                    aj8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        de5 de5Var2 = e;
        if (de5Var2 == null) {
            de5Var2 = new de5();
            de5Var2.c = 1.0f;
            e = de5Var2;
        }
        aj8 aj8Var2 = de5Var2.a;
        if (aj8Var2 == null || !aj8Var2.f()) {
            e.a = ld3.b().h(e);
            e();
        }
        de5 de5Var3 = e;
        if (de5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            yd2 yd2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && yd2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), yd2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    zd2 zd2Var = (zd2) a.get(i);
                    float f = zd2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = zd2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = zd2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(de5Var3.d)) {
                    de5Var3.d = sb2;
                    de5Var3.c = zze.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // xi8
    public final boolean B() {
        return true;
    }

    @Override // xi8
    public final boolean B0() {
        return true;
    }

    @Override // xi8
    public final boolean C(boolean z, float f, w3a w3aVar) {
        return false;
    }

    @Override // xi8
    public final boolean D() {
        return false;
    }

    @Override // xi8
    public final void D0(int i) {
        y91.b(i, true);
        gl.e3(new pn3((byte) 16), 300L);
    }

    @Override // xi8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // xi8
    public final View F(LaunchActivity launchActivity) {
        return new ae5(this, launchActivity);
    }

    @Override // xi8
    public final void G(View view) {
        ((ae5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // xi8
    public final View L() {
        return null;
    }

    @Override // xi8
    public final boolean M() {
        return jc5.o5 != null && jc5.p5;
    }

    @Override // xi8
    public final int O() {
        return 0;
    }

    @Override // xi8
    public final int R() {
        ae5 ae5Var = this.b;
        return Math.round((ae5Var != null ? ae5Var.n : this.c) * 1000.0f);
    }

    @Override // xi8
    public final boolean T() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        yd2 yd2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || yd2Var == null || sharedInstance.isHangingUp() || yd2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = yd2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
    }

    @Override // xi8
    public final boolean U() {
        return false;
    }

    @Override // xi8
    public final rk8 Y() {
        return null;
    }

    @Override // xi8
    public final boolean b0() {
        return true;
    }

    @Override // xi8
    public final void d0() {
        this.a = null;
        jc5 jc5Var = jc5.o5;
        if (jc5Var != null && jc5Var.getWindow() != null) {
            jc5Var.getWindow().getDecorView().setVisibility(0);
        }
        gl.d3(new pn3((byte) 16));
    }

    @Override // xi8
    public final boolean g() {
        return true;
    }

    @Override // xi8
    public final void g0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        y91.a = z;
        this.b = (ae5) view;
        jc5 jc5Var = jc5.o5;
        if (jc5Var != null) {
            jc5Var.h1();
            if (jc5Var.getWindow() != null) {
                jc5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        ae5 ae5Var = this.b;
        if (!ae5Var.w) {
            ae5Var.w = true;
            ae5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            ae5Var.H = y91.c();
            ae5Var.f.a();
            ae5Var.i(true);
            gl.e3(ae5Var.J, 250L);
        }
        sd5.k(view.getContext());
    }

    @Override // xi8
    public final long getDuration() {
        return 0L;
    }

    @Override // xi8
    public final long k() {
        return 0L;
    }

    @Override // xi8
    public final void l(View view) {
        y91.a = false;
        ((ae5) view).h();
        ae5 ae5Var = this.b;
        if (ae5Var == view) {
            this.c = ae5Var.n;
            this.b = null;
        }
        jc5 jc5Var = jc5.o5;
        if (jc5Var != null) {
            if (jc5Var.getWindow() != null) {
                jc5Var.getWindow().getDecorView().setVisibility(0);
            }
            jc5Var.i1();
        }
        sd5.k(view.getContext());
    }

    @Override // xi8
    public final int n0() {
        return 1000;
    }

    @Override // xi8
    public final float o0() {
        return 0.0f;
    }

    @Override // xi8
    public final int p() {
        return 10;
    }

    @Override // xi8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // xi8
    public final void t0(int i, ArrayList arrayList) {
        y91.a(i, arrayList, true);
    }

    @Override // xi8
    public final boolean u() {
        return false;
    }

    @Override // xi8
    public final boolean y0() {
        return true;
    }

    @Override // xi8
    public final void K(View view) {
    }

    @Override // xi8
    public final void N(bj8 bj8Var) {
    }

    @Override // xi8
    public final void Q() {
    }

    @Override // xi8
    public final void S(float f) {
    }

    @Override // xi8
    public final void b() {
    }

    @Override // xi8
    public final void d(long j) {
    }

    @Override // xi8
    public final void j() {
    }

    @Override // xi8
    public final void m0() {
    }

    @Override // xi8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
