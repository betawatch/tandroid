// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
