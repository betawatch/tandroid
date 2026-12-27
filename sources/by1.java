// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class by1 extends LinearLayout {
    public final cy1[] a;

    public by1(Context context) {
        super(context);
        this.a = new cy1[2];
    }

    public final void a(fu1 fu1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = fu1Var;
            addView(fu1Var, layoutParams);
        }
    }

    public cy1[] getButtons() {
        return this.a;
    }
}
