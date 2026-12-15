// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rw1 extends LinearLayout {
    public final sw1[] a;

    public rw1(Context context) {
        super(context);
        this.a = new sw1[2];
    }

    public final void a(ys1 ys1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = ys1Var;
            addView(ys1Var, layoutParams);
        }
    }

    public sw1[] getButtons() {
        return this.a;
    }
}
