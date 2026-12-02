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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qb9 {
    public final mc9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public qb9(mc9 mc9Var, boolean z) {
        this.a = mc9Var;
        this.e = z;
        mc9Var.setItemsEnterAnimator(this);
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
            mc9 mc9Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                mc9Var.invalidate();
                this.d = true;
                return;
            }
            mc9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        mc9 mc9Var = this.a;
        int childCount = mc9Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = mc9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof ln4)) {
                view = childAt;
            }
        }
        ad9 layoutManager = mc9Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            mc9Var.removeView(view);
            this.c.add(view);
            mc9Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new aj8(this, (ln4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        z42 z42Var = new z42(this, (ln4) view, i, (byte) 3);
        this.h.add(z42Var);
        mc9Var.getViewTreeObserver().addOnPreDrawListener(z42Var);
    }
}
