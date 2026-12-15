// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class gr7 extends FrameLayout {
    public final FrameLayout a;

    public gr7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, j3f.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
