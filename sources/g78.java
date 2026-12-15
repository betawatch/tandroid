// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g78 extends FrameLayout {
    public final gb9 a;

    public g78(Context context) {
        super(context);
        gb9 gb9Var = new gb9(context);
        this.a = gb9Var;
        gb9Var.setOnClickListener(new dc7(this, (byte) 9));
        int M = bm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(gb9Var, layoutParams);
        setPadding(0, bm.M(32.0f), 0, 0);
        setLayoutParams(new qg9(-1, -2));
    }
}
