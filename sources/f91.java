// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class f91 extends FrameLayout {
    public final bi9 a;

    public f91(bi9 bi9Var, Context context) {
        super(context);
        this.a = bi9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(bi9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
