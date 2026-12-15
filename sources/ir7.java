// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ir7 extends FrameLayout {
    public final FrameLayout a;

    public ir7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, l3f.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
