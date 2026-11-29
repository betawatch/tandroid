// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bka implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ eja a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ xl4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ zla e;

    public bka(zla zlaVar, eja ejaVar, SparseBooleanArray sparseBooleanArray, xl4 xl4Var, int i) {
        this.e = zlaVar;
        this.a = ejaVar;
        this.b = sparseBooleanArray;
        this.c = xl4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        zla zlaVar = this.e;
        zlaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final eja ejaVar = this.a;
        aa9 adapter = ejaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == zlaVar.K || adapter == zlaVar.N || adapter == zlaVar.P || adapter == zlaVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = ejaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int Q = zla.Q(ejaVar.getChildAt(i));
                    if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                        zlaVar.S1.put(Q, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new j44(this, Q, ejaVar));
                        ofFloat.addListener(new eo(this, Q, (byte) 12));
                        ofFloat.setStartDelay((int) ((Math.min(ejaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / ejaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: aka
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                eja ejaVar2 = ejaVar;
                                switch (b4) {
                                    case 0:
                                        if (ejaVar2.e1()) {
                                            ejaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (ejaVar2.e1()) {
                                            ejaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (ejaVar2.e1()) {
                                            ejaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    ejaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = ejaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = ejaVar.getChildAt(i2);
            xl4 xl4Var = this.c;
            if (childAt != xl4Var && RecyclerView.S(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(ejaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / ejaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: aka
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        eja ejaVar2 = ejaVar;
                        switch (b4) {
                            case 0:
                                if (ejaVar2.e1()) {
                                    ejaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (ejaVar2.e1()) {
                                    ejaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (ejaVar2.e1()) {
                                    ejaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (xl4Var != null && xl4Var.getParent() == null) {
                ejaVar.addView(xl4Var);
                ia9 layoutManager = ejaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(xl4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(xl4Var, (Property<xl4, Float>) View.ALPHA, xl4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new z89(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: aka
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            eja ejaVar2 = ejaVar;
                            switch (b4) {
                                case 0:
                                    if (ejaVar2.e1()) {
                                        ejaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (ejaVar2.e1()) {
                                        ejaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (ejaVar2.e1()) {
                                        ejaVar2.invalidate();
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
