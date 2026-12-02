// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class b38 extends FrameLayout {
    public final w69 a;

    public b38(Context context) {
        super(context);
        w69 w69Var = new w69(context);
        this.a = w69Var;
        w69Var.setOnClickListener(new yu7(this, (byte) 5));
        int M = gl.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(w69Var, layoutParams);
        setPadding(0, gl.M(32.0f), 0, 0);
        setLayoutParams(new lc9(-1, -2));
    }
}
