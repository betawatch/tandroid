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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fh9 {
    public final bi9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public fh9(bi9 bi9Var, boolean z) {
        this.a = bi9Var;
        this.e = z;
        bi9Var.setItemsEnterAnimator(this);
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
            bi9 bi9Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                bi9Var.invalidate();
                this.d = true;
                return;
            }
            bi9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        bi9 bi9Var = this.a;
        int childCount = bi9Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = bi9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof po4)) {
                view = childAt;
            }
        }
        ni9 layoutManager = bi9Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            bi9Var.removeView(view);
            this.c.add(view);
            bi9Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new sa8(this, (po4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        y42 y42Var = new y42(this, (po4) view, i, (byte) 3);
        this.h.add(y42Var);
        bi9Var.getViewTreeObserver().addOnPreDrawListener(y42Var);
    }
}
