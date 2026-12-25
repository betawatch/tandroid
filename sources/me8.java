// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class me8 extends FrameLayout {
    public final yi9 a;

    public me8(Context context) {
        super(context);
        yi9 yi9Var = new yi9(context);
        this.a = yi9Var;
        yi9Var.setOnClickListener(new tw6(this, (byte) 12));
        int M = cn.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(yi9Var, layoutParams);
        setPadding(0, cn.M(32.0f), 0, 0);
        setLayoutParams(new ho9(-1, -2));
    }
}
