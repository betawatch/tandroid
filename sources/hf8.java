// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hf8 extends FrameLayout {
    public final tj9 a;

    public hf8(Context context) {
        super(context);
        tj9 tj9Var = new tj9(context);
        this.a = tj9Var;
        tj9Var.setOnClickListener(new pw6(this, (byte) 12));
        int M = an.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(tj9Var, layoutParams);
        setPadding(0, an.M(32.0f), 0, 0);
        setLayoutParams(new bp9(-1, -2));
    }
}
