// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pb9 {
    public final lc9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public pb9(lc9 lc9Var, boolean z) {
        this.a = lc9Var;
        this.e = z;
        lc9Var.setItemsEnterAnimator(this);
    }

    public final void a() {
        ArrayList arrayList = this.g;
        int i = 0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                ((AnimatorSet) arrayList2.get(i2)).end();
                ((AnimatorSet) arrayList2.get(i2)).cancel();
            }
        }
        arrayList.clear();
        while (true) {
            ArrayList arrayList3 = this.h;
            int size = arrayList3.size();
            lc9 lc9Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                lc9Var.invalidate();
                this.d = true;
                return;
            }
            lc9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        lc9 lc9Var = this.a;
        int childCount = lc9Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = lc9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof kn4)) {
                view = childAt;
            }
        }
        zc9 layoutManager = lc9Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            lc9Var.removeView(view);
            this.c.add(view);
            lc9Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new zi8(this, (kn4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        z42 z42Var = new z42(this, (kn4) view, i, (byte) 3);
        this.h.add(z42Var);
        lc9Var.getViewTreeObserver().addOnPreDrawListener(z42Var);
    }
}
