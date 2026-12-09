// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f91 extends FrameLayout {
    public final hf9 a;

    public f91(hf9 hf9Var, Context context) {
        super(context);
        this.a = hf9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(hf9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
