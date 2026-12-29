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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ix0 implements mo8 {
    public static ix0 e;
    public float a;
    public Object b = new SparseIntArray();
    public Object c = new SparseIntArray();
    public Serializable d = {yle.A6, yle.o8, yle.A8, yle.y8, yle.z8, yle.C5, yle.rj};

    public static ArrayList a(long j, oe2 oe2Var) {
        ye5 ye5Var;
        ArrayList arrayList = oe2Var.f;
        ArrayList arrayList2 = new ArrayList();
        og5 og5Var = og5.r5;
        pe2 pe2Var = null;
        if (og5Var != null && (ye5Var = og5Var.S3) != null && ye5Var.b) {
            pe2Var = ye5Var.e;
        }
        if (pe2Var != null && e(oe2Var, pe2Var, j)) {
            arrayList2.add(pe2Var);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            pe2 pe2Var2 = (pe2) arrayList.get(i);
            if (pe2Var2 != pe2Var && e(oe2Var, pe2Var2, j)) {
                arrayList2.add(pe2Var2);
            }
        }
        return arrayList2;
    }

    public static boolean e(oe2 oe2Var, pe2 pe2Var, long j) {
        u3c u3cVar;
        if (pe2Var == oe2Var.z || (u3cVar = pe2Var.a) == null || u3cVar.self) {
            return false;
        }
        long G1 = dc7.G1(u3cVar.peer);
        if (G1 == j || oe2Var.d.f(G1) == null) {
            return false;
        }
        boolean z = pe2Var.b;
        u3c u3cVar2 = pe2Var.a;
        if ((z ? u3cVar2.presentation : u3cVar2.video) != null) {
            return (z ? u3cVar2.presentationEndpoint : u3cVar2.videoEndpoint) != null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static void f() {
        po8 po8Var;
        ix0 ix0Var = e;
        if (ix0Var == null || (po8Var = (po8) ix0Var.b) == null || !po8Var.f()) {
            return;
        }
        th5 th5Var = th5.i0;
        po8 po8Var2 = (po8) e.b;
        boolean z = false;
        ?? r4 = th5Var != null ? 1 : 0;
        if (th5Var != null && th5Var.r) {
            z = true;
        }
        byte b = po8Var2.c;
        if (b != 3) {
            po8Var2.g = r4;
            po8Var2.h = z;
            if (b == 2) {
                po8Var2.d = r4;
            } else {
                po8Var2.c = r4;
            }
            po8Var2.b.d();
        }
    }

    public static void h() {
        h1a.m();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) {
            ix0 ix0Var = e;
            if (ix0Var != null) {
                e = null;
                po8 po8Var = (po8) ix0Var.b;
                if (po8Var != null) {
                    ix0Var.b = null;
                    po8Var.h();
                    return;
                }
                return;
            }
            return;
        }
        ix0 ix0Var2 = e;
        if (ix0Var2 == null) {
            ix0Var2 = new ix0();
            ix0Var2.a = 1.0f;
            e = ix0Var2;
        }
        po8 po8Var2 = (po8) ix0Var2.b;
        if (po8Var2 == null || !po8Var2.f()) {
            e.b = xe3.b().h(e);
            f();
        }
        ix0 ix0Var3 = e;
        if (((zh5) ix0Var3.c) == null) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
            oe2 oe2Var = sharedInstance3 != null ? sharedInstance3.groupCall : null;
            if (sharedInstance2 != null && oe2Var != null) {
                ArrayList a = a(sharedInstance2.getSelfId(), oe2Var);
                int max = Math.max(1, a.size());
                float[] fArr = new float[max];
                float[] fArr2 = new float[max];
                Arrays.fill(fArr2, 1.0f);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < a.size(); i++) {
                    pe2 pe2Var = (pe2) a.get(i);
                    float f = pe2Var.c;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    fArr[i] = f;
                    boolean z = pe2Var.b;
                    fArr2[i] = z ? 2.0f : 1.0f;
                    u3c u3cVar = pe2Var.a;
                    sb.append(z ? u3cVar.presentationEndpoint : u3cVar.videoEndpoint);
                    sb.append(':');
                    sb.append(Math.round(fArr[i] * 100.0f));
                    sb.append(';');
                }
                String sb2 = sb.toString();
                if (!sb2.equals((String) ix0Var3.d)) {
                    ix0Var3.d = sb2;
                    ix0Var3.a = gwh.a(fArr, fArr2, 0.45f, 2.35f, null, 0.0f).a;
                }
            }
        }
        ((po8) e.b).e();
    }

    @Override // mo8
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    @Override // mo8
    public final View C(LaunchActivity launchActivity) {
        return new zh5(this, launchActivity);
    }

    @Override // mo8
    public final void D(View view) {
        ((zh5) view).h();
        if (((zh5) this.c) == view) {
            this.c = null;
        }
    }

    @Override // mo8
    public final boolean E() {
        return false;
    }

    @Override // mo8
    public final View G() {
        return null;
    }

    @Override // mo8
    public final boolean H() {
        return og5.r5 != null && og5.s5;
    }

    @Override // mo8
    public final int J() {
        return 0;
    }

    @Override // mo8
    public final int L() {
        zh5 zh5Var = (zh5) this.c;
        return Math.round((zh5Var != null ? zh5Var.n : this.a) * 1000.0f);
    }

    @Override // mo8
    public final boolean P() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        oe2 oe2Var = sharedInstance2 != null ? sharedInstance2.groupCall : null;
        if (sharedInstance == null || oe2Var == null || sharedInstance.isHangingUp() || oe2Var.k()) {
            return false;
        }
        r3c r3cVar = oe2Var.b;
        return r3cVar == null || !r3cVar.rtmp_stream;
    }

    @Override // mo8
    public final boolean Q() {
        return false;
    }

    @Override // mo8
    public final hq8 S() {
        return null;
    }

    @Override // mo8
    public final boolean T() {
        return true;
    }

    @Override // mo8
    public final void U() {
        this.b = null;
        og5 og5Var = og5.r5;
        if (og5Var != null && og5Var.getWindow() != null) {
            og5Var.getWindow().getDecorView().setVisibility(0);
        }
        nm.h3(new xq3((byte) 14));
    }

    @Override // mo8
    public final void X(View view) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = false;
        if (sharedInstance != null && sharedInstance.getVideoState(false) != 0) {
            z = true;
        }
        ixg.a = z;
        this.c = (zh5) view;
        og5 og5Var = og5.r5;
        if (og5Var != null) {
            og5Var.i1();
            if (og5Var.getWindow() != null) {
                og5Var.getWindow().getDecorView().setVisibility(4);
            }
        }
        zh5 zh5Var = (zh5) this.c;
        if (!zh5Var.w) {
            zh5Var.w = true;
            zh5Var.x = SystemClock.elapsedRealtime();
            VoIPService.getSharedInstance();
            zh5Var.K = ixg.c();
            zh5Var.f.a();
            zh5Var.i(true);
            nm.i3(zh5Var.M, 250L);
        }
        th5.k(view.getContext());
    }

    @Override // mo8
    public final int a0() {
        return 1000;
    }

    @Override // mo8
    public final sy9 b0() {
        return null;
    }

    public final int c(int i) {
        return so2.f(this.a, ((SparseIntArray) this.b).get(i), ((SparseIntArray) this.c).get(i));
    }

    @Override // mo8
    public final float d0() {
        return 0.0f;
    }

    @Override // mo8
    public final boolean g() {
        return true;
    }

    @Override // mo8
    public final void g0(int i, ArrayList arrayList) {
        ixg.a(i, arrayList, true);
    }

    @Override // mo8
    public final long getDuration() {
        return 0L;
    }

    public final void j(a aVar, float f) {
        this.a = f;
        int i = yle.A6;
        aVar.setTitleColor(c(i));
        aVar.setSubtitleColor(yle.q1(0.45f, c(i)));
        aVar.M(c(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(c(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.L(c(yle.o8), false);
    }

    @Override // mo8
    public final boolean j0() {
        return false;
    }

    @Override // mo8
    public final long k() {
        return 0L;
    }

    @Override // mo8
    public final boolean k0() {
        return true;
    }

    @Override // mo8
    public final void l(View view) {
        ixg.a = false;
        ((zh5) view).h();
        zh5 zh5Var = (zh5) this.c;
        if (zh5Var == view) {
            this.a = zh5Var.n;
            this.c = null;
        }
        og5 og5Var = og5.r5;
        if (og5Var != null) {
            if (og5Var.getWindow() != null) {
                og5Var.getWindow().getDecorView().setVisibility(0);
            }
            og5Var.j1();
        }
        th5.k(view.getContext());
    }

    @Override // mo8
    public final boolean l0() {
        return true;
    }

    public final void m(SparseIntArray sparseIntArray, int i, ule uleVar) {
        int i2;
        int[] iArr = (int[]) this.d;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, yle.u0(i4, uleVar));
                i3++;
            }
            return;
        }
        int i5 = so2.h(i) < 0.5d ? -1 : -16777216;
        int p = so2.p(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == yle.A8 || i6 == yle.y8 || i6 == yle.z8 || i6 == (i2 = yle.C5)) {
                sparseIntArray.put(i6, yle.u0(i6, uleVar));
            } else if (i6 == yle.rj) {
                sparseIntArray.put(i6, so2.f(0.5f, i, i5));
            } else if (i6 == yle.o8 || i6 == i2) {
                sparseIntArray.put(i6, p);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }

    @Override // mo8
    public final void m0(int i) {
        ixg.b(i, true);
        nm.i3(new xq3((byte) 14), 300L);
    }

    @Override // mo8
    public final int q() {
        return 10;
    }

    @Override // mo8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // mo8
    public final boolean s() {
        return false;
    }

    @Override // mo8
    public final boolean u() {
        return true;
    }

    @Override // mo8
    public final boolean x(boolean z, float f, e9a e9aVar) {
        return false;
    }

    @Override // mo8
    public final boolean z() {
        return false;
    }

    @Override // mo8
    public final void K() {
    }

    @Override // mo8
    public final void Y() {
    }

    @Override // mo8
    public final void b() {
    }

    @Override // mo8
    public final void i() {
    }

    @Override // mo8
    public final void F(View view) {
    }

    @Override // mo8
    public final void I(qo8 qo8Var) {
    }

    @Override // mo8
    public final void N(float f) {
    }

    @Override // mo8
    public final void d(long j) {
    }

    @Override // mo8
    public final void i0(Canvas canvas, int i, int i2) {
    }
}
