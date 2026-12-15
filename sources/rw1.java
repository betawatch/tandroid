// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
