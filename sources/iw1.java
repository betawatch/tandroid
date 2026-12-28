// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class iw1 extends LinearLayout {
    public final jw1[] a;

    public iw1(Context context) {
        super(context);
        this.a = new jw1[2];
    }

    public final void a(ts1 ts1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = ts1Var;
            addView(ts1Var, layoutParams);
        }
    }

    public jw1[] getButtons() {
        return this.a;
    }
}
