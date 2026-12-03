// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uma implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ xla a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ kn4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ toa e;

    public uma(toa toaVar, xla xlaVar, SparseBooleanArray sparseBooleanArray, kn4 kn4Var, int i) {
        this.e = toaVar;
        this.a = xlaVar;
        this.b = sparseBooleanArray;
        this.c = kn4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        toa toaVar = this.e;
        toaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final xla xlaVar = this.a;
        rc9 adapter = xlaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == toaVar.K || adapter == toaVar.N || adapter == toaVar.P || adapter == toaVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = xlaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int Q = toa.Q(xlaVar.getChildAt(i));
                    if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                        toaVar.S1.put(Q, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new h54(this, Q, xlaVar));
                        ofFloat.addListener(new pn(this, Q, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(xlaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / xlaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tma
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                xla xlaVar2 = xlaVar;
                                switch (b4) {
                                    case 0:
                                        if (xlaVar2.g1()) {
                                            xlaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (xlaVar2.g1()) {
                                            xlaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (xlaVar2.g1()) {
                                            xlaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    xlaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = xlaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = xlaVar.getChildAt(i2);
            kn4 kn4Var = this.c;
            if (childAt != kn4Var && RecyclerView.S(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(xlaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / xlaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tma
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        xla xlaVar2 = xlaVar;
                        switch (b4) {
                            case 0:
                                if (xlaVar2.g1()) {
                                    xlaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (xlaVar2.g1()) {
                                    xlaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (xlaVar2.g1()) {
                                    xlaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (kn4Var != null && kn4Var.getParent() == null) {
                xlaVar.addView(kn4Var);
                zc9 layoutManager = xlaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(kn4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(kn4Var, (Property<kn4, Float>) View.ALPHA, kn4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new qb9(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tma
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            xla xlaVar2 = xlaVar;
                            switch (b4) {
                                case 0:
                                    if (xlaVar2.g1()) {
                                        xlaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (xlaVar2.g1()) {
                                        xlaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (xlaVar2.g1()) {
                                        xlaVar2.invalidate();
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    ofFloat3.start();
                }
            }
        }
        animatorSet.start();
        return true;
    }
}
