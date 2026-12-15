// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e52 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e52(Object obj, qo4 qo4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = qo4Var;
        this.c = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i;
        byte b = this.a;
        int i2 = this.c;
        qo4 qo4Var = this.b;
        Object obj = this.d;
        int i3 = 2;
        switch (b) {
            case 0:
                g52 g52Var = (g52) obj;
                h52 h52Var = g52Var.Y;
                h52Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = h52Var.K.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (0; i < childCount; i + 1) {
                    View childAt = h52Var.K.getChildAt(i);
                    if (qo4Var != null) {
                        h52Var.K.getClass();
                        i = RecyclerView.T(childAt) < i2 ? i + 1 : 0;
                    }
                    childAt.setAlpha(0.0f);
                    int min = (int) ((Math.min(h52Var.K.getMeasuredHeight(), Math.max(0, childAt.getTop())) / h52Var.K.getMeasuredHeight()) * 100.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay(min);
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new d52(this));
                g52Var.V.d();
                animatorSet.start();
                if (qo4Var != null && qo4Var.getParent() == null) {
                    h52Var.K.addView(qo4Var);
                    pg9 layoutManager = h52Var.K.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(qo4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qo4Var, (Property<qo4, Float>) View.ALPHA, qo4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new d52(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                ji2 ji2Var = (ji2) obj;
                ji2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = ji2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = ji2Var.c.getChildAt(i4);
                    if (childAt2 != qo4Var) {
                        ji2Var.c.getClass();
                        if (RecyclerView.T(childAt2) >= i2) {
                            childAt2.setAlpha(0.0f);
                            int min2 = (int) ((Math.min(ji2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / ji2Var.c.getMeasuredHeight()) * 100.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay(min2);
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (qo4Var != null && qo4Var.getParent() == null) {
                    ji2Var.c.addView(qo4Var);
                    pg9 layoutManager2 = ji2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(qo4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(qo4Var, (Property<qo4, Float>) View.ALPHA, qo4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new o91(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                yk4 yk4Var = (yk4) obj;
                yk4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                cv cvVar = yk4Var.b;
                int childCount3 = cvVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = cvVar.getChildAt(i5);
                    if (qo4Var != null) {
                        cvVar.getClass();
                        if (RecyclerView.T(childAt3) < i2) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    int min3 = (int) ((Math.min(cvVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / cvVar.getMeasuredHeight()) * 100.0f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay(min3);
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new nk4(this));
                yk4Var.m0.d();
                animatorSet3.start();
                if (qo4Var != null && qo4Var.getParent() == null) {
                    cvVar.addView(qo4Var);
                    pg9 layoutManager3 = cvVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(qo4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(qo4Var, (Property<qo4, Float>) View.ALPHA, qo4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new nk4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                hf9 hf9Var = (hf9) obj;
                SparseArray sparseArray = hf9Var.b;
                dg9 dg9Var = hf9Var.a;
                dg9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                hf9Var.h.remove(this);
                int childCount4 = dg9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = dg9Var.getChildAt(i6);
                    dg9Var.getClass();
                    int T = RecyclerView.T(childAt4);
                    if (childAt4 != qo4Var && T >= i2 - 1 && sparseArray.get(T, null) == null) {
                        sparseArray.put(T, Float.valueOf(0.0f));
                        hf9Var.d = true;
                        dg9Var.invalidate();
                        float[] fArr = new float[i3];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new ly0(this, T, (byte) 3));
                        ofFloat7.addListener(new eo(this, T, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(dg9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / dg9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i3 = 2;
                }
                hf9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new z88(this, animatorSet4, (byte) 10));
                return false;
        }
    }
}
