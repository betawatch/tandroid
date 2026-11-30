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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q89 {
    public final l99 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public q89(l99 l99Var, boolean z) {
        this.a = l99Var;
        this.e = z;
        l99Var.setItemsEnterAnimator(this);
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
            l99 l99Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                l99Var.invalidate();
                this.d = true;
                return;
            }
            l99Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        l99 l99Var = this.a;
        int childCount = l99Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = l99Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof pl4)) {
                view = childAt;
            }
        }
        y99 layoutManager = l99Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            l99Var.removeView(view);
            this.c.add(view);
            l99Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new xf8(this, (pl4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        w32 w32Var = new w32(this, (pl4) view, i, (byte) 3);
        this.h.add(w32Var);
        l99Var.getViewTreeObserver().addOnPreDrawListener(w32Var);
    }
}
