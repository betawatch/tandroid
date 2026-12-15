// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tqa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ wpa a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ ro4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ tsa e;

    public tqa(tsa tsaVar, wpa wpaVar, SparseBooleanArray sparseBooleanArray, ro4 ro4Var, int i) {
        this.e = tsaVar;
        this.a = wpaVar;
        this.b = sparseBooleanArray;
        this.c = ro4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        tsa tsaVar = this.e;
        tsaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final wpa wpaVar = this.a;
        lg9 adapter = wpaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == tsaVar.K || adapter == tsaVar.N || adapter == tsaVar.P || adapter == tsaVar.O) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = wpaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int S = tsa.S(wpaVar.getChildAt(i));
                    if (S != 0 && sparseBooleanArray.get(S, false)) {
                        tsaVar.U1.put(S, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new f64(this, S, wpaVar, (byte) 4));
                        ofFloat.addListener(new eo(this, S, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(wpaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / wpaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sqa
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                wpa wpaVar2 = wpaVar;
                                switch (b4) {
                                    case 0:
                                        if (wpaVar2.g1()) {
                                            wpaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (wpaVar2.g1()) {
                                            wpaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (wpaVar2.g1()) {
                                            wpaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    wpaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = wpaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = wpaVar.getChildAt(i2);
            ro4 ro4Var = this.c;
            if (childAt != ro4Var && RecyclerView.T(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(wpaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / wpaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sqa
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        wpa wpaVar2 = wpaVar;
                        switch (b4) {
                            case 0:
                                if (wpaVar2.g1()) {
                                    wpaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (wpaVar2.g1()) {
                                    wpaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (wpaVar2.g1()) {
                                    wpaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (ro4Var != null && ro4Var.getParent() == null) {
                wpaVar.addView(ro4Var);
                sg9 layoutManager = wpaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(ro4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ro4Var, (Property<ro4, Float>) View.ALPHA, ro4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new c19(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sqa
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            wpa wpaVar2 = wpaVar;
                            switch (b4) {
                                case 0:
                                    if (wpaVar2.g1()) {
                                        wpaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (wpaVar2.g1()) {
                                        wpaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (wpaVar2.g1()) {
                                        wpaVar2.invalidate();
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
