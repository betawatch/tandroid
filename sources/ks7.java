// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ks7 extends FrameLayout {
    public final FrameLayout a;

    public ks7(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        addView(frameLayout, n6f.e(-1, -2, 80));
    }

    public FrameLayout getContent() {
        return this.a;
    }
}
