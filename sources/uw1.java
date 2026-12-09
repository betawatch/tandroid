// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uw1 extends LinearLayout {
    public final vw1[] a;

    public uw1(Context context) {
        super(context);
        this.a = new vw1[2];
    }

    public final void a(at1 at1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = at1Var;
            addView(at1Var, layoutParams);
        }
    }

    public vw1[] getButtons() {
        return this.a;
    }
}
