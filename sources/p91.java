// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p91 extends FrameLayout {
    public final ch9 a;

    public p91(ch9 ch9Var, Context context) {
        super(context);
        this.a = ch9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(ch9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
