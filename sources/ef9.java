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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ef9 {
    public final ag9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public ef9(ag9 ag9Var, boolean z) {
        this.a = ag9Var;
        this.e = z;
        ag9Var.setItemsEnterAnimator(this);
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
            ag9 ag9Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                ag9Var.invalidate();
                this.d = true;
                return;
            }
            ag9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        ag9 ag9Var = this.a;
        int childCount = ag9Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ag9Var.getChildAt(i2);
            if (RecyclerView.T(childAt) >= 0 && (childAt instanceof oo4)) {
                view = childAt;
            }
        }
        mg9 layoutManager = ag9Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            ag9Var.removeView(view);
            this.c.add(view);
            ag9Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new w88(this, (oo4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        e52 e52Var = new e52(this, (oo4) view, i, (byte) 3);
        this.h.add(e52Var);
        ag9Var.getViewTreeObserver().addOnPreDrawListener(e52Var);
    }
}
