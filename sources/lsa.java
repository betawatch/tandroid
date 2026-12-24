// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lsa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ tra a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ po4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ kua e;

    public lsa(kua kuaVar, tra traVar, SparseBooleanArray sparseBooleanArray, po4 po4Var, int i) {
        this.e = kuaVar;
        this.a = traVar;
        this.b = sparseBooleanArray;
        this.c = po4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        kua kuaVar = this.e;
        kuaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final tra traVar = this.a;
        gi9 adapter = traVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == kuaVar.n || adapter == kuaVar.s || adapter == kuaVar.x || adapter == kuaVar.w) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = traVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int R = kua.R(traVar.getChildAt(i));
                    if (R != 0 && sparseBooleanArray.get(R, false)) {
                        kuaVar.C1.put(R, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new d64(this, R, traVar, (byte) 4));
                        ofFloat.addListener(new eo(this, R, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(traVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / traVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ksa
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                tra traVar2 = traVar;
                                switch (b4) {
                                    case 0:
                                        if (traVar2.h1()) {
                                            traVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (traVar2.h1()) {
                                            traVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (traVar2.h1()) {
                                            traVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    traVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = traVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = traVar.getChildAt(i2);
            po4 po4Var = this.c;
            if (childAt != po4Var && RecyclerView.U(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(traVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / traVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ksa
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        tra traVar2 = traVar;
                        switch (b4) {
                            case 0:
                                if (traVar2.h1()) {
                                    traVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (traVar2.h1()) {
                                    traVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (traVar2.h1()) {
                                    traVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (po4Var != null && po4Var.getParent() == null) {
                traVar.addView(po4Var);
                ni9 layoutManager = traVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(po4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(po4Var, (Property<po4, Float>) View.ALPHA, po4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new o29(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ksa
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            tra traVar2 = traVar;
                            switch (b4) {
                                case 0:
                                    if (traVar2.h1()) {
                                        traVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (traVar2.h1()) {
                                        traVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (traVar2.h1()) {
                                        traVar2.invalidate();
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
