// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class i91 extends FrameLayout {
    public final dg9 a;

    public i91(dg9 dg9Var, Context context) {
        super(context);
        this.a = dg9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(dg9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
