// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fi3 extends da9 {
    public boolean a;
    public final /* synthetic */ ck3 b;
    public final /* synthetic */ wj3 c;
    public final /* synthetic */ dk3 d;

    public fi3(dk3 dk3Var, ck3 ck3Var, wj3 wj3Var) {
        this.d = dk3Var;
        this.b = ck3Var;
        this.c = wj3Var;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        dk3 dk3Var = this.d;
        if (i == 1) {
            this.a = true;
            dk3Var.g3 = true;
            kp kpVar = dk3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) kpVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) kpVar.c).cancel();
                kpVar.c = null;
            }
            if (dk3Var.Y.r.getText().length() == 0 && dk3Var.Y.r.hasFocus()) {
                gl.u1(dk3Var.Y.r);
                dk3Var.Y.r.clearFocus();
            }
        } else {
            dk3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            dk3Var.g2 = false;
            boolean z2 = dk3Var.d1;
            ck3 ck3Var = this.b;
            if (z2) {
                dk3Var.d1 = false;
                if (dk3Var.f1) {
                    zj3 zj3Var = ck3Var.a;
                    int i2 = zj3.C3;
                    zj3Var.G1();
                    dk3Var.f1 = false;
                }
                ck3Var.d.f();
            }
            dk3Var.I2(ck3Var);
        }
        z = ((e) dk3Var).isPaused;
        if (z) {
            return;
        }
        dk3Var.v4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dr3 dr3Var;
        zj3 zj3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        this.c.V();
        ck3 ck3Var = this.b;
        bi3 bi3Var = ck3Var.y;
        int i3 = -i2;
        ArrayList arrayList = bi3Var.x;
        ArrayList arrayList2 = bi3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((na9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((na9) arrayList.get(i5)).a;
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
        dk3 dk3Var = this.d;
        dk3Var.L2(ck3Var);
        dk3Var.R = true;
        View view3 = dk3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (dk3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            na9 L = recyclerView.L(i7);
            if (!dk3Var.x3() || (L != null && L.b() >= 0)) {
                int top = L != null ? L.a.getTop() : 0;
                int i9 = dk3Var.a2;
                if (i9 == i7) {
                    int i10 = dk3Var.b2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && dk3Var.c2 && (z || dk3Var.g3)) {
                            dk3Var.A3(z);
                        }
                        dk3Var.a2 = i7;
                        dk3Var.b2 = top;
                        dk3Var.c2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    dk3Var.A3(z);
                }
                dk3Var.a2 = i7;
                dk3Var.b2 = top;
                dk3Var.c2 = true;
            }
        }
        if (!dk3Var.L && recyclerView == dk3Var.f0[0].a && !dk3Var.l2) {
            aVar = ((e) dk3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) dk3Var).actionBar;
                if (!aVar2.z() && !dk3Var.g2 && !dk3Var.H3.c()) {
                    if (i2 > 0 && dk3Var.x3() && dk3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    dk3Var.R = true;
                    View view4 = dk3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        ui3 ui3Var = dk3Var.H3;
        if (ui3Var != null && ui3Var.c() && (zj3Var = ck3Var.a) != null) {
            zj3Var.invalidate();
        }
        ri3 ri3Var = dk3Var.F0;
        if (ri3Var != null && ri3Var.getPremiumHint() != null && dk3Var.F0.getPremiumHint().W) {
            dk3Var.F0.getPremiumHint().f(true);
        }
        ?? x3 = dk3Var.x3();
        View childAt2 = ck3Var.a.getChildAt(x3 == true ? 1 : 0);
        dk3Var.e.a(i7 > x3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - dk3Var.O) + ((float) gl.M(5.0f)) < ((float) ck3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (dr3Var = dk3Var.q4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        dr3Var.f(i, i2);
    }
}
