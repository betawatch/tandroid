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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kf9 {
    public final gg9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public kf9(gg9 gg9Var, boolean z) {
        this.a = gg9Var;
        this.e = z;
        gg9Var.setItemsEnterAnimator(this);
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
            gg9 gg9Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                gg9Var.invalidate();
                this.d = true;
                return;
            }
            gg9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        gg9 gg9Var = this.a;
        int childCount = gg9Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = gg9Var.getChildAt(i2);
            if (RecyclerView.T(childAt) >= 0 && (childAt instanceof ro4)) {
                view = childAt;
            }
        }
        sg9 layoutManager = gg9Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            gg9Var.removeView(view);
            this.c.add(view);
            gg9Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new c98(this, (ro4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        e52 e52Var = new e52(this, (ro4) view, i, (byte) 3);
        this.h.add(e52Var);
        gg9Var.getViewTreeObserver().addOnPreDrawListener(e52Var);
    }
}
