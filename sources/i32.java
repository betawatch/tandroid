// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i32 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i32(Object obj, fl4 fl4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = fl4Var;
        this.c = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v29 */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i;
        byte b = this.a;
        int i2 = this.c;
        fl4 fl4Var = this.b;
        Object obj = this.d;
        int i3 = 2;
        switch (b) {
            case 0:
                k32 k32Var = (k32) obj;
                l32 l32Var = k32Var.b0;
                l32Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = l32Var.N.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (0; i < childCount; i + 1) {
                    View childAt = l32Var.N.getChildAt(i);
                    if (fl4Var != null) {
                        l32Var.N.getClass();
                        i = RecyclerView.U(childAt) < i2 ? i + 1 : 0;
                    }
                    childAt.setAlpha(0.0f);
                    int min = (int) ((Math.min(l32Var.N.getMeasuredHeight(), Math.max(0, childAt.getTop())) / l32Var.N.getMeasuredHeight()) * 100.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay(min);
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new h32(this));
                k32Var.Y.d();
                animatorSet.start();
                if (fl4Var != null && fl4Var.getParent() == null) {
                    l32Var.N.addView(fl4Var);
                    k89 layoutManager = l32Var.N.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(fl4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fl4Var, (Property<fl4, Float>) View.ALPHA, fl4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new h32(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                nf2 nf2Var = (nf2) obj;
                nf2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = nf2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = nf2Var.c.getChildAt(i4);
                    if (childAt2 != fl4Var) {
                        nf2Var.c.getClass();
                        if (RecyclerView.U(childAt2) >= i2) {
                            childAt2.setAlpha(0.0f);
                            int min2 = (int) ((Math.min(nf2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / nf2Var.c.getMeasuredHeight()) * 100.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay(min2);
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (fl4Var != null && fl4Var.getParent() == null) {
                    nf2Var.c.addView(fl4Var);
                    k89 layoutManager2 = nf2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(fl4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(fl4Var, (Property<fl4, Float>) View.ALPHA, fl4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new ve2(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                oh4 oh4Var = (oh4) obj;
                oh4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                pv pvVar = oh4Var.b;
                int childCount3 = pvVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = pvVar.getChildAt(i5);
                    if (fl4Var != null) {
                        pvVar.getClass();
                        if (RecyclerView.U(childAt3) < i2) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    int min3 = (int) ((Math.min(pvVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / pvVar.getMeasuredHeight()) * 100.0f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay(min3);
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new gh4(this));
                oh4Var.p0.d();
                animatorSet3.start();
                if (fl4Var != null && fl4Var.getParent() == null) {
                    pvVar.addView(fl4Var);
                    k89 layoutManager3 = pvVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(fl4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(fl4Var, (Property<fl4, Float>) View.ALPHA, fl4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new gh4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                f79 f79Var = (f79) obj;
                SparseArray sparseArray = f79Var.b;
                a89 a89Var = f79Var.a;
                a89Var.getViewTreeObserver().removeOnPreDrawListener(this);
                f79Var.h.remove(this);
                int childCount4 = a89Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = a89Var.getChildAt(i6);
                    a89Var.getClass();
                    int U = RecyclerView.U(childAt4);
                    if (childAt4 != fl4Var && U >= i2 - 1 && sparseArray.get(U, null) == null) {
                        sparseArray.put(U, Float.valueOf(0.0f));
                        f79Var.d = true;
                        a89Var.invalidate();
                        float[] fArr = new float[i3];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new dy0(this, U, i3));
                        ofFloat7.addListener(new so(this, U, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(a89Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / a89Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i3 = 2;
                }
                f79Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new t38(this, animatorSet4, (byte) 11));
                return false;
        }
    }
}
