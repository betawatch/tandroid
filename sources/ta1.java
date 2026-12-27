// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ta1 extends FrameLayout {
    public final oo9 a;

    public ta1(oo9 oo9Var, Context context) {
        super(context);
        this.a = oo9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(oo9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
