// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nqa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ qpa a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ oo4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ nsa e;

    public nqa(nsa nsaVar, qpa qpaVar, SparseBooleanArray sparseBooleanArray, oo4 oo4Var, int i) {
        this.e = nsaVar;
        this.a = qpaVar;
        this.b = sparseBooleanArray;
        this.c = oo4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        nsa nsaVar = this.e;
        nsaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final qpa qpaVar = this.a;
        fg9 adapter = qpaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == nsaVar.K || adapter == nsaVar.N || adapter == nsaVar.P || adapter == nsaVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = qpaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int S = nsa.S(qpaVar.getChildAt(i));
                    if (S != 0 && sparseBooleanArray.get(S, false)) {
                        nsaVar.U1.put(S, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new c64(this, S, qpaVar, (byte) 4));
                        ofFloat.addListener(new eo(this, S, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(qpaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / qpaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mqa
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                qpa qpaVar2 = qpaVar;
                                switch (b4) {
                                    case 0:
                                        if (qpaVar2.g1()) {
                                            qpaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (qpaVar2.g1()) {
                                            qpaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (qpaVar2.g1()) {
                                            qpaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    qpaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = qpaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = qpaVar.getChildAt(i2);
            oo4 oo4Var = this.c;
            if (childAt != oo4Var && RecyclerView.T(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(qpaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / qpaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mqa
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        qpa qpaVar2 = qpaVar;
                        switch (b4) {
                            case 0:
                                if (qpaVar2.g1()) {
                                    qpaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (qpaVar2.g1()) {
                                    qpaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (qpaVar2.g1()) {
                                    qpaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (oo4Var != null && oo4Var.getParent() == null) {
                qpaVar.addView(oo4Var);
                mg9 layoutManager = qpaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(oo4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(oo4Var, (Property<oo4, Float>) View.ALPHA, oo4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new w09(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mqa
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            qpa qpaVar2 = qpaVar;
                            switch (b4) {
                                case 0:
                                    if (qpaVar2.g1()) {
                                        qpaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (qpaVar2.g1()) {
                                        qpaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (qpaVar2.g1()) {
                                        qpaVar2.invalidate();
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
