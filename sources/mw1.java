// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mw1 extends LinearLayout {
    public final nw1[] a;

    public mw1(Context context) {
        super(context);
        this.a = new nw1[2];
    }

    public final void a(qs1 qs1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = qs1Var;
            addView(qs1Var, layoutParams);
        }
    }

    public nw1[] getButtons() {
        return this.a;
    }
}
