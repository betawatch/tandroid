// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uja implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ xia a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ pl4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ sla e;

    public uja(sla slaVar, xia xiaVar, SparseBooleanArray sparseBooleanArray, pl4 pl4Var, int i) {
        this.e = slaVar;
        this.a = xiaVar;
        this.b = sparseBooleanArray;
        this.c = pl4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        sla slaVar = this.e;
        slaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final xia xiaVar = this.a;
        r99 adapter = xiaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == slaVar.K || adapter == slaVar.N || adapter == slaVar.P || adapter == slaVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = xiaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int Q = sla.Q(xiaVar.getChildAt(i));
                    if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                        slaVar.S1.put(Q, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new n34(this, Q, xiaVar));
                        ofFloat.addListener(new cn(this, Q, (byte) 12));
                        ofFloat.setStartDelay((int) ((Math.min(xiaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / xiaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tja
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                xia xiaVar2 = xiaVar;
                                switch (b4) {
                                    case 0:
                                        if (xiaVar2.f1()) {
                                            xiaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (xiaVar2.f1()) {
                                            xiaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (xiaVar2.f1()) {
                                            xiaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    xiaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = xiaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = xiaVar.getChildAt(i2);
            pl4 pl4Var = this.c;
            if (childAt != pl4Var && RecyclerView.S(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(xiaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / xiaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tja
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        xia xiaVar2 = xiaVar;
                        switch (b4) {
                            case 0:
                                if (xiaVar2.f1()) {
                                    xiaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (xiaVar2.f1()) {
                                    xiaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (xiaVar2.f1()) {
                                    xiaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (pl4Var != null && pl4Var.getParent() == null) {
                xiaVar.addView(pl4Var);
                y99 layoutManager = xiaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(pl4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(pl4Var, (Property<pl4, Float>) View.ALPHA, pl4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new zq9(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tja
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            xia xiaVar2 = xiaVar;
                            switch (b4) {
                                case 0:
                                    if (xiaVar2.f1()) {
                                        xiaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (xiaVar2.f1()) {
                                        xiaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (xiaVar2.f1()) {
                                        xiaVar2.invalidate();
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
