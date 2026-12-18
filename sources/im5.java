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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class im5 implements wt8 {
    public static im5 e;
    public zt8 a;
    public fm5 b;
    public float c;
    public String d;

    public static ArrayList b(long j, bg2 bg2Var) {
        mi5 mi5Var;
        ArrayList arrayList = bg2Var.f;
        ArrayList arrayList2 = new ArrayList();
        rk5 rk5Var = rk5.r5;
        cg2 cg2Var = null;
        if (rk5Var != null && (mi5Var = rk5Var.S3) != null && mi5Var.b) {
            cg2Var = mi5Var.e;
        }
        if (cg2Var != null && d(bg2Var, cg2Var, j)) {
            arrayList2.add(cg2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            cg2 cg2Var2 = (cg2) arrayList.get(i);
            if (cg2Var2 != cg2Var && d(bg2Var, cg2Var2, j)) {
                arrayList2.add(cg2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean d(bg2 bg2Var, cg2 cg2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (cg2Var == bg2Var.z || (groupCallParticipant = cg2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long C1 = ug7.C1(groupCallParticipant.peer);
        if (C1 == j || bg2Var.d.f(C1) == null) {
            return false;
        }
        boolean z = cg2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = cg2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void e() {
        zt8 zt8Var;
        im5 im5Var = e;
        if (im5Var == null || (zt8Var = im5Var.a) == null || !zt8Var.f()) {
            return;
        }
        yl5 yl5Var = yl5.i0;
        zt8 zt8Var2 = e.a;
        boolean z = false;
        ?? r4 = yl5Var != null ? 1 : 0;
        if (yl5Var != null && yl5Var.r) {
            z = true;
        }
        byte b = zt8Var2.c;
        if (b != 3) {
            zt8Var2.g = r4;
            zt8Var2.h = z;
            if (b == 2) {
                zt8Var2.d = r4;
            } else {
                zt8Var2.c = r4;
            }
            zt8Var2.b.d();
        }
    }

    public static void f() {
        v7a.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            im5 im5Var = e;
            if (im5Var != null) {
                e = null;
                zt8 zt8Var = im5Var.a;
                if (zt8Var != null) {
                    im5Var.a = null;
                    zt8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        im5 im5Var2 = e;
        if (im5Var2 == null) {
            im5Var2 = new im5();
            im5Var2.c = 1.0f;
            e = im5Var2;
        }
        zt8 zt8Var2 = im5Var2.a;
        if (zt8Var2 == null || !zt8Var2.f()) {
            e.a = vg3.c().h(e);
            e();
        }
        im5 im5Var3 = e;
        if (im5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            bg2 bg2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && bg2Var != null) {
                ArrayList b = b(sharedInstance2.getSelfId(), bg2Var);
                int max = Math.max(1, b.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < b.size(); i++) {
                    cg2 cg2Var = (cg2) b.get(i);
                    float f = cg2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = cg2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = cg2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(im5Var3.d)) {
                    im5Var3.d = sb2;
                    im5Var3.c = cgf.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // wt8
    public final boolean A() {
        return false;
    }

    @Override // wt8
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    @Override // wt8
    public final View E(LaunchActivity launchActivity) {
        return new fm5(this, launchActivity);
    }

    @Override // wt8
    public final void G(View view) {
        ((fm5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // wt8
    public final boolean I() {
        return false;
    }

    @Override // wt8
    public final View L() {
        return null;
    }

    @Override // wt8
    public final boolean M() {
        return rk5.r5 != null && rk5.s5;
    }

    @Override // wt8
    public final int Q() {
        return 0;
    }

    @Override // wt8
    public final int V() {
        fm5 fm5Var = this.b;
        return Math.round((fm5Var != null ? fm5Var.n : this.c) * 1000.0f);
    }

    @Override // wt8
    public final boolean X() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        bg2 bg2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || bg2Var == null || sharedInstance.isHangingUp() || bg2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = bg2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
    }

    @Override // wt8
    public final boolean Y() {
        return false;
    }

    @Override // wt8
    public final rv8 Z() {
        return null;
    }

    @Override // wt8
    public final boolean a0() {
        return true;
    }

    @Override // wt8
    public final void e0() {
        this.a = null;
        rk5 rk5Var = rk5.r5;
        if (rk5Var != null && rk5Var.getWindow() != null) {
            rk5Var.getWindow().getDecorView().setVisibility(0);
        }
        cm.f3(new ur3((byte) 15));
    }

    @Override // wt8
    public final void f0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        pb1.a = z;
        this.b = (fm5) view;
        rk5 rk5Var = rk5.r5;
        if (rk5Var != null) {
            rk5Var.h1();
            if (rk5Var.getWindow() != null) {
                rk5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        fm5 fm5Var = this.b;
        if (!fm5Var.w) {
            fm5Var.w = true;
            fm5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            fm5Var.K = pb1.c();
            fm5Var.f.a();
            fm5Var.i(true);
            cm.g3(fm5Var.M, 250L);
        }
        yl5.k(view.getContext());
    }

    @Override // wt8
    public final boolean g() {
        return true;
    }

    @Override // wt8
    public final long getDuration() {
        return 0L;
    }

    @Override // wt8
    public final int i0() {
        return 1000;
    }

    @Override // wt8
    public final long k() {
        return 0L;
    }

    @Override // wt8
    public final void l(View view) {
        pb1.a = false;
        ((fm5) view).h();
        fm5 fm5Var = this.b;
        if (fm5Var == view) {
            this.c = fm5Var.n;
            this.b = null;
        }
        rk5 rk5Var = rk5.r5;
        if (rk5Var != null) {
            if (rk5Var.getWindow() != null) {
                rk5Var.getWindow().getDecorView().setVisibility(0);
            }
            rk5Var.i1();
        }
        yl5.k(view.getContext());
    }

    @Override // wt8
    public final a5a o0() {
        return null;
    }

    @Override // wt8
    public final int p() {
        return 10;
    }

    @Override // wt8
    public final float p0() {
        return 0.0f;
    }

    @Override // wt8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // wt8
    public final void q0(int i, ArrayList arrayList) {
        pb1.a(i, arrayList, true);
    }

    @Override // wt8
    public final boolean s() {
        return false;
    }

    @Override // wt8
    public final boolean t() {
        return true;
    }

    @Override // wt8
    public final boolean u0() {
        return false;
    }

    @Override // wt8
    public final boolean x0() {
        return true;
    }

    @Override // wt8
    public final boolean y(boolean z, float f, vfa vfaVar) {
        return false;
    }

    @Override // wt8
    public final boolean y0() {
        return true;
    }

    @Override // wt8
    public final void z0(int i) {
        pb1.b(i, true);
        cm.g3(new ur3((byte) 15), 300L);
    }

    @Override // wt8
    public final void T() {
    }

    @Override // wt8
    public final void a() {
    }

    @Override // wt8
    public final void h0() {
    }

    @Override // wt8
    public final void i() {
    }

    @Override // wt8
    public final void J(View view) {
    }

    @Override // wt8
    public final void P(au8 au8Var) {
    }

    @Override // wt8
    public final void W(float f) {
    }

    @Override // wt8
    public final void c(long j) {
    }

    @Override // wt8
    public final void t0(Canvas canvas, int i, int i2) {
    }
}
