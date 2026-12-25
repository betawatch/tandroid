// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cza implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ kya a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ nt4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ a1b e;

    public cza(a1b a1bVar, kya kyaVar, SparseBooleanArray sparseBooleanArray, nt4 nt4Var, int i) {
        this.e = a1bVar;
        this.a = kyaVar;
        this.b = sparseBooleanArray;
        this.c = nt4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a1b a1bVar = this.e;
        a1bVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final kya kyaVar = this.a;
        zn9 adapter = kyaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == a1bVar.n || adapter == a1bVar.s || adapter == a1bVar.x || adapter == a1bVar.w) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = kyaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int R = a1b.R(kyaVar.getChildAt(i));
                    if (R != 0 && sparseBooleanArray.get(R, false)) {
                        a1bVar.F1.put(R, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new da4((Object) this, R, (Object) kyaVar, (byte) 4));
                        ofFloat.addListener(new fp(this, R, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(kyaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / kyaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bza
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                kya kyaVar2 = kyaVar;
                                switch (b4) {
                                    case 0:
                                        if (kyaVar2.h1()) {
                                            kyaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (kyaVar2.h1()) {
                                            kyaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (kyaVar2.h1()) {
                                            kyaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    kyaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = kyaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = kyaVar.getChildAt(i2);
            nt4 nt4Var = this.c;
            if (childAt != nt4Var && RecyclerView.U(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(kyaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / kyaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bza
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        kya kyaVar2 = kyaVar;
                        switch (b4) {
                            case 0:
                                if (kyaVar2.h1()) {
                                    kyaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (kyaVar2.h1()) {
                                    kyaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (kyaVar2.h1()) {
                                    kyaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (nt4Var != null && nt4Var.getParent() == null) {
                kyaVar.addView(nt4Var);
                go9 layoutManager = kyaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(nt4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(nt4Var, (Property<nt4, Float>) View.ALPHA, nt4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new k49(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bza
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            kya kyaVar2 = kyaVar;
                            switch (b4) {
                                case 0:
                                    if (kyaVar2.h1()) {
                                        kyaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (kyaVar2.h1()) {
                                        kyaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (kyaVar2.h1()) {
                                        kyaVar2.invalidate();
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
