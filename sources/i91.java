// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i91 extends FrameLayout {
    public final eg9 a;

    public i91(eg9 eg9Var, Context context) {
        super(context);
        this.a = eg9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(eg9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
