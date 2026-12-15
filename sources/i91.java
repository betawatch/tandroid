// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class i91 extends FrameLayout {
    public final ag9 a;

    public i91(ag9 ag9Var, Context context) {
        super(context);
        this.a = ag9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(ag9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
