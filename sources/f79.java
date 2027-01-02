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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f79 {
    public final a89 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public f79(a89 a89Var, boolean z) {
        this.a = a89Var;
        this.e = z;
        a89Var.setItemsEnterAnimator(this);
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
            a89 a89Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                a89Var.invalidate();
                this.d = true;
                return;
            }
            a89Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        a89 a89Var = this.a;
        int childCount = a89Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = a89Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof fl4)) {
                view = childAt;
            }
        }
        k89 layoutManager = a89Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            a89Var.removeView(view);
            this.c.add(view);
            a89Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new t38(this, (fl4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        i32 i32Var = new i32(this, (fl4) view, i, (byte) 3);
        this.h.add(i32Var);
        a89Var.getViewTreeObserver().addOnPreDrawListener(i32Var);
    }
}
