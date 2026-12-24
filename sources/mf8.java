// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mf8 extends FrameLayout {
    public final yj9 a;

    public mf8(Context context) {
        super(context);
        yj9 yj9Var = new yj9(context);
        this.a = yj9Var;
        yj9Var.setOnClickListener(new jx6(this, (byte) 11));
        int M = cn.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(yj9Var, layoutParams);
        setPadding(0, cn.M(32.0f), 0, 0);
        setLayoutParams(new hp9(-1, -2));
    }
}
