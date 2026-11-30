// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class cm7 extends FrameLayout {
    public final FrameLayout a;

    public cm7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, que.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
