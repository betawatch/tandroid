// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rqa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ upa a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ ro4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ rsa e;

    public rqa(rsa rsaVar, upa upaVar, SparseBooleanArray sparseBooleanArray, ro4 ro4Var, int i) {
        this.e = rsaVar;
        this.a = upaVar;
        this.b = sparseBooleanArray;
        this.c = ro4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        rsa rsaVar = this.e;
        rsaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final upa upaVar = this.a;
        jg9 adapter = upaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == rsaVar.K || adapter == rsaVar.N || adapter == rsaVar.P || adapter == rsaVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = upaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int S = rsa.S(upaVar.getChildAt(i));
                    if (S != 0 && sparseBooleanArray.get(S, false)) {
                        rsaVar.U1.put(S, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new f64(this, S, upaVar, (byte) 4));
                        ofFloat.addListener(new eo(this, S, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(upaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / upaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qqa
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                upa upaVar2 = upaVar;
                                switch (b4) {
                                    case 0:
                                        if (upaVar2.g1()) {
                                            upaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (upaVar2.g1()) {
                                            upaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (upaVar2.g1()) {
                                            upaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    upaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = upaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = upaVar.getChildAt(i2);
            ro4 ro4Var = this.c;
            if (childAt != ro4Var && RecyclerView.T(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(upaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / upaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qqa
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        upa upaVar2 = upaVar;
                        switch (b4) {
                            case 0:
                                if (upaVar2.g1()) {
                                    upaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (upaVar2.g1()) {
                                    upaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (upaVar2.g1()) {
                                    upaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (ro4Var != null && ro4Var.getParent() == null) {
                upaVar.addView(ro4Var);
                qg9 layoutManager = upaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(ro4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ro4Var, (Property<ro4, Float>) View.ALPHA, ro4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new a19(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qqa
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            upa upaVar2 = upaVar;
                            switch (b4) {
                                case 0:
                                    if (upaVar2.g1()) {
                                        upaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (upaVar2.g1()) {
                                        upaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (upaVar2.g1()) {
                                        upaVar2.invalidate();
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
