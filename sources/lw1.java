// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class lw1 extends LinearLayout {
    public final mw1[] a;

    public lw1(Context context) {
        super(context);
        this.a = new mw1[2];
    }

    public final void a(ps1 ps1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = ps1Var;
            addView(ps1Var, layoutParams);
        }
    }

    public mw1[] getButtons() {
        return this.a;
    }
}
