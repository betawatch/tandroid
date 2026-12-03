// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class u81 extends FrameLayout {
    public final mc9 a;

    public u81(mc9 mc9Var, Context context) {
        super(context);
        this.a = mc9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(mc9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
