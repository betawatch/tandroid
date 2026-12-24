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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pn5 implements iv8 {
    public static pn5 e;
    public lv8 a;
    public mn5 b;
    public float c;
    public String d;

    public static ArrayList b(long j, fh2 fh2Var) {
        tj5 tj5Var;
        ArrayList arrayList = fh2Var.f;
        ArrayList arrayList2 = new ArrayList();
        yl5 yl5Var = yl5.r5;
        gh2 gh2Var = null;
        if (yl5Var != null && (tj5Var = yl5Var.S3) != null && tj5Var.b) {
            gh2Var = tj5Var.e;
        }
        if (gh2Var != null && d(fh2Var, gh2Var, j)) {
            arrayList2.add(gh2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            gh2 gh2Var2 = (gh2) arrayList.get(i);
            if (gh2Var2 != gh2Var && d(fh2Var, gh2Var2, j)) {
                arrayList2.add(gh2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean d(fh2 fh2Var, gh2 gh2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (gh2Var == fh2Var.z || (groupCallParticipant = gh2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long F1 = fi7.F1(groupCallParticipant.peer);
        if (F1 == j || fh2Var.d.f(F1) == null) {
            return false;
        }
        boolean z = gh2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = gh2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void e() {
        lv8 lv8Var;
        pn5 pn5Var = e;
        if (pn5Var == null || (lv8Var = pn5Var.a) == null || !lv8Var.f()) {
            return;
        }
        fn5 fn5Var = fn5.i0;
        lv8 lv8Var2 = e.a;
        boolean z = false;
        ?? r4 = fn5Var != null ? 1 : 0;
        if (fn5Var != null && fn5Var.r) {
            z = true;
        }
        byte b = lv8Var2.c;
        if (b != 3) {
            lv8Var2.g = r4;
            lv8Var2.h = z;
            if (b == 2) {
                lv8Var2.d = r4;
            } else {
                lv8Var2.c = r4;
            }
            lv8Var2.b.d();
        }
    }

    public static void f() {
        j9a.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            pn5 pn5Var = e;
            if (pn5Var != null) {
                e = null;
                lv8 lv8Var = pn5Var.a;
                if (lv8Var != null) {
                    pn5Var.a = null;
                    lv8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        pn5 pn5Var2 = e;
        if (pn5Var2 == null) {
            pn5Var2 = new pn5();
            pn5Var2.c = 1.0f;
            e = pn5Var2;
        }
        lv8 lv8Var2 = pn5Var2.a;
        if (lv8Var2 == null || !lv8Var2.f()) {
            e.a = zh3.c().h(e);
            e();
        }
        pn5 pn5Var3 = e;
        if (pn5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            fh2 fh2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && fh2Var != null) {
                ArrayList b = b(sharedInstance2.getSelfId(), fh2Var);
                int max = Math.max(1, b.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < b.size(); i++) {
                    gh2 gh2Var = (gh2) b.get(i);
                    float f = gh2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = gh2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = gh2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(pn5Var3.d)) {
                    pn5Var3.d = sb2;
                    pn5Var3.c = pif.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // iv8
    public final boolean A0() {
        return false;
    }

    @Override // iv8
    public final boolean B() {
        return false;
    }

    @Override // iv8
    public final boolean C0() {
        return true;
    }

    @Override // iv8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // iv8
    public final boolean E0() {
        return true;
    }

    @Override // iv8
    public final void F0(int i) {
        oc1.b(i, true);
        cn.h3(new xs3((byte) 15), 300L);
    }

    @Override // iv8
    public final View H(LaunchActivity launchActivity) {
        return new mn5(this, launchActivity);
    }

    @Override // iv8
    public final void I(View view) {
        ((mn5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // iv8
    public final boolean N() {
        return false;
    }

    @Override // iv8
    public final View Q() {
        return null;
    }

    @Override // iv8
    public final boolean R() {
        return yl5.r5 != null && yl5.s5;
    }

    @Override // iv8
    public final int T() {
        return 0;
    }

    @Override // iv8
    public final int Y() {
        mn5 mn5Var = this.b;
        return Math.round((mn5Var != null ? mn5Var.n : this.c) * 1000.0f);
    }

    @Override // iv8
    public final boolean a0() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        fh2 fh2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || fh2Var == null || sharedInstance.isHangingUp() || fh2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = fh2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
    }

    @Override // iv8
    public final boolean b0() {
        return false;
    }

    @Override // iv8
    public final ex8 c0() {
        return null;
    }

    @Override // iv8
    public final boolean d0() {
        return true;
    }

    @Override // iv8
    public final boolean g() {
        return true;
    }

    @Override // iv8
    public final long getDuration() {
        return 0L;
    }

    @Override // iv8
    public final void h0() {
        this.a = null;
        yl5 yl5Var = yl5.r5;
        if (yl5Var != null && yl5Var.getWindow() != null) {
            yl5Var.getWindow().getDecorView().setVisibility(0);
        }
        cn.g3(new xs3((byte) 15));
    }

    @Override // iv8
    public final void j0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        oc1.a = z;
        this.b = (mn5) view;
        yl5 yl5Var = yl5.r5;
        if (yl5Var != null) {
            yl5Var.i1();
            if (yl5Var.getWindow() != null) {
                yl5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        mn5 mn5Var = this.b;
        if (!mn5Var.w) {
            mn5Var.w = true;
            mn5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            mn5Var.K = oc1.c();
            mn5Var.f.a();
            mn5Var.i(true);
            cn.h3(mn5Var.M, 250L);
        }
        fn5.k(view.getContext());
    }

    @Override // iv8
    public final long k() {
        return 0L;
    }

    @Override // iv8
    public final void l(View view) {
        oc1.a = false;
        ((mn5) view).h();
        mn5 mn5Var = this.b;
        if (mn5Var == view) {
            this.c = mn5Var.n;
            this.b = null;
        }
        yl5 yl5Var = yl5.r5;
        if (yl5Var != null) {
            if (yl5Var.getWindow() != null) {
                yl5Var.getWindow().getDecorView().setVisibility(0);
            }
            yl5Var.j1();
        }
        fn5.k(view.getContext());
    }

    @Override // iv8
    public final int p() {
        return 10;
    }

    @Override // iv8
    public final int p0() {
        return 1000;
    }

    @Override // iv8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // iv8
    public final boolean s() {
        return false;
    }

    @Override // iv8
    public final p6a s0() {
        return null;
    }

    @Override // iv8
    public final float t0() {
        return 0.0f;
    }

    @Override // iv8
    public final void u0(int i, ArrayList arrayList) {
        oc1.a(i, arrayList, true);
    }

    @Override // iv8
    public final boolean y() {
        return true;
    }

    @Override // iv8
    public final boolean z(boolean z, float f, lha lhaVar) {
        return false;
    }

    @Override // iv8
    public final void W() {
    }

    @Override // iv8
    public final void a() {
    }

    @Override // iv8
    public final void i() {
    }

    @Override // iv8
    public final void n0() {
    }

    @Override // iv8
    public final void O(View view) {
    }

    @Override // iv8
    public final void S(mv8 mv8Var) {
    }

    @Override // iv8
    public final void Z(float f) {
    }

    @Override // iv8
    public final void c(long j) {
    }

    @Override // iv8
    public final void z0(Canvas canvas, int i, int i2) {
    }
}
