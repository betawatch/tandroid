// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ala implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ dka a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ ul4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ yma e;

    public ala(yma ymaVar, dka dkaVar, SparseBooleanArray sparseBooleanArray, ul4 ul4Var, int i) {
        this.e = ymaVar;
        this.a = dkaVar;
        this.b = sparseBooleanArray;
        this.c = ul4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        yma ymaVar = this.e;
        ymaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final dka dkaVar = this.a;
        xa9 adapter = dkaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == ymaVar.K || adapter == ymaVar.N || adapter == ymaVar.P || adapter == ymaVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = dkaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int Q = yma.Q(dkaVar.getChildAt(i));
                    if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                        ymaVar.S1.put(Q, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new q34(this, Q, dkaVar));
                        ofFloat.addListener(new dn(this, Q, (byte) 12));
                        ofFloat.setStartDelay((int) ((Math.min(dkaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / dkaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zka
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                dka dkaVar2 = dkaVar;
                                switch (b4) {
                                    case 0:
                                        if (dkaVar2.f1()) {
                                            dkaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (dkaVar2.f1()) {
                                            dkaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (dkaVar2.f1()) {
                                            dkaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    dkaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = dkaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = dkaVar.getChildAt(i2);
            ul4 ul4Var = this.c;
            if (childAt != ul4Var && RecyclerView.S(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(dkaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / dkaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zka
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        dka dkaVar2 = dkaVar;
                        switch (b4) {
                            case 0:
                                if (dkaVar2.f1()) {
                                    dkaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (dkaVar2.f1()) {
                                    dkaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (dkaVar2.f1()) {
                                    dkaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (ul4Var != null && ul4Var.getParent() == null) {
                dkaVar.addView(ul4Var);
                fb9 layoutManager = dkaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(ul4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ul4Var, (Property<ul4, Float>) View.ALPHA, ul4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new gs9(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zka
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            dka dkaVar2 = dkaVar;
                            switch (b4) {
                                case 0:
                                    if (dkaVar2.f1()) {
                                        dkaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (dkaVar2.f1()) {
                                        dkaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (dkaVar2.f1()) {
                                        dkaVar2.invalidate();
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
