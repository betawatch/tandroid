// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d91 extends FrameLayout {
    public final rb9 a;

    public d91(rb9 rb9Var, Context context) {
        super(context);
        this.a = rb9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(rb9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
