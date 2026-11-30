// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ii3 extends kb9 {
    public boolean a;
    public final /* synthetic */ fk3 b;
    public final /* synthetic */ zj3 c;
    public final /* synthetic */ gk3 d;

    public ii3(gk3 gk3Var, fk3 fk3Var, zj3 zj3Var) {
        this.d = gk3Var;
        this.b = fk3Var;
        this.c = zj3Var;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        gk3 gk3Var = this.d;
        if (i == 1) {
            this.a = true;
            gk3Var.g3 = true;
            kp kpVar = gk3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) kpVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) kpVar.c).cancel();
                kpVar.c = null;
            }
            if (gk3Var.Y.r.getText().length() == 0 && gk3Var.Y.r.hasFocus()) {
                hl.u1(gk3Var.Y.r);
                gk3Var.Y.r.clearFocus();
            }
        } else {
            gk3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            gk3Var.g2 = false;
            boolean z2 = gk3Var.d1;
            fk3 fk3Var = this.b;
            if (z2) {
                gk3Var.d1 = false;
                if (gk3Var.f1) {
                    ck3 ck3Var = fk3Var.a;
                    int i2 = ck3.C3;
                    ck3Var.G1();
                    gk3Var.f1 = false;
                }
                fk3Var.d.f();
            }
            gk3Var.I2(fk3Var);
        }
        z = ((e) gk3Var).isPaused;
        if (z) {
            return;
        }
        gk3Var.v4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        gr3 gr3Var;
        ck3 ck3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        this.c.V();
        fk3 fk3Var = this.b;
        ei3 ei3Var = fk3Var.y;
        int i3 = -i2;
        ArrayList arrayList = ei3Var.x;
        ArrayList arrayList2 = ei3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((ub9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((ub9) arrayList.get(i5)).a;
                view2.setTranslationY(view2.getTranslationY() + i3);
            }
        }
        int i6 = -1;
        int i7 = -1;
        for (int i8 = 0; i8 < recyclerView.getChildCount(); i8++) {
            int S = RecyclerView.S(recyclerView.getChildAt(i8));
            if (S >= 0) {
                if (i6 == -1 || S > i6) {
                    i6 = S;
                }
                if (i7 == -1 || S < i7) {
                    i7 = S;
                }
            }
        }
        gk3 gk3Var = this.d;
        gk3Var.L2(fk3Var);
        gk3Var.R = true;
        View view3 = gk3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (gk3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            ub9 L = recyclerView.L(i7);
            if (!gk3Var.x3() || (L != null && L.b() >= 0)) {
                int top = L != null ? L.a.getTop() : 0;
                int i9 = gk3Var.a2;
                if (i9 == i7) {
                    int i10 = gk3Var.b2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && gk3Var.c2 && (z || gk3Var.g3)) {
                            gk3Var.A3(z);
                        }
                        gk3Var.a2 = i7;
                        gk3Var.b2 = top;
                        gk3Var.c2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    gk3Var.A3(z);
                }
                gk3Var.a2 = i7;
                gk3Var.b2 = top;
                gk3Var.c2 = true;
            }
        }
        if (!gk3Var.L && recyclerView == gk3Var.f0[0].a && !gk3Var.l2) {
            aVar = ((e) gk3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) gk3Var).actionBar;
                if (!aVar2.y() && !gk3Var.g2 && !gk3Var.H3.c()) {
                    if (i2 > 0 && gk3Var.x3() && gk3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    gk3Var.R = true;
                    View view4 = gk3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        xi3 xi3Var = gk3Var.H3;
        if (xi3Var != null && xi3Var.c() && (ck3Var = fk3Var.a) != null) {
            ck3Var.invalidate();
        }
        ui3 ui3Var = gk3Var.F0;
        if (ui3Var != null && ui3Var.getPremiumHint() != null && gk3Var.F0.getPremiumHint().W) {
            gk3Var.F0.getPremiumHint().f(true);
        }
        ?? x3 = gk3Var.x3();
        View childAt2 = fk3Var.a.getChildAt(x3 == true ? 1 : 0);
        gk3Var.e.a(i7 > x3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - gk3Var.O) + ((float) hl.M(5.0f)) < ((float) fk3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (gr3Var = gk3Var.q4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        gr3Var.f(i, i2);
    }
}
