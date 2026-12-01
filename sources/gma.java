// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class gma implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ jla a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ rm4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ foa e;

    public gma(foa foaVar, jla jlaVar, SparseBooleanArray sparseBooleanArray, rm4 rm4Var, int i) {
        this.e = foaVar;
        this.a = jlaVar;
        this.b = sparseBooleanArray;
        this.c = rm4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        foa foaVar = this.e;
        foaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final jla jlaVar = this.a;
        cc9 adapter = jlaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == foaVar.K || adapter == foaVar.N || adapter == foaVar.P || adapter == foaVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = jlaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int Q = foa.Q(jlaVar.getChildAt(i));
                    if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                        foaVar.S1.put(Q, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new m44(this, Q, jlaVar));
                        ofFloat.addListener(new cn(this, Q, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(jlaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / jlaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fma
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                jla jlaVar2 = jlaVar;
                                switch (b4) {
                                    case 0:
                                        if (jlaVar2.g1()) {
                                            jlaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (jlaVar2.g1()) {
                                            jlaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (jlaVar2.g1()) {
                                            jlaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    jlaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = jlaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = jlaVar.getChildAt(i2);
            rm4 rm4Var = this.c;
            if (childAt != rm4Var && RecyclerView.S(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(jlaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / jlaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fma
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        jla jlaVar2 = jlaVar;
                        switch (b4) {
                            case 0:
                                if (jlaVar2.g1()) {
                                    jlaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (jlaVar2.g1()) {
                                    jlaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (jlaVar2.g1()) {
                                    jlaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (rm4Var != null && rm4Var.getParent() == null) {
                jlaVar.addView(rm4Var);
                kc9 layoutManager = jlaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(rm4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(rm4Var, (Property<rm4, Float>) View.ALPHA, rm4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new za9(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fma
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            jla jlaVar2 = jlaVar;
                            switch (b4) {
                                case 0:
                                    if (jlaVar2.g1()) {
                                        jlaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (jlaVar2.g1()) {
                                        jlaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (jlaVar2.g1()) {
                                        jlaVar2.invalidate();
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
