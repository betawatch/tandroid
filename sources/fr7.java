// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class fr7 extends FrameLayout {
    public final FrameLayout a;

    public fr7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, h3f.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
