// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class n68 extends FrameLayout {
    public final la9 a;

    public n68(Context context) {
        super(context);
        la9 la9Var = new la9(context);
        this.a = la9Var;
        la9Var.setOnClickListener(new sc7(this, (byte) 8));
        int M = bm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(la9Var, layoutParams);
        setPadding(0, bm.M(32.0f), 0, 0);
        setLayoutParams(new uf9(-1, -2));
    }
}
