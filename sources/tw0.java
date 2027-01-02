// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tw0 implements yg8 {
    public static tw0 e;
    public float a;
    public Object b = new SparseIntArray();
    public Object c = new SparseIntArray();
    public Serializable d = {eve.A6, eve.o8, eve.A8, eve.y8, eve.z8, eve.C5, eve.rj};

    public static ArrayList a(long j, jc2 jc2Var) {
        ha5 ha5Var;
        ArrayList arrayList = jc2Var.f;
        ArrayList arrayList2 = new ArrayList();
        vb5 vb5Var = vb5.r5;
        kc2 kc2Var = null;
        if (vb5Var != null && (ha5Var = vb5Var.S3) != null && ha5Var.b) {
            kc2Var = ha5Var.e;
        }
        if (kc2Var != null && d(jc2Var, kc2Var, j)) {
            arrayList2.add(kc2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            kc2 kc2Var2 = (kc2) arrayList.get(i);
            if (kc2Var2 != kc2Var && d(jc2Var, kc2Var2, j)) {
                arrayList2.add(kc2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean d(jc2 jc2Var, kc2 kc2Var, long j) {
        pwb pwbVar;
        if (kc2Var == jc2Var.z || (pwbVar = kc2Var.a) == null || pwbVar.self) {
            return false;
        }
        long G1 = n57.G1(pwbVar.peer);
        if (G1 == j || jc2Var.d.f(G1) == null) {
            return false;
        }
        boolean z = kc2Var.b;
        pwb pwbVar2 = kc2Var.a;
        if ((z ? pwbVar2.presentation : pwbVar2.video) != null) {
            return (z ? pwbVar2.presentationEndpoint : pwbVar2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void e() {
        bh8 bh8Var;
        tw0 tw0Var = e;
        if (tw0Var == null || (bh8Var = (bh8) tw0Var.b) == null || !bh8Var.f()) {
            return;
        }
        ad5 ad5Var = ad5.i0;
        bh8 bh8Var2 = (bh8) e.b;
        boolean z = false;
        ?? r4 = ad5Var != null ? 1 : 0;
        if (ad5Var != null && ad5Var.r) {
            z = true;
        }
        byte b = bh8Var2.c;
        if (b != 3) {
            bh8Var2.g = r4;
            bh8Var2.h = z;
            if (b == 2) {
                bh8Var2.d = r4;
            } else {
                bh8Var2.c = r4;
            }
            bh8Var2.b.c();
        }
    }

    public static void g() {
        ar9.i();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            tw0 tw0Var = e;
            if (tw0Var != null) {
                e = null;
                bh8 bh8Var = (bh8) tw0Var.b;
                if (bh8Var != null) {
                    tw0Var.b = null;
                    bh8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        tw0 tw0Var2 = e;
        if (tw0Var2 == null) {
            tw0Var2 = new tw0();
            tw0Var2.a = 1.0f;
            e = tw0Var2;
        }
        bh8 bh8Var2 = (bh8) tw0Var2.b;
        if (bh8Var2 == null || !bh8Var2.f()) {
            e.b = cc3.b().i(e);
            e();
        }
        tw0 tw0Var3 = e;
        if (((gd5) tw0Var3.c) == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            jc2 jc2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && jc2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), jc2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    kc2 kc2Var = (kc2) a.get(i);
                    float f = kc2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = kc2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    pwb pwbVar = kc2Var.a;
                    sb.append(z ? pwbVar.presentationEndpoint : pwbVar.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals((String) tw0Var3.d)) {
                    tw0Var3.d = sb2;
                    tw0Var3.a = q4i.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        ((bh8) e.b).e();
    }

    @Override // yg8
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    @Override // yg8
    public final View D(LaunchActivity launchActivity) {
        return new gd5(this, launchActivity);
    }

    @Override // yg8
    public final void E(View view) {
        ((gd5) view).h();
        if (((gd5) this.c) == view) {
            this.c = null;
        }
    }

    @Override // yg8
    public final boolean F() {
        return false;
    }

    @Override // yg8
    public final View H() {
        return null;
    }

    @Override // yg8
    public final boolean K() {
        return vb5.r5 != null && vb5.s5;
    }

    @Override // yg8
    public final int M() {
        return 0;
    }

    @Override // yg8
    public final int Q() {
        gd5 gd5Var = (gd5) this.c;
        return Math.round((gd5Var != null ? gd5Var.n : this.a) * 1000.0f);
    }

    @Override // yg8
    public final boolean S() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        jc2 jc2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || jc2Var == null || sharedInstance.isHangingUp() || jc2Var.k()) {
            return false;
        }
        lwb lwbVar = jc2Var.b;
        return lwbVar == null || !lwbVar.rtmp_stream;
    }

    @Override // yg8
    public final boolean T() {
        return false;
    }

    @Override // yg8
    public final ti8 V() {
        return null;
    }

    @Override // yg8
    public final boolean W() {
        return true;
    }

    @Override // yg8
    public final void X() {
        this.b = null;
        vb5 vb5Var = vb5.r5;
        if (vb5Var != null && vb5Var.getWindow() != null) {
            vb5Var.getWindow().getDecorView().setVisibility(0);
        }
        pm.h3(new yn3((byte) 14));
    }

    @Override // yg8
    public final void a0(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        n5h.a = z;
        this.c = (gd5) view;
        vb5 vb5Var = vb5.r5;
        if (vb5Var != null) {
            vb5Var.i1();
            if (vb5Var.getWindow() != null) {
                vb5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        gd5 gd5Var = (gd5) this.c;
        if (!gd5Var.w) {
            gd5Var.w = true;
            gd5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            gd5Var.K = n5h.c();
            gd5Var.f.a();
            gd5Var.i(true);
            pm.i3(gd5Var.M, 250L);
        }
        ad5.k(view.getContext());
    }

    public final int c(int i) {
        return im2.f(this.a, ((SparseIntArray) this.b).get(i), ((SparseIntArray) this.c).get(i));
    }

    @Override // yg8
    public final int f0() {
        return 1000;
    }

    @Override // yg8
    public final ko9 g0() {
        return null;
    }

    @Override // yg8
    public final long getDuration() {
        return 0L;
    }

    public final void h(a aVar, float f) {
        this.a = f;
        int i = eve.A6;
        aVar.setTitleColor(c(i));
        aVar.setSubtitleColor(eve.q1(0.45f, c(i)));
        aVar.M(c(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(c(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.L(c(eve.o8), false);
    }

    @Override // yg8
    public final float h0() {
        return 0.0f;
    }

    public final void i(SparseIntArray sparseIntArray, int i, ave aveVar) {
        int i2;
        int[] iArr = (int[]) this.d;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, eve.u0(i4, aveVar));
                i3++;
            }
            return;
        }
        int i5 = im2.h(i) < 0.5d ? -1 : -16777216;
        int p = im2.p(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == eve.A8 || i6 == eve.y8 || i6 == eve.z8 || i6 == (i2 = eve.C5)) {
                sparseIntArray.put(i6, eve.u0(i6, aveVar));
            } else if (i6 == eve.rj) {
                sparseIntArray.put(i6, im2.f(0.5f, i, i5));
            } else if (i6 == eve.o8 || i6 == i2) {
                sparseIntArray.put(i6, p);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }

    @Override // yg8
    public final boolean j() {
        return true;
    }

    @Override // yg8
    public final void j0(int i, ArrayList arrayList) {
        n5h.a(i, arrayList, true);
    }

    @Override // yg8
    public final long l() {
        return 0L;
    }

    @Override // yg8
    public final void p(View view) {
        n5h.a = false;
        ((gd5) view).h();
        gd5 gd5Var = (gd5) this.c;
        if (gd5Var == view) {
            this.a = gd5Var.n;
            this.c = null;
        }
        vb5 vb5Var = vb5.r5;
        if (vb5Var != null) {
            if (vb5Var.getWindow() != null) {
                vb5Var.getWindow().getDecorView().setVisibility(0);
            }
            vb5Var.j1();
        }
        ad5.k(view.getContext());
    }

    @Override // yg8
    public final boolean p0() {
        return false;
    }

    @Override // yg8
    public final int r() {
        return 10;
    }

    @Override // yg8
    public final boolean r0() {
        return true;
    }

    @Override // yg8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // yg8
    public final boolean s0() {
        return true;
    }

    @Override // yg8
    public final boolean u() {
        return false;
    }

    @Override // yg8
    public final boolean v() {
        return true;
    }

    @Override // yg8
    public final void v0(int i) {
        n5h.b(i, true);
        pm.i3(new yn3((byte) 14), 300L);
    }

    @Override // yg8
    public final boolean y(boolean z, float f, ty9 ty9Var) {
        return false;
    }

    @Override // yg8
    public final boolean z() {
        return false;
    }

    @Override // yg8
    public final void O() {
    }

    @Override // yg8
    public final void b() {
    }

    @Override // yg8
    public final void e0() {
    }

    @Override // yg8
    public final void k() {
    }

    @Override // yg8
    public final void G(View view) {
    }

    @Override // yg8
    public final void L(ch8 ch8Var) {
    }

    @Override // yg8
    public final void R(float f) {
    }

    @Override // yg8
    public final void f(long j) {
    }

    @Override // yg8
    public final void l0(Canvas canvas, int i, int i2) {
    }
}
