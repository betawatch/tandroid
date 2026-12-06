// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g58 extends FrameLayout {
    public final g99 a;

    public g58(Context context) {
        super(context);
        g99 g99Var = new g99(context);
        this.a = g99Var;
        g99Var.setOnClickListener(new os7(this, (byte) 6));
        int M = ul.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(g99Var, layoutParams);
        setPadding(0, ul.M(32.0f), 0, 0);
        setLayoutParams(new qe9(-1, -2));
    }
}
