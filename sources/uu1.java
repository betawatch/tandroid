// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uu1 extends LinearLayout {
    public final vu1[] a;

    public uu1(Context context) {
        super(context);
        this.a = new vu1[2];
    }

    public final void a(rr1 rr1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = rr1Var;
            addView(rr1Var, layoutParams);
        }
    }

    public vu1[] getButtons() {
        return this.a;
    }
}
