// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qw1 extends LinearLayout {
    public final rw1[] a;

    public qw1(Context context) {
        super(context);
        this.a = new rw1[2];
    }

    public final void a(vs1 vs1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = vs1Var;
            addView(vs1Var, layoutParams);
        }
    }

    public rw1[] getButtons() {
        return this.a;
    }
}
