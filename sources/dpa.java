// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dpa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ roa a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ kp4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ uqa e;

    public dpa(uqa uqaVar, roa roaVar, SparseBooleanArray sparseBooleanArray, kp4 kp4Var, int i) {
        this.e = uqaVar;
        this.a = roaVar;
        this.b = sparseBooleanArray;
        this.c = kp4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        uqa uqaVar = this.e;
        uqaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final roa roaVar = this.a;
        of9 adapter = roaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == uqaVar.n || adapter == uqaVar.s || adapter == uqaVar.x || adapter == uqaVar.w) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = roaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int S = uqa.S(roaVar.getChildAt(i));
                    if (S != 0 && sparseBooleanArray.get(S, false)) {
                        uqaVar.F1.put(S, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new j64((Object) this, S, (Object) roaVar, (byte) 4));
                        ofFloat.addListener(new qo(this, S, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(roaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / roaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cpa
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                roa roaVar2 = roaVar;
                                switch (b4) {
                                    case 0:
                                        if (roaVar2.h1()) {
                                            roaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (roaVar2.h1()) {
                                            roaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (roaVar2.h1()) {
                                            roaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    roaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = roaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = roaVar.getChildAt(i2);
            kp4 kp4Var = this.c;
            if (childAt != kp4Var && RecyclerView.U(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(roaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / roaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cpa
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        roa roaVar2 = roaVar;
                        switch (b4) {
                            case 0:
                                if (roaVar2.h1()) {
                                    roaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (roaVar2.h1()) {
                                    roaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (roaVar2.h1()) {
                                    roaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (kp4Var != null && kp4Var.getParent() == null) {
                roaVar.addView(kp4Var);
                vf9 layoutManager = roaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(kp4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(kp4Var, (Property<kp4, Float>) View.ALPHA, kp4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new kw8(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cpa
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            roa roaVar2 = roaVar;
                            switch (b4) {
                                case 0:
                                    if (roaVar2.h1()) {
                                        roaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (roaVar2.h1()) {
                                        roaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (roaVar2.h1()) {
                                        roaVar2.invalidate();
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
