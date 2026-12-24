// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class f91 extends FrameLayout {
    public final bi9 a;

    public f91(bi9 bi9Var, Context context) {
        super(context);
        this.a = bi9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(bi9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
