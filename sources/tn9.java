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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tn9 {
    public final oo9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public tn9(oo9 oo9Var, boolean z) {
        this.a = oo9Var;
        this.e = z;
        oo9Var.setItemsEnterAnimator(this);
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
            oo9 oo9Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                oo9Var.invalidate();
                this.d = true;
                return;
            }
            oo9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        oo9 oo9Var = this.a;
        int childCount = oo9Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = oo9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof it4)) {
                view = childAt;
            }
        }
        ap9 layoutManager = oo9Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            oo9Var.removeView(view);
            this.c.add(view);
            oo9Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new ah8(this, (it4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        w62 w62Var = new w62(this, (it4) view, i, (byte) 3);
        this.h.add(w62Var);
        oo9Var.getViewTreeObserver().addOnPreDrawListener(w62Var);
    }
}
