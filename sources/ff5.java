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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ff5 implements wk8 {
    public static ff5 e;
    public zk8 a;
    public cf5 b;
    public float c;
    public String d;

    public static ArrayList a(long j, le2 le2Var) {
        ib5 ib5Var;
        ArrayList arrayList = le2Var.f;
        ArrayList arrayList2 = new ArrayList();
        nd5 nd5Var = nd5.o5;
        me2 me2Var = null;
        if (nd5Var != null && (ib5Var = nd5Var.P3) != null && ib5Var.b) {
            me2Var = ib5Var.e;
        }
        if (me2Var != null && c(le2Var, me2Var, j)) {
            arrayList2.add(me2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            me2 me2Var2 = (me2) arrayList.get(i);
            if (me2Var2 != me2Var && c(le2Var, me2Var2, j)) {
                arrayList2.add(me2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean c(le2 le2Var, me2 me2Var, long j) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (me2Var == le2Var.z || (groupCallParticipant = me2Var.a) == null || groupCallParticipant.self) {
            return false;
        }
        long C1 = e97.C1(groupCallParticipant.peer);
        if (C1 == j || le2Var.d.f(C1) == null) {
            return false;
        }
        boolean z = me2Var.b;
        TLRPC.GroupCallParticipant groupCallParticipant2 = me2Var.a;
        if ((z ? groupCallParticipant2.presentation : groupCallParticipant2.video) != null) {
            return (z ? groupCallParticipant2.presentationEndpoint : groupCallParticipant2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void e() {
        zk8 zk8Var;
        ff5 ff5Var = e;
        if (ff5Var == null || (zk8Var = ff5Var.a) == null || !zk8Var.f()) {
            return;
        }
        ue5 ue5Var = ue5.f0;
        zk8 zk8Var2 = e.a;
        boolean z = false;
        ?? r4 = ue5Var != null ? 1 : 0;
        if (ue5Var != null && ue5Var.r) {
            z = true;
        }
        byte b = zk8Var2.c;
        if (b != 3) {
            zk8Var2.g = r4;
            zk8Var2.h = z;
            if (b == 2) {
                zk8Var2.d = r4;
            } else {
                zk8Var2.c = r4;
            }
            zk8Var2.b.d();
        }
    }

    public static void f() {
        by9.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            ff5 ff5Var = e;
            if (ff5Var != null) {
                e = null;
                zk8 zk8Var = ff5Var.a;
                if (zk8Var != null) {
                    ff5Var.a = null;
                    zk8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        ff5 ff5Var2 = e;
        if (ff5Var2 == null) {
            ff5Var2 = new ff5();
            ff5Var2.c = 1.0f;
            e = ff5Var2;
        }
        zk8 zk8Var2 = ff5Var2.a;
        if (zk8Var2 == null || !zk8Var2.f()) {
            e.a = ee3.b().h(e);
            e();
        }
        ff5 ff5Var3 = e;
        if (ff5Var3.b == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            le2 le2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && le2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), le2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    me2 me2Var = (me2) a.get(i);
                    float f = me2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = me2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    TLRPC.GroupCallParticipant groupCallParticipant = me2Var.a;
                    sb.append(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals(ff5Var3.d)) {
                    ff5Var3.d = sb2;
                    ff5Var3.c = o2f.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        e.a.e();
    }

    @Override // wk8
    public final boolean A(boolean z, float f, v5a v5aVar) {
        return false;
    }

    @Override // wk8
    public final boolean B() {
        return false;
    }

    @Override // wk8
    public final boolean B0() {
        return true;
    }

    @Override // wk8
    public final void D0(int i) {
        la1.b(i, true);
        pl.f3(new ho3((byte) 16), 300L);
    }

    @Override // wk8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // wk8
    public final View F(LaunchActivity launchActivity) {
        return new cf5(this, launchActivity);
    }

    @Override // wk8
    public final void G(View view) {
        ((cf5) view).h();
        if (this.b == view) {
            this.b = null;
        }
    }

    @Override // wk8
    public final View K() {
        return null;
    }

    @Override // wk8
    public final boolean L() {
        return nd5.o5 != null && nd5.p5;
    }

    @Override // wk8
    public final int N() {
        return 0;
    }

    @Override // wk8
    public final int Q() {
        cf5 cf5Var = this.b;
        return Math.round((cf5Var != null ? cf5Var.n : this.c) * 1000.0f);
    }

    @Override // wk8
    public final boolean T() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        le2 le2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || le2Var == null || sharedInstance.isHangingUp() || le2Var.k()) {
            return false;
        }
        TLRPC.GroupCall groupCall = le2Var.b;
        return groupCall == null || !groupCall.rtmp_stream;
    }

    @Override // wk8
    public final boolean U() {
        return false;
    }

    @Override // wk8
    public final qm8 Y() {
        return null;
    }

    @Override // wk8
    public final boolean a0() {
        return true;
    }

    @Override // wk8
    public final void c0() {
        this.a = null;
        nd5 nd5Var = nd5.o5;
        if (nd5Var != null && nd5Var.getWindow() != null) {
            nd5Var.getWindow().getDecorView().setVisibility(0);
        }
        pl.e3(new ho3((byte) 16));
    }

    @Override // wk8
    public final boolean g() {
        return true;
    }

    @Override // wk8
    public final long getDuration() {
        return 0L;
    }

    @Override // wk8
    public final void j0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        la1.a = z;
        this.b = (cf5) view;
        nd5 nd5Var = nd5.o5;
        if (nd5Var != null) {
            nd5Var.h1();
            if (nd5Var.getWindow() != null) {
                nd5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        cf5 cf5Var = this.b;
        if (!cf5Var.w) {
            cf5Var.w = true;
            cf5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            cf5Var.H = la1.c();
            cf5Var.f.a();
            cf5Var.i(true);
            pl.f3(cf5Var.J, 250L);
        }
        ue5.k(view.getContext());
    }

    @Override // wk8
    public final long k() {
        return 0L;
    }

    @Override // wk8
    public final void l(View view) {
        la1.a = false;
        ((cf5) view).h();
        cf5 cf5Var = this.b;
        if (cf5Var == view) {
            this.c = cf5Var.n;
            this.b = null;
        }
        nd5 nd5Var = nd5.o5;
        if (nd5Var != null) {
            if (nd5Var.getWindow() != null) {
                nd5Var.getWindow().getDecorView().setVisibility(0);
            }
            nd5Var.i1();
        }
        ue5.k(view.getContext());
    }

    @Override // wk8
    public final int n0() {
        return 1000;
    }

    @Override // wk8
    public final float o0() {
        return 0.0f;
    }

    @Override // wk8
    public final int p() {
        return 10;
    }

    @Override // wk8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // wk8
    public final boolean s() {
        return false;
    }

    @Override // wk8
    public final void s0(int i, ArrayList arrayList) {
        la1.a(i, arrayList, true);
    }

    @Override // wk8
    public final boolean w0() {
        return true;
    }

    @Override // wk8
    public final boolean z() {
        return true;
    }

    @Override // wk8
    public final void J(View view) {
    }

    @Override // wk8
    public final void M(al8 al8Var) {
    }

    @Override // wk8
    public final void P() {
    }

    @Override // wk8
    public final void R(float f) {
    }

    @Override // wk8
    public final void b() {
    }

    @Override // wk8
    public final void d(long j) {
    }

    @Override // wk8
    public final void j() {
    }

    @Override // wk8
    public final void l0() {
    }

    @Override // wk8
    public final void u0(Canvas canvas, int i, int i2) {
    }
}
