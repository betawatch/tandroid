// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f91 extends FrameLayout {
    public final ye9 a;

    public f91(ye9 ye9Var, Context context) {
        super(context);
        this.a = ye9Var;
        setClipChildren(false);
        setClipToPadding(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(ye9Var, new FrameLayout.LayoutParams(-1, -1));
    }
}
