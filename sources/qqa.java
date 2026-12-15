// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qqa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ tpa a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ qo4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ qsa e;

    public qqa(qsa qsaVar, tpa tpaVar, SparseBooleanArray sparseBooleanArray, qo4 qo4Var, int i) {
        this.e = qsaVar;
        this.a = tpaVar;
        this.b = sparseBooleanArray;
        this.c = qo4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        qsa qsaVar = this.e;
        qsaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final tpa tpaVar = this.a;
        ig9 adapter = tpaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == qsaVar.K || adapter == qsaVar.N || adapter == qsaVar.P || adapter == qsaVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = tpaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int S = qsa.S(tpaVar.getChildAt(i));
                    if (S != 0 && sparseBooleanArray.get(S, false)) {
                        qsaVar.U1.put(S, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new e64(this, S, tpaVar, (byte) 4));
                        ofFloat.addListener(new eo(this, S, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(tpaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / tpaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pqa
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                tpa tpaVar2 = tpaVar;
                                switch (b4) {
                                    case 0:
                                        if (tpaVar2.g1()) {
                                            tpaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tpaVar2.g1()) {
                                            tpaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tpaVar2.g1()) {
                                            tpaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    tpaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = tpaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = tpaVar.getChildAt(i2);
            qo4 qo4Var = this.c;
            if (childAt != qo4Var && RecyclerView.T(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(tpaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / tpaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pqa
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        tpa tpaVar2 = tpaVar;
                        switch (b4) {
                            case 0:
                                if (tpaVar2.g1()) {
                                    tpaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (tpaVar2.g1()) {
                                    tpaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (tpaVar2.g1()) {
                                    tpaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (qo4Var != null && qo4Var.getParent() == null) {
                tpaVar.addView(qo4Var);
                pg9 layoutManager = tpaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(qo4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(qo4Var, (Property<qo4, Float>) View.ALPHA, qo4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new z09(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pqa
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            tpa tpaVar2 = tpaVar;
                            switch (b4) {
                                case 0:
                                    if (tpaVar2.g1()) {
                                        tpaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (tpaVar2.g1()) {
                                        tpaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (tpaVar2.g1()) {
                                        tpaVar2.invalidate();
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
