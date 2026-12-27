// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uza implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ bza a;
    public final /* synthetic */ SparseBooleanArray b;
    public final /* synthetic */ it4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ s1b e;

    public uza(s1b s1bVar, bza bzaVar, SparseBooleanArray sparseBooleanArray, it4 it4Var, int i) {
        this.e = s1bVar;
        this.a = bzaVar;
        this.b = sparseBooleanArray;
        this.c = it4Var;
        this.d = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        s1b s1bVar = this.e;
        s1bVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final bza bzaVar = this.a;
        to9 adapter = bzaVar.getAdapter();
        final byte b = 2;
        final byte b2 = 1;
        final byte b3 = 0;
        if (adapter == s1bVar.n || adapter == s1bVar.s || adapter == s1bVar.x || adapter == s1bVar.w) {
            SparseBooleanArray sparseBooleanArray = this.b;
            if (sparseBooleanArray != null) {
                int childCount = bzaVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    int R = s1b.R(bzaVar.getChildAt(i));
                    if (R != 0 && sparseBooleanArray.get(R, false)) {
                        s1bVar.F1.put(R, Float.valueOf(0.0f));
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new z94((Object) this, R, (Object) bzaVar, (byte) 4));
                        ofFloat.addListener(new dp(this, R, (byte) 11));
                        ofFloat.setStartDelay((int) ((Math.min(bzaVar.getMeasuredHeight(), Math.max(0, r10.getTop())) / bzaVar.getMeasuredHeight()) * 100.0f));
                        ofFloat.setDuration(250L);
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tza
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b4 = b3;
                                bza bzaVar2 = bzaVar;
                                switch (b4) {
                                    case 0:
                                        if (bzaVar2.h1()) {
                                            bzaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (bzaVar2.h1()) {
                                            bzaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (bzaVar2.h1()) {
                                            bzaVar2.invalidate();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ofFloat.start();
                    }
                    bzaVar.invalidate();
                }
            }
            return true;
        }
        int childCount2 = bzaVar.getChildCount();
        AnimatorSet animatorSet = new AnimatorSet();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt = bzaVar.getChildAt(i2);
            it4 it4Var = this.c;
            if (childAt != it4Var && RecyclerView.U(childAt) >= this.d - 1) {
                childAt.setAlpha(0.0f);
                int min = (int) ((Math.min(bzaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / bzaVar.getMeasuredHeight()) * 100.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                ofFloat2.setStartDelay(min);
                ofFloat2.setDuration(200L);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tza
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        bza bzaVar2 = bzaVar;
                        switch (b4) {
                            case 0:
                                if (bzaVar2.h1()) {
                                    bzaVar2.invalidate();
                                    break;
                                }
                                break;
                            case 1:
                                if (bzaVar2.h1()) {
                                    bzaVar2.invalidate();
                                    break;
                                }
                                break;
                            default:
                                if (bzaVar2.h1()) {
                                    bzaVar2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                animatorSet.playTogether(ofFloat2);
            }
            if (it4Var != null && it4Var.getParent() == null) {
                bzaVar.addView(it4Var);
                ap9 layoutManager = bzaVar.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.L(it4Var);
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(it4Var, (Property<it4, Float>) View.ALPHA, it4Var.getAlpha(), 0.0f);
                    ofFloat3.addListener(new e59(this, layoutManager));
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tza
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b;
                            bza bzaVar2 = bzaVar;
                            switch (b4) {
                                case 0:
                                    if (bzaVar2.h1()) {
                                        bzaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (bzaVar2.h1()) {
                                        bzaVar2.invalidate();
                                        break;
                                    }
                                    break;
                                default:
                                    if (bzaVar2.h1()) {
                                        bzaVar2.invalidate();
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
