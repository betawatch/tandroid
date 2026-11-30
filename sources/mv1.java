// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mv1 extends LinearLayout {
    public final nv1[] a;

    public mv1(Context context) {
        super(context);
        this.a = new nv1[2];
    }

    public final void a(rr1 rr1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = rr1Var;
            addView(rr1Var, layoutParams);
        }
    }

    public nv1[] getButtons() {
        return this.a;
    }
}
