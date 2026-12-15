// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i91 extends FrameLayout {
    public final gg9 a;

    public i91(gg9 gg9Var, Context context) {
        super(context);
        this.a = gg9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(gg9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
