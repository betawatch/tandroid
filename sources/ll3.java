// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ll3 implements zz1, tg9 {
    public final /* synthetic */ an3 a;

    public /* synthetic */ ll3(an3 an3Var) {
        this.a = an3Var;
    }

    @Override // zz1
    public final pv1 D() {
        return null;
    }

    @Override // zz1
    public final boolean J0() {
        return false;
    }

    @Override // zz1
    public final boolean M() {
        return true;
    }

    @Override // zz1
    public final boolean d() {
        return false;
    }

    @Override // tg9
    public final boolean e(float f, float f2, int i, View view) {
        boolean z = view instanceof l59;
        an3 an3Var = this.a;
        if (z) {
            l59 l59Var = (l59) view;
            if (l59Var.r0) {
                an3Var.q5(l59Var.getDialogId(), view);
                return true;
            }
        }
        im3 im3Var = an3Var.G0;
        le8 le8Var = im3Var.e0;
        return an3Var.L4(view, i, f, im3Var.h0);
    }

    @Override // zz1
    public final int f() {
        return 0;
    }

    @Override // zz1
    public final ukc g() {
        return null;
    }

    @Override // zz1
    public final int i0() {
        return 0;
    }

    @Override // tg9
    public final void j() {
        Point point = nm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // zz1
    public final TL_stories.StoryItem k0() {
        return null;
    }

    @Override // zz1
    public final boolean m0(long j) {
        return false;
    }

    @Override // zz1
    public final boolean n0() {
        return false;
    }

    @Override // zz1
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        an3 an3Var = this.a;
        ArrayList arrayList = an3Var.N2;
        if (an3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(bn7.a(((Long) an3Var.N2.get(i3)).longValue(), 0L));
        }
        an3Var.H2.t(an3Var, arrayList2, charSequence, false, z, i, i2, null);
    }

    @Override // zz1
    public final void o0(CharSequence charSequence, boolean z, boolean z2) {
        an3 an3Var = this.a;
        nm.i3(new ok3(an3Var, (byte) 18), 100L);
        voa voaVar = an3Var.L2;
        if (voaVar != null) {
            if (z) {
                if (voaVar.h) {
                    voaVar.e(charSequence, true);
                }
            } else {
                ah3 ah3Var = an3Var.M2;
                if (ah3Var != null) {
                    nm.r(ah3Var);
                }
                ah3 ah3Var2 = new ah3(this, charSequence, (byte) 5);
                an3Var.M2 = ah3Var2;
                nm.i3(ah3Var2, 1000L);
            }
        }
    }

    @Override // tg9
    public final void p(float f) {
        Point point = nm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }

    @Override // zz1
    public final i9d q() {
        return null;
    }

    @Override // zz1
    public final boolean t0() {
        return false;
    }

    @Override // zz1
    public final void A0() {
    }

    @Override // zz1
    public final void B() {
    }

    @Override // zz1
    public final void B0() {
    }

    @Override // zz1
    public final void D0() {
    }

    @Override // zz1
    public final void G() {
    }

    @Override // zz1
    public final void K0() {
    }

    @Override // zz1
    public final void L0() {
    }

    @Override // zz1
    public final void O0() {
    }

    @Override // zz1
    public final void R0() {
    }

    @Override // zz1
    public final void T() {
    }

    @Override // zz1
    public final void U() {
    }

    @Override // zz1
    public final void V() {
    }

    @Override // zz1
    public final void a() {
    }

    @Override // zz1
    public final void b() {
    }

    @Override // zz1
    public final void h() {
    }

    @Override // zz1
    public final void l() {
    }

    @Override // zz1
    public final void m() {
    }

    @Override // zz1
    public final void p0() {
    }

    @Override // zz1
    public final void q1() {
    }

    @Override // zz1
    public final void u1() {
    }

    @Override // zz1
    public final void v1() {
    }

    @Override // zz1
    public final void x() {
    }

    @Override // zz1
    public final void I0(CharSequence charSequence) {
    }

    @Override // zz1
    public final void Q0(int i) {
    }

    @Override // zz1
    public final void X0(boolean z) {
    }

    @Override // zz1
    public final void f0(int i) {
    }

    @Override // zz1
    public final void i(float f) {
    }

    @Override // zz1
    public final void k(boolean z) {
    }

    @Override // zz1
    public final void y(boolean z) {
    }

    @Override // zz1
    public final void v(float f, int i) {
    }

    @Override // zz1
    public final void E0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // zz1
    public final void i1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
