// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
