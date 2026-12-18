// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lya implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ txa a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ js4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ m0b e;

    public lya(m0b m0bVar, txa txaVar, SparseBooleanArray sparseBooleanArray, js4 js4Var, int i) {
        this.e = m0bVar;
        this.a = txaVar;
        this.b = sparseBooleanArray;
        this.c = js4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        m0b m0bVar = this.e;
        m0bVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final txa txaVar = this.a;
        gn9 adapter = txaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == m0bVar.n || adapter == m0bVar.s || adapter == m0bVar.x || adapter == m0bVar.w) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = txaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int Q = m0b.Q(txaVar.getChildAt(i));
                    if (Q != 0 && sparseBooleanArray.get(Q, false)) {
                        m0bVar.D1.put(Q, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new y84(this, Q, txaVar, (byte) 4));
                        ofFloat.addListener(new fo(this, Q, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(txaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / txaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kya
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                txa txaVar2 = txaVar;
                                switch (b4) {
                                    case 0:
                                        if (txaVar2.g1()) {
                                            txaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (txaVar2.g1()) {
                                            txaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (txaVar2.g1()) {
                                            txaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    txaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = txaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = txaVar.getChildAt(i2);
            js4 js4Var = this.c;
            if (childAt != js4Var && RecyclerView.U(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(txaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / txaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kya
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        txa txaVar2 = txaVar;
                        switch (b4) {
                            case 0:
                                if (txaVar2.g1()) {
                                    txaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (txaVar2.g1()) {
                                    txaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (txaVar2.g1()) {
                                    txaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (js4Var != null && js4Var.getParent() == null) {
                txaVar.addView(js4Var);
                nn9 layoutManager = txaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(js4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(js4Var, (Property<js4, Float>) View.ALPHA, js4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new t79(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kya
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            txa txaVar2 = txaVar;
                            switch (b4) {
                                case 0:
                                    if (txaVar2.g1()) {
                                        txaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (txaVar2.g1()) {
                                        txaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (txaVar2.g1()) {
                                        txaVar2.invalidate();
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
