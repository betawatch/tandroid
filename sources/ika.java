// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ika implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ yja a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ zm4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ tla e;

    public ika(tla tlaVar, yja yjaVar, SparseBooleanArray sparseBooleanArray, zm4 zm4Var, int i) {
        this.e = tlaVar;
        this.a = yjaVar;
        this.b = sparseBooleanArray;
        this.c = zm4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        tla tlaVar = this.e;
        tlaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final yja yjaVar = this.a;
        vb9 adapter = yjaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == tlaVar.n || adapter == tlaVar.s || adapter == tlaVar.x || adapter == tlaVar.w) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = yjaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int S = tla.S(yjaVar.getChildAt(i));
                    if (S != 0 && sparseBooleanArray.get(S, false)) {
                        tlaVar.F1.put(S, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new m44((Object) this, S, (Object) yjaVar, (byte) 4));
                        ofFloat.addListener(new so(this, S, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(yjaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / yjaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hka
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                yja yjaVar2 = yjaVar;
                                switch (b4) {
                                    case 0:
                                        if (yjaVar2.h1()) {
                                            yjaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (yjaVar2.h1()) {
                                            yjaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (yjaVar2.h1()) {
                                            yjaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    yjaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = yjaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = yjaVar.getChildAt(i2);
            zm4 zm4Var = this.c;
            if (childAt != zm4Var && RecyclerView.U(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(yjaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / yjaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hka
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        yja yjaVar2 = yjaVar;
                        switch (b4) {
                            case 0:
                                if (yjaVar2.h1()) {
                                    yjaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (yjaVar2.h1()) {
                                    yjaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (yjaVar2.h1()) {
                                    yjaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (zm4Var != null && zm4Var.getParent() == null) {
                yjaVar.addView(zm4Var);
                cc9 layoutManager = yjaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(zm4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(zm4Var, (Property<zm4, Float>) View.ALPHA, zm4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new bt8(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hka
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            yja yjaVar2 = yjaVar;
                            switch (b4) {
                                case 0:
                                    if (yjaVar2.h1()) {
                                        yjaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (yjaVar2.h1()) {
                                        yjaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (yjaVar2.h1()) {
                                        yjaVar2.invalidate();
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
