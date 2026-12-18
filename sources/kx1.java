// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kx1 extends LinearLayout {
    public final lx1[] a;

    public kx1(Context context) {
        super(context);
        this.a = new lx1[2];
    }

    public final void a(qt1 qt1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = qt1Var;
            addView(qt1Var, layoutParams);
        }
    }

    public lx1[] getButtons() {
        return this.a;
    }
}
