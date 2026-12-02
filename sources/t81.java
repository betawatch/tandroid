// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class t81 extends FrameLayout {
    public final mc9 a;

    public t81(mc9 mc9Var, Context context) {
        super(context);
        this.a = mc9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(mc9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
