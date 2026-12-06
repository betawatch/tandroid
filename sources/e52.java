// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e52 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e52(Object obj, wn4 wn4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = wn4Var;
        this.c = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i;
        byte b = this.a;
        int i2 = this.c;
        wn4 wn4Var = this.b;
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
                    if (wn4Var != null) {
                        h52Var.K.getClass();
                        i = RecyclerView.S(childAt) < i2 ? i + 1 : 0;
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
                if (wn4Var != null && wn4Var.getParent() == null) {
                    h52Var.K.addView(wn4Var);
                    pe9 layoutManager = h52Var.K.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(wn4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(wn4Var, (Property<wn4, Float>) View.ALPHA, wn4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new d52(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                wh2 wh2Var = (wh2) obj;
                wh2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = wh2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = wh2Var.c.getChildAt(i4);
                    if (childAt2 != wn4Var) {
                        wh2Var.c.getClass();
                        if (RecyclerView.S(childAt2) >= i2) {
                            childAt2.setAlpha(0.0f);
                            int min2 = (int) ((Math.min(wh2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / wh2Var.c.getMeasuredHeight()) * 100.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay(min2);
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (wn4Var != null && wn4Var.getParent() == null) {
                    wh2Var.c.addView(wn4Var);
                    pe9 layoutManager2 = wh2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(wn4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(wn4Var, (Property<wn4, Float>) View.ALPHA, wn4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new f91(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                gk4 gk4Var = (gk4) obj;
                gk4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                xu xuVar = gk4Var.b;
                int childCount3 = xuVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = xuVar.getChildAt(i5);
                    if (wn4Var != null) {
                        xuVar.getClass();
                        if (RecyclerView.S(childAt3) < i2) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    int min3 = (int) ((Math.min(xuVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / xuVar.getMeasuredHeight()) * 100.0f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay(min3);
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new vj4(this));
                gk4Var.m0.d();
                animatorSet3.start();
                if (wn4Var != null && wn4Var.getParent() == null) {
                    xuVar.addView(wn4Var);
                    pe9 layoutManager3 = xuVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(wn4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(wn4Var, (Property<wn4, Float>) View.ALPHA, wn4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new vj4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                gd9 gd9Var = (gd9) obj;
                SparseArray sparseArray = gd9Var.b;
                ce9 ce9Var = gd9Var.a;
                ce9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                gd9Var.h.remove(this);
                int childCount4 = ce9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = ce9Var.getChildAt(i6);
                    ce9Var.getClass();
                    int S = RecyclerView.S(childAt4);
                    if (childAt4 != wn4Var && S >= i2 - 1 && sparseArray.get(S, null) == null) {
                        sparseArray.put(S, Float.valueOf(0.0f));
                        gd9Var.d = true;
                        ce9Var.invalidate();
                        float[] fArr = new float[i3];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new gy0(this, S, (byte) 3));
                        ofFloat7.addListener(new vn(this, S, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(ce9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / ce9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i3 = 2;
                }
                gd9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new li8(this, animatorSet4, (byte) 9));
                return false;
        }
    }
}
