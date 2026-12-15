// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rk3 extends xg9 {
    public boolean a;
    public final /* synthetic */ nm3 b;
    public final /* synthetic */ om3 c;

    public rk3(om3 om3Var, nm3 nm3Var) {
        this.c = om3Var;
        this.b = nm3Var;
    }

    @Override // xg9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        om3 om3Var = this.c;
        if (i == 1) {
            this.a = true;
            om3Var.g3 = true;
            kq kqVar = om3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) kqVar.c).cancel();
                kqVar.c = null;
            }
            if (om3Var.Y.r.getText().length() == 0 && om3Var.Y.r.hasFocus()) {
                bm.w1(om3Var.Y.r);
                om3Var.Y.r.clearFocus();
            }
        } else {
            om3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            om3Var.g2 = false;
            boolean z2 = om3Var.d1;
            nm3 nm3Var = this.b;
            if (z2) {
                om3Var.d1 = false;
                if (om3Var.f1) {
                    km3 km3Var = nm3Var.a;
                    int i2 = km3.D3;
                    km3Var.K1();
                    om3Var.f1 = false;
                }
                nm3Var.d.f();
            }
            om3Var.J2(nm3Var);
        }
        z = ((e) om3Var).isPaused;
        if (z) {
            return;
        }
        om3Var.x4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        tt3 tt3Var;
        km3 km3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        nm3 nm3Var = this.b;
        nk3 nk3Var = nm3Var.y;
        int i3 = -i2;
        ArrayList arrayList = nk3Var.x;
        ArrayList arrayList2 = nk3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((hh9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((hh9) arrayList.get(i5)).a;
                view2.setTranslationY(view2.getTranslationY() + i3);
            }
        }
        int i6 = -1;
        int i7 = -1;
        for (int i8 = 0; i8 < recyclerView.getChildCount(); i8++) {
            int T = RecyclerView.T(recyclerView.getChildAt(i8));
            if (T >= 0) {
                if (i6 == -1 || T > i6) {
                    i6 = T;
                }
                if (i7 == -1 || T < i7) {
                    i7 = T;
                }
            }
        }
        om3 om3Var = this.c;
        om3Var.M2(nm3Var);
        om3Var.R = true;
        View view3 = om3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (om3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            hh9 M = recyclerView.M(i7);
            if (!om3Var.y3() || (M != null && M.b() >= 0)) {
                int top = M != null ? M.a.getTop() : 0;
                int i9 = om3Var.a2;
                if (i9 == i7) {
                    int i10 = om3Var.b2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && om3Var.c2 && (z || om3Var.g3)) {
                            om3Var.B3(z);
                        }
                        om3Var.a2 = i7;
                        om3Var.b2 = top;
                        om3Var.c2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    om3Var.B3(z);
                }
                om3Var.a2 = i7;
                om3Var.b2 = top;
                om3Var.c2 = true;
            }
        }
        if (!om3Var.L && recyclerView == om3Var.f0[0].a && !om3Var.l2) {
            aVar = ((e) om3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) om3Var).actionBar;
                if (!aVar2.C() && !om3Var.g2 && !om3Var.H3.c()) {
                    if (i2 > 0 && om3Var.y3() && om3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.V(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    om3Var.R = true;
                    View view4 = om3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        gl3 gl3Var = om3Var.H3;
        if (gl3Var != null && gl3Var.c() && (km3Var = nm3Var.a) != null) {
            km3Var.invalidate();
        }
        dl3 dl3Var = om3Var.F0;
        if (dl3Var != null && dl3Var.getPremiumHint() != null && om3Var.F0.getPremiumHint().W) {
            om3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = om3Var.y3();
        View childAt2 = nm3Var.a.getChildAt(y3 == true ? 1 : 0);
        om3Var.e.a(i7 > y3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - om3Var.O) + ((float) bm.M(5.0f)) < ((float) nm3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (tt3Var = om3Var.r4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        tt3Var.f(i, i2);
    }
}
