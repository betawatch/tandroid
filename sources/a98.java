// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class a98 extends FrameLayout {
    public final fd9 a;

    public a98(Context context) {
        super(context);
        fd9 fd9Var = new fd9(context);
        this.a = fd9Var;
        fd9Var.setOnClickListener(new v17(this, (byte) 10));
        int M = bm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(fd9Var, layoutParams);
        setPadding(0, bm.M(32.0f), 0, 0);
        setLayoutParams(new oi9(-1, -2));
    }
}
