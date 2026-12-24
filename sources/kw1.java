// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kw1 extends LinearLayout {
    public final lw1[] a;

    public kw1(Context context) {
        super(context);
        this.a = new lw1[2];
    }

    public final void a(rs1 rs1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = rs1Var;
            addView(rs1Var, layoutParams);
        }
    }

    public lw1[] getButtons() {
        return this.a;
    }
}
