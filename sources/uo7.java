// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class uo7 extends FrameLayout {
    public final FrameLayout a;

    public uo7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, tye.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
