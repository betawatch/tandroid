// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v32 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ v32(Object obj, zm4 zm4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = zm4Var;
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
        zm4 zm4Var = this.b;
        Object obj = this.d;
        int i3 = 2;
        switch (b) {
            case 0:
                x32 x32Var = (x32) obj;
                y32 y32Var = x32Var.b0;
                y32Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = y32Var.N.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (0; i < childCount; i + 1) {
                    View childAt = y32Var.N.getChildAt(i);
                    if (zm4Var != null) {
                        y32Var.N.getClass();
                        i = RecyclerView.U(childAt) < i2 ? i + 1 : 0;
                    }
                    childAt.setAlpha(0.0f);
                    int min = (int) ((Math.min(y32Var.N.getMeasuredHeight(), Math.max(0, childAt.getTop())) / y32Var.N.getMeasuredHeight()) * 100.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay(min);
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new u32(this));
                x32Var.Y.d();
                animatorSet.start();
                if (zm4Var != null && zm4Var.getParent() == null) {
                    y32Var.N.addView(zm4Var);
                    cc9 layoutManager = y32Var.N.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(zm4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(zm4Var, (Property<zm4, Float>) View.ALPHA, zm4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new u32(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                ig2 ig2Var = (ig2) obj;
                ig2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = ig2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = ig2Var.c.getChildAt(i4);
                    if (childAt2 != zm4Var) {
                        ig2Var.c.getClass();
                        if (RecyclerView.U(childAt2) >= i2) {
                            childAt2.setAlpha(0.0f);
                            int min2 = (int) ((Math.min(ig2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / ig2Var.c.getMeasuredHeight()) * 100.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay(min2);
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (zm4Var != null && zm4Var.getParent() == null) {
                    ig2Var.c.addView(zm4Var);
                    cc9 layoutManager2 = ig2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(zm4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(zm4Var, (Property<zm4, Float>) View.ALPHA, zm4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new qf2(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                hj4 hj4Var = (hj4) obj;
                hj4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                pv pvVar = hj4Var.b;
                int childCount3 = pvVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = pvVar.getChildAt(i5);
                    if (zm4Var != null) {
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
                animatorSet3.addListener(new yi4(this));
                hj4Var.p0.d();
                animatorSet3.start();
                if (zm4Var != null && zm4Var.getParent() == null) {
                    pvVar.addView(zm4Var);
                    cc9 layoutManager3 = pvVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(zm4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(zm4Var, (Property<zm4, Float>) View.ALPHA, zm4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new yi4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                wa9 wa9Var = (wa9) obj;
                SparseArray sparseArray = wa9Var.b;
                rb9 rb9Var = wa9Var.a;
                rb9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                wa9Var.h.remove(this);
                int childCount4 = rb9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = rb9Var.getChildAt(i6);
                    rb9Var.getClass();
                    int U = RecyclerView.U(childAt4);
                    if (childAt4 != zm4Var && U >= i2 - 1 && sparseArray.get(U, null) == null) {
                        sparseArray.put(U, Float.valueOf(0.0f));
                        wa9Var.d = true;
                        rb9Var.invalidate();
                        float[] fArr = new float[i3];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new iy0(this, U, i3));
                        ofFloat7.addListener(new so(this, U, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(rb9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / rb9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i3 = 2;
                }
                wa9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new j68(this, animatorSet4, (byte) 11));
                return false;
        }
    }
}
