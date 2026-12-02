// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class eo7 extends FrameLayout {
    public final FrameLayout a;

    public eo7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, vxe.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
