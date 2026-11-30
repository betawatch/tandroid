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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ac5 implements lg8 {
    public static ac5 e;
    public og8 a;
    public xb5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, dd2 dd2Var) {
        d85 d85Var;
        ArrayList arrayList = dd2Var.f;
        ArrayList arrayList2 = new ArrayList();
        ha5 ha5Var = ha5.s5;
        ed2 ed2Var = null;
        if (ha5Var != null && (d85Var = ha5Var.T3) != null && d85Var.b) {
            ed2Var = d85Var.e;
        }
        if (ed2Var != null && c(dd2Var, ed2Var, j)) {
            arrayList2.add(ed2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ed2 ed2Var2 = (ed2) arrayList.get(i);
            if (ed2Var2 != ed2Var && c(dd2Var, ed2Var2, j)) {
                arrayList2.add(ed2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(dd2 dd2Var, ed2 ed2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (ed2Var == dd2Var.z || (groupCallParticipant = ed2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long B1 = y57.B1(groupCallParticipant.peer);
        if (B1 == j || dd2Var.d.f(B1) == null) {
            return false;
        }
        boolean z = ed2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = ed2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void d() {
        og8 og8Var;
        ac5 ac5Var = e;
        if (ac5Var == null || (og8Var = ac5Var.a) == null || !og8Var.f()) {
            return;
        }
        pb5 pb5Var = pb5.f0;
        og8 og8Var2 = e.a;
        boolean z = false;
        ?? r4 = pb5Var != null ? 1 : 0;
        if (pb5Var != null && pb5Var.r) {
            z = true;
        }
        byte b = og8Var2.c;
        if (b != 3) {
            og8Var2.g = r4;
            og8Var2.h = z;
            if (b == 2) {
                og8Var2.d = r4;
            } else {
                og8Var2.c = r4;
            }
            og8Var2.b.d();
        }
    }

    public static void e() {
        st9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            ac5 ac5Var = e;
            if (ac5Var != null) {
                e = null;
                og8 og8Var = ac5Var.a;
                if (og8Var != null) {
                    ac5Var.a = null;
                    og8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        ac5 ac5Var2 = e;
        if (ac5Var2 == null) {
            ac5Var2 = new ac5();
            ac5Var2.c = 1.0f;
            e = ac5Var2;
        }
        og8 og8Var2 = ac5Var2.a;
        if (og8Var2 == null || !og8Var2.f()) {
            e.a = oc3.b().k(e);
            d();
        }
        ac5 ac5Var3 = e;
        if (ac5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            dd2 dd2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && dd2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), dd2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    ed2 ed2Var = (ed2) a.get(i);
                    float f = ed2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = ed2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = ed2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(ac5Var3.d)) {
                    ac5Var3.d = sb2;
                    ac5Var3.c = uwe.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // lg8
    public final boolean A0() {
        return true;
    }

    @Override // lg8
    public final boolean E() {
        return true;
    }

    @Override // lg8
    public final boolean E0() {
        return true;
    }

    @Override // lg8
    public final boolean G(boolean z, float f, n1a n1aVar) {
        return false;
    }

    @Override // lg8
    public final void G0(int i) {
        m91.b(i, true);
        gl.e3(new tm3((byte) 16), 300L);
    }

    @Override // lg8
    public final boolean H() {
        return false;
    }

    @Override // lg8
    public final void J(Rect rect) {
        rect.setEmpty();
    }

    @Override // lg8
    public final View K(LaunchActivity launchActivity) {
        return new xb5(this, launchActivity);
    }

    @Override // lg8
    public final void L(View view) {
        ((xb5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // lg8
    public final View P() {
        return null;
    }

    @Override // lg8
    public final boolean Q() {
        return ha5.s5 != null && ha5.t5;
    }

    @Override // lg8
    public final int S() {
        return 0;
    }

    @Override // lg8
    public final int U() {
        xb5 xb5Var = this.b;
        return Math.round((xb5Var != null ? xb5Var.n : this.c) * 1000.0f);
    }

    @Override // lg8
    public final boolean X() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        dd2 dd2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || dd2Var == null || sharedInstance.isHangingUp() || dd2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = dd2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
    }

    @Override // lg8
    public final boolean Y() {
        return false;
    }

    @Override // lg8
    public final fi8 a0() {
        return null;
    }

    @Override // lg8
    public final boolean d0() {
        return true;
    }

    @Override // lg8
    public final void g0() {
        this.a = null;
        ha5 ha5Var = ha5.s5;
        if (ha5Var != null && ha5Var.getWindow() != null) {
            ha5Var.getWindow().getDecorView().setVisibility(0);
        }
        gl.d3(new tm3((byte) 16));
    }

    @Override // lg8
    public final long getDuration() {
        return 0L;
    }

    @Override // lg8
    public final boolean i() {
        return true;
    }

    @Override // lg8
    public final long k() {
        return 0L;
    }

    @Override // lg8
    public final void l(View view) {
        m91.a = false;
        ((xb5) view).h();
        xb5 xb5Var = this.b;
        if (xb5Var == view) {
            this.c = xb5Var.n;
            this.b = null;
        }
        ha5 ha5Var = ha5.s5;
        if (ha5Var != null) {
            if (ha5Var.getWindow() != null) {
                ha5Var.getWindow().getDecorView().setVisibility(0);
            }
            ha5Var.o1();
        }
        pb5.k(view.getContext());
    }

    @Override // lg8
    public final void o0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        m91.a = z;
        this.b = (xb5) view;
        ha5 ha5Var = ha5.s5;
        if (ha5Var != null) {
            ha5Var.n1();
            if (ha5Var.getWindow() != null) {
                ha5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        xb5 xb5Var = this.b;
        if (!xb5Var.w) {
            xb5Var.w = true;
            xb5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            xb5Var.H = m91.c();
            xb5Var.f.a();
            xb5Var.i(true);
            gl.e3(xb5Var.J, 250L);
        }
        pb5.k(view.getContext());
    }

    @Override // lg8
    public final int q() {
        return 10;
    }

    @Override // lg8
    public final int q0() {
        return 1000;
    }

    @Override // lg8
    public final float r0() {
        return 0.0f;
    }

    @Override // lg8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // lg8
    public final void u0(int i, ArrayList arrayList) {
        m91.a(i, arrayList, true);
    }

    @Override // lg8
    public final boolean v() {
        return false;
    }

    @Override // lg8
    public final void T() {
    }

    @Override // lg8
    public final void b() {
    }

    @Override // lg8
    public final void j() {
    }

    @Override // lg8
    public final void p0() {
    }

    @Override // lg8
    public final void N(View view) {
    }

    @Override // lg8
    public final void R(pg8 pg8Var) {
    }

    @Override // lg8
    public final void V(float f) {
    }

    @Override // lg8
    public final void g(long j) {
    }

    @Override // lg8
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
