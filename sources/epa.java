// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class epa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ hoa a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ ao4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ era e;

    public epa(era eraVar, hoa hoaVar, SparseBooleanArray sparseBooleanArray, ao4 ao4Var, int i) {
        this.e = eraVar;
        this.a = hoaVar;
        this.b = sparseBooleanArray;
        this.c = ao4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        era eraVar = this.e;
        eraVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final hoa hoaVar = this.a;
        df9 adapter = hoaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == eraVar.K || adapter == eraVar.N || adapter == eraVar.P || adapter == eraVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = hoaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int S = era.S(hoaVar.getChildAt(i));
                    if (S != 0 && sparseBooleanArray.get(S, false)) {
                        eraVar.U1.put(S, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new o54(this, S, hoaVar, (byte) 4));
                        ofFloat.addListener(new co(this, S, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(hoaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / hoaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dpa
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                hoa hoaVar2 = hoaVar;
                                switch (b4) {
                                    case 0:
                                        if (hoaVar2.g1()) {
                                            hoaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (hoaVar2.g1()) {
                                            hoaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (hoaVar2.g1()) {
                                            hoaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    hoaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = hoaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = hoaVar.getChildAt(i2);
            ao4 ao4Var = this.c;
            if (childAt != ao4Var && RecyclerView.S(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(hoaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / hoaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dpa
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        hoa hoaVar2 = hoaVar;
                        switch (b4) {
                            case 0:
                                if (hoaVar2.g1()) {
                                    hoaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (hoaVar2.g1()) {
                                    hoaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (hoaVar2.g1()) {
                                    hoaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (ao4Var != null && ao4Var.getParent() == null) {
                hoaVar.addView(ao4Var);
                kf9 layoutManager = hoaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(ao4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ao4Var, (Property<ao4, Float>) View.ALPHA, ao4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new w29(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dpa
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            hoa hoaVar2 = hoaVar;
                            switch (b4) {
                                case 0:
                                    if (hoaVar2.g1()) {
                                        hoaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (hoaVar2.g1()) {
                                        hoaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (hoaVar2.g1()) {
                                        hoaVar2.invalidate();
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
