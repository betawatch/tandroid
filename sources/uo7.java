// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
