// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c0b implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ kza a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ pt4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ a2b e;

    public c0b(a2b a2bVar, kza kzaVar, SparseBooleanArray sparseBooleanArray, pt4 pt4Var, int i) {
        this.e = a2bVar;
        this.a = kzaVar;
        this.b = sparseBooleanArray;
        this.c = pt4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a2b a2bVar = this.e;
        a2bVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final kza kzaVar = this.a;
        zo9 adapter = kzaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == a2bVar.n || adapter == a2bVar.s || adapter == a2bVar.x || adapter == a2bVar.w) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = kzaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int R = a2b.R(kzaVar.getChildAt(i));
                    if (R != 0 && sparseBooleanArray.get(R, false)) {
                        a2bVar.F1.put(R, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new fa4(this, R, kzaVar, (byte) 4));
                        ofFloat.addListener(new fp(this, R, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(kzaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / kzaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: b0b
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                kza kzaVar2 = kzaVar;
                                switch (b4) {
                                    case 0:
                                        if (kzaVar2.h1()) {
                                            kzaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (kzaVar2.h1()) {
                                            kzaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (kzaVar2.h1()) {
                                            kzaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    kzaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = kzaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = kzaVar.getChildAt(i2);
            pt4 pt4Var = this.c;
            if (childAt != pt4Var && RecyclerView.U(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(kzaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / kzaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: b0b
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        kza kzaVar2 = kzaVar;
                        switch (b4) {
                            case 0:
                                if (kzaVar2.h1()) {
                                    kzaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (kzaVar2.h1()) {
                                    kzaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (kzaVar2.h1()) {
                                    kzaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (pt4Var != null && pt4Var.getParent() == null) {
                kzaVar.addView(pt4Var);
                gp9 layoutManager = kzaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(pt4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(pt4Var, (Property<pt4, Float>) View.ALPHA, pt4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new j59(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: b0b
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            kza kzaVar2 = kzaVar;
                            switch (b4) {
                                case 0:
                                    if (kzaVar2.h1()) {
                                        kzaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (kzaVar2.h1()) {
                                        kzaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (kzaVar2.h1()) {
                                        kzaVar2.invalidate();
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
