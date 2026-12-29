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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hg9 {
    public final ch9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public hg9(ch9 ch9Var, boolean z) {
        this.a = ch9Var;
        this.e = z;
        ch9Var.setItemsEnterAnimator(this);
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
            ch9 ch9Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                ch9Var.invalidate();
                this.d = true;
                return;
            }
            ch9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        ch9 ch9Var = this.a;
        int childCount = ch9Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ch9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof lp4)) {
                view = childAt;
            }
        }
        nh9 layoutManager = ch9Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            ch9Var.removeView(view);
            this.c.add(view);
            ch9Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new wa8(this, (lp4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        z42 z42Var = new z42(this, (lp4) view, i, (byte) 3);
        this.h.add(z42Var);
        ch9Var.getViewTreeObserver().addOnPreDrawListener(z42Var);
    }
}
