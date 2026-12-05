// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u81 extends FrameLayout {
    public final td9 a;

    public u81(td9 td9Var, Context context) {
        super(context);
        this.a = td9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(td9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
