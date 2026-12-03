// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t81 extends FrameLayout {
    public final lc9 a;

    public t81(lc9 lc9Var, Context context) {
        super(context);
        this.a = lc9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(lc9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
