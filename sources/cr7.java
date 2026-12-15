// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class cr7 extends FrameLayout {
    public final FrameLayout a;

    public cr7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, x2f.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
