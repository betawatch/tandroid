// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qoa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ tna a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ wn4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ oqa e;

    public qoa(oqa oqaVar, tna tnaVar, SparseBooleanArray sparseBooleanArray, wn4 wn4Var, int i) {
        this.e = oqaVar;
        this.a = tnaVar;
        this.b = sparseBooleanArray;
        this.c = wn4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        oqa oqaVar = this.e;
        oqaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final tna tnaVar = this.a;
        ie9 adapter = tnaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == oqaVar.K || adapter == oqaVar.N || adapter == oqaVar.P || adapter == oqaVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = tnaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int S = oqa.S(tnaVar.getChildAt(i));
                    if (S != 0 && sparseBooleanArray.get(S, false)) {
                        oqaVar.U1.put(S, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new m54(this, S, tnaVar));
                        ofFloat.addListener(new vn(this, S, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(tnaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / tnaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: poa
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                tna tnaVar2 = tnaVar;
                                switch (b4) {
                                    case 0:
                                        if (tnaVar2.g1()) {
                                            tnaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (tnaVar2.g1()) {
                                            tnaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tnaVar2.g1()) {
                                            tnaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    tnaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = tnaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = tnaVar.getChildAt(i2);
            wn4 wn4Var = this.c;
            if (childAt != wn4Var && RecyclerView.S(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(tnaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / tnaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: poa
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        tna tnaVar2 = tnaVar;
                        switch (b4) {
                            case 0:
                                if (tnaVar2.g1()) {
                                    tnaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (tnaVar2.g1()) {
                                    tnaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (tnaVar2.g1()) {
                                    tnaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (wn4Var != null && wn4Var.getParent() == null) {
                tnaVar.addView(wn4Var);
                pe9 layoutManager = tnaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(wn4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(wn4Var, (Property<wn4, Float>) View.ALPHA, wn4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new g59(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: poa
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            tna tnaVar2 = tnaVar;
                            switch (b4) {
                                case 0:
                                    if (tnaVar2.g1()) {
                                        tnaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (tnaVar2.g1()) {
                                        tnaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (tnaVar2.g1()) {
                                        tnaVar2.invalidate();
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
