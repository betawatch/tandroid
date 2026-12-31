// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t48 extends FrameLayout {
    public final d79 a;

    public t48(Context context) {
        super(context);
        d79 d79Var = new d79(context);
        this.a = d79Var;
        d79Var.setOnClickListener(new ln6(this, (byte) 12));
        int M = pm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(d79Var, layoutParams);
        setPadding(0, pm.M(32.0f), 0, 0);
        setLayoutParams(new dc9(-1, -2));
    }
}
