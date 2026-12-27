// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ty7 extends FrameLayout {
    public final FrameLayout a;

    public ty7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, tzg.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
