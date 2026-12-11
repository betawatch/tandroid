// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c68 extends FrameLayout {
    public final ca9 a;

    public c68(Context context) {
        super(context);
        ca9 ca9Var = new ca9(context);
        this.a = ca9Var;
        ca9Var.setOnClickListener(new fb7(this, (byte) 9));
        int M = am.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(ca9Var, layoutParams);
        setPadding(0, am.M(32.0f), 0, 0);
        setLayoutParams(new lf9(-1, -2));
    }
}
