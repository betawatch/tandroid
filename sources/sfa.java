// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sfa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ifa a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ fl4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ yga e;

    public sfa(yga ygaVar, ifa ifaVar, SparseBooleanArray sparseBooleanArray, fl4 fl4Var, int i) {
        this.e = ygaVar;
        this.a = ifaVar;
        this.b = sparseBooleanArray;
        this.c = fl4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        yga ygaVar = this.e;
        ygaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final ifa ifaVar = this.a;
        d89 adapter = ifaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == ygaVar.n || adapter == ygaVar.s || adapter == ygaVar.x || adapter == ygaVar.w) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = ifaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int S = yga.S(ifaVar.getChildAt(i));
                    if (S != 0 && sparseBooleanArray.get(S, false)) {
                        ygaVar.F1.put(S, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new u24((Object) this, S, (Object) ifaVar, (byte) 4));
                        ofFloat.addListener(new so(this, S, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(ifaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / ifaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rfa
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                ifa ifaVar2 = ifaVar;
                                switch (b4) {
                                    case 0:
                                        if (ifaVar2.h1()) {
                                            ifaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (ifaVar2.h1()) {
                                            ifaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (ifaVar2.h1()) {
                                            ifaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    ifaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = ifaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = ifaVar.getChildAt(i2);
            fl4 fl4Var = this.c;
            if (childAt != fl4Var && RecyclerView.U(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(ifaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / ifaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rfa
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        ifa ifaVar2 = ifaVar;
                        switch (b4) {
                            case 0:
                                if (ifaVar2.h1()) {
                                    ifaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (ifaVar2.h1()) {
                                    ifaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (ifaVar2.h1()) {
                                    ifaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (fl4Var != null && fl4Var.getParent() == null) {
                ifaVar.addView(fl4Var);
                k89 layoutManager = ifaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(fl4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(fl4Var, (Property<fl4, Float>) View.ALPHA, fl4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new yp8(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rfa
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            ifa ifaVar2 = ifaVar;
                            switch (b4) {
                                case 0:
                                    if (ifaVar2.h1()) {
                                        ifaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (ifaVar2.h1()) {
                                        ifaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (ifaVar2.h1()) {
                                        ifaVar2.invalidate();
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
