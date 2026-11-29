// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dj3 extends na9 {
    public boolean a;
    public final /* synthetic */ al3 b;
    public final /* synthetic */ uk3 c;
    public final /* synthetic */ bl3 d;

    public dj3(bl3 bl3Var, al3 al3Var, uk3 uk3Var) {
        this.d = bl3Var;
        this.b = al3Var;
        this.c = uk3Var;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        bl3 bl3Var = this.d;
        if (i == 1) {
            this.a = true;
            bl3Var.g3 = true;
            kq kqVar = bl3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) kqVar.c).cancel();
                kqVar.c = null;
            }
            if (bl3Var.Y.r.getText().length() == 0 && bl3Var.Y.r.hasFocus()) {
                hm.t1(bl3Var.Y.r);
                bl3Var.Y.r.clearFocus();
            }
        } else {
            bl3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            bl3Var.g2 = false;
            boolean z2 = bl3Var.d1;
            al3 al3Var = this.b;
            if (z2) {
                bl3Var.d1 = false;
                if (bl3Var.f1) {
                    xk3 xk3Var = al3Var.a;
                    int i2 = xk3.C3;
                    xk3Var.F1();
                    bl3Var.f1 = false;
                }
                al3Var.d.f();
            }
            bl3Var.J2(al3Var);
        }
        z = ((e) bl3Var).isPaused;
        if (z) {
            return;
        }
        bl3Var.w4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        as3 as3Var;
        xk3 xk3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        this.c.V();
        al3 al3Var = this.b;
        zi3 zi3Var = al3Var.y;
        int i3 = -i2;
        ArrayList arrayList = zi3Var.x;
        ArrayList arrayList2 = zi3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((xa9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((xa9) arrayList.get(i5)).a;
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
        bl3 bl3Var = this.d;
        bl3Var.M2(al3Var);
        bl3Var.R = true;
        View view3 = bl3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (bl3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            xa9 L = recyclerView.L(i7);
            if (!bl3Var.y3() || (L != null && L.b() >= 0)) {
                int top = L != null ? L.a.getTop() : 0;
                int i9 = bl3Var.a2;
                if (i9 == i7) {
                    int i10 = bl3Var.b2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && bl3Var.c2 && (z || bl3Var.g3)) {
                            bl3Var.B3(z);
                        }
                        bl3Var.a2 = i7;
                        bl3Var.b2 = top;
                        bl3Var.c2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    bl3Var.B3(z);
                }
                bl3Var.a2 = i7;
                bl3Var.b2 = top;
                bl3Var.c2 = true;
            }
        }
        if (!bl3Var.L && recyclerView == bl3Var.f0[0].a && !bl3Var.l2) {
            aVar = ((e) bl3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) bl3Var).actionBar;
                if (!aVar2.z() && !bl3Var.g2 && !bl3Var.H3.c()) {
                    if (i2 > 0 && bl3Var.y3() && bl3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    bl3Var.R = true;
                    View view4 = bl3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        sj3 sj3Var = bl3Var.H3;
        if (sj3Var != null && sj3Var.c() && (xk3Var = al3Var.a) != null) {
            xk3Var.invalidate();
        }
        pj3 pj3Var = bl3Var.F0;
        if (pj3Var != null && pj3Var.getPremiumHint() != null && bl3Var.F0.getPremiumHint().W) {
            bl3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = bl3Var.y3();
        View childAt2 = al3Var.a.getChildAt(y3 == true ? 1 : 0);
        bl3Var.e.a(i7 > y3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - bl3Var.O) + ((float) hm.L(5.0f)) < ((float) al3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (as3Var = bl3Var.q4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        as3Var.f(i, i2);
    }
}
