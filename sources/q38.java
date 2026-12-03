// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q38 extends FrameLayout {
    public final n79 a;

    public q38(Context context) {
        super(context);
        n79 n79Var = new n79(context);
        this.a = n79Var;
        n79Var.setOnClickListener(new nv7(this, (byte) 5));
        int M = ol.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(n79Var, layoutParams);
        setPadding(0, ol.M(32.0f), 0, 0);
        setLayoutParams(new ad9(-1, -2));
    }
}
