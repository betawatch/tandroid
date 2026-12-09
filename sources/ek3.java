// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ek3 extends yf9 {
    public boolean a;
    public final /* synthetic */ am3 b;
    public final /* synthetic */ bm3 c;

    public ek3(bm3 bm3Var, am3 am3Var) {
        this.c = bm3Var;
        this.b = am3Var;
    }

    @Override // yf9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        bm3 bm3Var = this.c;
        if (i == 1) {
            this.a = true;
            bm3Var.g3 = true;
            jq jqVar = bm3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) jqVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) jqVar.c).cancel();
                jqVar.c = null;
            }
            if (bm3Var.Y.r.getText().length() == 0 && bm3Var.Y.r.hasFocus()) {
                bm.w1(bm3Var.Y.r);
                bm3Var.Y.r.clearFocus();
            }
        } else {
            bm3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            bm3Var.g2 = false;
            boolean z2 = bm3Var.d1;
            am3 am3Var = this.b;
            if (z2) {
                bm3Var.d1 = false;
                if (bm3Var.f1) {
                    xl3 xl3Var = am3Var.a;
                    int i2 = xl3.D3;
                    xl3Var.K1();
                    bm3Var.f1 = false;
                }
                am3Var.d.f();
            }
            bm3Var.I2(am3Var);
        }
        z = ((e) bm3Var).isPaused;
        if (z) {
            return;
        }
        bm3Var.w4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        et3 et3Var;
        xl3 xl3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        am3 am3Var = this.b;
        ak3 ak3Var = am3Var.y;
        int i3 = -i2;
        ArrayList arrayList = ak3Var.x;
        ArrayList arrayList2 = ak3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((ig9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((ig9) arrayList.get(i5)).a;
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
        bm3 bm3Var = this.c;
        bm3Var.L2(am3Var);
        bm3Var.R = true;
        View view3 = bm3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (bm3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            ig9 L = recyclerView.L(i7);
            if (!bm3Var.x3() || (L != null && L.b() >= 0)) {
                int top = L != null ? L.a.getTop() : 0;
                int i9 = bm3Var.a2;
                if (i9 == i7) {
                    int i10 = bm3Var.b2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && bm3Var.c2 && (z || bm3Var.g3)) {
                            bm3Var.A3(z);
                        }
                        bm3Var.a2 = i7;
                        bm3Var.b2 = top;
                        bm3Var.c2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    bm3Var.A3(z);
                }
                bm3Var.a2 = i7;
                bm3Var.b2 = top;
                bm3Var.c2 = true;
            }
        }
        if (!bm3Var.L && recyclerView == bm3Var.f0[0].a && !bm3Var.l2) {
            aVar = ((e) bm3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) bm3Var).actionBar;
                if (!aVar2.C() && !bm3Var.g2 && !bm3Var.H3.c()) {
                    if (i2 > 0 && bm3Var.x3() && bm3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    bm3Var.R = true;
                    View view4 = bm3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        tk3 tk3Var = bm3Var.H3;
        if (tk3Var != null && tk3Var.c() && (xl3Var = am3Var.a) != null) {
            xl3Var.invalidate();
        }
        qk3 qk3Var = bm3Var.F0;
        if (qk3Var != null && qk3Var.getPremiumHint() != null && bm3Var.F0.getPremiumHint().W) {
            bm3Var.F0.getPremiumHint().f(true);
        }
        ?? x3 = bm3Var.x3();
        View childAt2 = am3Var.a.getChildAt(x3 == true ? 1 : 0);
        bm3Var.e.a(i7 > x3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - bm3Var.O) + ((float) bm.M(5.0f)) < ((float) am3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (et3Var = bm3Var.r4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        et3Var.f(i, i2);
    }
}
