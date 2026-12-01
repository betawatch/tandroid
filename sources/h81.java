// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class h81 extends FrameLayout {
    public final tb9 a;

    public h81(tb9 tb9Var, Context context) {
        super(context);
        this.a = tb9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(tb9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
