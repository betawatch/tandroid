// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sa1 extends FrameLayout {
    public final pn9 a;

    public sa1(pn9 pn9Var, Context context) {
        super(context);
        this.a = pn9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(pn9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
