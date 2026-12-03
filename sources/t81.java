// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class t81 extends FrameLayout {
    public final mc9 a;

    public t81(mc9 mc9Var, Context context) {
        super(context);
        this.a = mc9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(mc9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
