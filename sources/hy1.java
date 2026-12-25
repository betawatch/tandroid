// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hy1 extends LinearLayout {
    public final iy1[] a;

    public hy1(Context context) {
        super(context);
        this.a = new iy1[2];
    }

    public final void a(lu1 lu1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = lu1Var;
            addView(lu1Var, layoutParams);
        }
    }

    public iy1[] getButtons() {
        return this.a;
    }
}
