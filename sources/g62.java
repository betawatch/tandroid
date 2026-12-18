// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g62 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ js4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g62(Object obj, js4 js4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = js4Var;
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
        js4 js4Var = this.b;
        Object obj = this.d;
        int i3 = 2;
        switch (b) {
            case 0:
                i62 i62Var = (i62) obj;
                j62 j62Var = i62Var.b0;
                j62Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = j62Var.N.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (0; i < childCount; i + 1) {
                    View childAt = j62Var.N.getChildAt(i);
                    if (js4Var != null) {
                        j62Var.N.getClass();
                        i = RecyclerView.U(childAt) < i2 ? i + 1 : 0;
                    }
                    childAt.setAlpha(0.0f);
                    int min = (int) ((Math.min(j62Var.N.getMeasuredHeight(), Math.max(0, childAt.getTop())) / j62Var.N.getMeasuredHeight()) * 100.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay(min);
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new f62(this));
                i62Var.Y.d();
                animatorSet.start();
                if (js4Var != null && js4Var.getParent() == null) {
                    j62Var.N.addView(js4Var);
                    nn9 layoutManager = j62Var.N.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(js4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(js4Var, (Property<js4, Float>) View.ALPHA, js4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new f62(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                mj2 mj2Var = (mj2) obj;
                mj2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = mj2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = mj2Var.c.getChildAt(i4);
                    if (childAt2 != js4Var) {
                        mj2Var.c.getClass();
                        if (RecyclerView.U(childAt2) >= i2) {
                            childAt2.setAlpha(0.0f);
                            int min2 = (int) ((Math.min(mj2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / mj2Var.c.getMeasuredHeight()) * 100.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay(min2);
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (js4Var != null && js4Var.getParent() == null) {
                    mj2Var.c.addView(js4Var);
                    nn9 layoutManager2 = mj2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(js4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(js4Var, (Property<js4, Float>) View.ALPHA, js4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new fa1(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                po4 po4Var = (po4) obj;
                po4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ev evVar = po4Var.b;
                int childCount3 = evVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = evVar.getChildAt(i5);
                    if (js4Var != null) {
                        evVar.getClass();
                        if (RecyclerView.U(childAt3) < i2) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    int min3 = (int) ((Math.min(evVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / evVar.getMeasuredHeight()) * 100.0f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay(min3);
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new eo4(this));
                po4Var.p0.d();
                animatorSet3.start();
                if (js4Var != null && js4Var.getParent() == null) {
                    evVar.addView(js4Var);
                    nn9 layoutManager3 = evVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(js4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(js4Var, (Property<js4, Float>) View.ALPHA, js4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new eo4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                fm9 fm9Var = (fm9) obj;
                SparseArray sparseArray = fm9Var.b;
                bn9 bn9Var = fm9Var.a;
                bn9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                fm9Var.h.remove(this);
                int childCount4 = bn9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = bn9Var.getChildAt(i6);
                    bn9Var.getClass();
                    int U = RecyclerView.U(childAt4);
                    if (childAt4 != js4Var && U >= i2 - 1 && sparseArray.get(U, null) == null) {
                        sparseArray.put(U, Float.valueOf(0.0f));
                        fm9Var.d = true;
                        bn9Var.invalidate();
                        float[] fArr = new float[i3];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new zy0(this, U, i3));
                        ofFloat7.addListener(new fo(this, U, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(bn9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / bn9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i3 = 2;
                }
                fm9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new sf8(this, animatorSet4, (byte) 10));
                return false;
        }
    }
}
