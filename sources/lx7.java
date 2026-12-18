// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class lx7 extends FrameLayout {
    public final FrameLayout a;

    public lx7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, zdf.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
