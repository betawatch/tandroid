// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a38 extends FrameLayout {
    public final u69 a;

    public a38(Context context) {
        super(context);
        u69 u69Var = new u69(context);
        this.a = u69Var;
        u69Var.setOnClickListener(new xu7(this, (byte) 5));
        int M = gl.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(u69Var, layoutParams);
        setPadding(0, gl.M(32.0f), 0, 0);
        setLayoutParams(new kc9(-1, -2));
    }
}
