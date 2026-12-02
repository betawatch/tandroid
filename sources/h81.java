// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class h81 extends FrameLayout {
    public final ub9 a;

    public h81(ub9 ub9Var, Context context) {
        super(context);
        this.a = ub9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(ub9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
