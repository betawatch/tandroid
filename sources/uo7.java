// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class uo7 extends FrameLayout {
    public final FrameLayout a;

    public uo7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, sye.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
