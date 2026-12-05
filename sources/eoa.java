// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class eoa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ hna a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ vn4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ bqa e;

    public eoa(bqa bqaVar, hna hnaVar, SparseBooleanArray sparseBooleanArray, vn4 vn4Var, int i) {
        this.e = bqaVar;
        this.a = hnaVar;
        this.b = sparseBooleanArray;
        this.c = vn4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        bqa bqaVar = this.e;
        bqaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final hna hnaVar = this.a;
        yd9 adapter = hnaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == bqaVar.K || adapter == bqaVar.N || adapter == bqaVar.P || adapter == bqaVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = hnaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int S = bqa.S(hnaVar.getChildAt(i));
                    if (S != 0 && sparseBooleanArray.get(S, false)) {
                        bqaVar.U1.put(S, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new i54(this, S, hnaVar));
                        ofFloat.addListener(new qn(this, S, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(hnaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / hnaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: doa
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                hna hnaVar2 = hnaVar;
                                switch (b4) {
                                    case 0:
                                        if (hnaVar2.f1()) {
                                            hnaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (hnaVar2.f1()) {
                                            hnaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (hnaVar2.f1()) {
                                            hnaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    hnaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = hnaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = hnaVar.getChildAt(i2);
            vn4 vn4Var = this.c;
            if (childAt != vn4Var && RecyclerView.S(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(hnaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / hnaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: doa
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        hna hnaVar2 = hnaVar;
                        switch (b4) {
                            case 0:
                                if (hnaVar2.f1()) {
                                    hnaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (hnaVar2.f1()) {
                                    hnaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (hnaVar2.f1()) {
                                    hnaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (vn4Var != null && vn4Var.getParent() == null) {
                hnaVar.addView(vn4Var);
                fe9 layoutManager = hnaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(vn4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(vn4Var, (Property<vn4, Float>) View.ALPHA, vn4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new x49(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: doa
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            hna hnaVar2 = hnaVar;
                            switch (b4) {
                                case 0:
                                    if (hnaVar2.f1()) {
                                        hnaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (hnaVar2.f1()) {
                                        hnaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (hnaVar2.f1()) {
                                        hnaVar2.invalidate();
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
