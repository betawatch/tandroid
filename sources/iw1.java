// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class iw1 extends LinearLayout {
    public final jw1[] a;

    public iw1(Context context) {
        super(context);
        this.a = new jw1[2];
    }

    public final void a(vs1 vs1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = vs1Var;
            addView(vs1Var, layoutParams);
        }
    }

    public jw1[] getButtons() {
        return this.a;
    }
}
