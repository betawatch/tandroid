// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ks7 extends FrameLayout {
    public final FrameLayout a;

    public ks7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, o6f.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
