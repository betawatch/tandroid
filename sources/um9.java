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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class um9 {
    public final pn9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public um9(pn9 pn9Var, boolean z) {
        this.a = pn9Var;
        this.e = z;
        pn9Var.setItemsEnterAnimator(this);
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
            pn9 pn9Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                pn9Var.invalidate();
                this.d = true;
                return;
            }
            pn9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        pn9 pn9Var = this.a;
        int childCount = pn9Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = pn9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof ht4)) {
                view = childAt;
            }
        }
        bo9 layoutManager = pn9Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            pn9Var.removeView(view);
            this.c.add(view);
            pn9Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new ag8(this, (ht4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        v62 v62Var = new v62(this, (ht4) view, i, (byte) 3);
        this.h.add(v62Var);
        pn9Var.getViewTreeObserver().addOnPreDrawListener(v62Var);
    }
}
