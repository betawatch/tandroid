// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o91 extends FrameLayout {
    public final kf9 a;

    public o91(kf9 kf9Var, Context context) {
        super(context);
        this.a = kf9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(kf9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
