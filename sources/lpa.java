// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lpa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ooa a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ bo4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ kra e;

    public lpa(kra kraVar, ooa ooaVar, SparseBooleanArray sparseBooleanArray, bo4 bo4Var, int i) {
        this.e = kraVar;
        this.a = ooaVar;
        this.b = sparseBooleanArray;
        this.c = bo4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        kra kraVar = this.e;
        kraVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final ooa ooaVar = this.a;
        mf9 adapter = ooaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == kraVar.K || adapter == kraVar.N || adapter == kraVar.P || adapter == kraVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = ooaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int S = kra.S(ooaVar.getChildAt(i));
                    if (S != 0 && sparseBooleanArray.get(S, false)) {
                        kraVar.U1.put(S, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new q54((Object) this, S, (Object) ooaVar, (byte) 4));
                        ofFloat.addListener(new co(this, S, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(ooaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / ooaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kpa
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                ooa ooaVar2 = ooaVar;
                                switch (b4) {
                                    case 0:
                                        if (ooaVar2.g1()) {
                                            ooaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (ooaVar2.g1()) {
                                            ooaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (ooaVar2.g1()) {
                                            ooaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    ooaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = ooaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = ooaVar.getChildAt(i2);
            bo4 bo4Var = this.c;
            if (childAt != bo4Var && RecyclerView.S(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(ooaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / ooaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kpa
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        ooa ooaVar2 = ooaVar;
                        switch (b4) {
                            case 0:
                                if (ooaVar2.g1()) {
                                    ooaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (ooaVar2.g1()) {
                                    ooaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (ooaVar2.g1()) {
                                    ooaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (bo4Var != null && bo4Var.getParent() == null) {
                ooaVar.addView(bo4Var);
                tf9 layoutManager = ooaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(bo4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(bo4Var, (Property<bo4, Float>) View.ALPHA, bo4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new h39(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kpa
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            ooa ooaVar2 = ooaVar;
                            switch (b4) {
                                case 0:
                                    if (ooaVar2.g1()) {
                                        ooaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (ooaVar2.g1()) {
                                        ooaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (ooaVar2.g1()) {
                                        ooaVar2.invalidate();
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
