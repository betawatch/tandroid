// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dk3 extends pf9 {
    public boolean a;
    public final /* synthetic */ zl3 b;
    public final /* synthetic */ am3 c;

    public dk3(am3 am3Var, zl3 zl3Var) {
        this.c = am3Var;
        this.b = zl3Var;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        am3 am3Var = this.c;
        if (i == 1) {
            this.a = true;
            am3Var.g3 = true;
            jq jqVar = am3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) jqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) jqVar.c).cancel();
                jqVar.c = null;
            }
            if (am3Var.Y.r.getText().length() == 0 && am3Var.Y.r.hasFocus()) {
                am.w1(am3Var.Y.r);
                am3Var.Y.r.clearFocus();
            }
        } else {
            am3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            am3Var.g2 = false;
            boolean z2 = am3Var.d1;
            zl3 zl3Var = this.b;
            if (z2) {
                am3Var.d1 = false;
                if (am3Var.f1) {
                    wl3 wl3Var = zl3Var.a;
                    int i2 = wl3.D3;
                    wl3Var.K1();
                    am3Var.f1 = false;
                }
                zl3Var.d.f();
            }
            am3Var.J2(zl3Var);
        }
        z = ((e) am3Var).isPaused;
        if (z) {
            return;
        }
        am3Var.x4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ct3 ct3Var;
        wl3 wl3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        zl3 zl3Var = this.b;
        zj3 zj3Var = zl3Var.y;
        int i3 = -i2;
        ArrayList arrayList = zj3Var.x;
        ArrayList arrayList2 = zj3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((zf9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((zf9) arrayList.get(i5)).a;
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
        am3 am3Var = this.c;
        am3Var.M2(zl3Var);
        am3Var.R = true;
        View view3 = am3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (am3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            zf9 L = recyclerView.L(i7);
            if (!am3Var.y3() || (L != null && L.b() >= 0)) {
                int top = L != null ? L.a.getTop() : 0;
                int i9 = am3Var.a2;
                if (i9 == i7) {
                    int i10 = am3Var.b2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && am3Var.c2 && (z || am3Var.g3)) {
                            am3Var.B3(z);
                        }
                        am3Var.a2 = i7;
                        am3Var.b2 = top;
                        am3Var.c2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    am3Var.B3(z);
                }
                am3Var.a2 = i7;
                am3Var.b2 = top;
                am3Var.c2 = true;
            }
        }
        if (!am3Var.L && recyclerView == am3Var.f0[0].a && !am3Var.l2) {
            aVar = ((e) am3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) am3Var).actionBar;
                if (!aVar2.C() && !am3Var.g2 && !am3Var.H3.c()) {
                    if (i2 > 0 && am3Var.y3() && am3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    am3Var.R = true;
                    View view4 = am3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        sk3 sk3Var = am3Var.H3;
        if (sk3Var != null && sk3Var.c() && (wl3Var = zl3Var.a) != null) {
            wl3Var.invalidate();
        }
        pk3 pk3Var = am3Var.F0;
        if (pk3Var != null && pk3Var.getPremiumHint() != null && am3Var.F0.getPremiumHint().W) {
            am3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = am3Var.y3();
        View childAt2 = zl3Var.a.getChildAt(y3 == true ? 1 : 0);
        am3Var.e.a(i7 > y3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - am3Var.O) + ((float) am.M(5.0f)) < ((float) zl3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (ct3Var = am3Var.r4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        ct3Var.f(i, i2);
    }
}
