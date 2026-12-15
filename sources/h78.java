// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h78 extends FrameLayout {
    public final hb9 a;

    public h78(Context context) {
        super(context);
        hb9 hb9Var = new hb9(context);
        this.a = hb9Var;
        hb9Var.setOnClickListener(new ec7(this, (byte) 9));
        int M = bm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(hb9Var, layoutParams);
        setPadding(0, bm.M(32.0f), 0, 0);
        setLayoutParams(new rg9(-1, -2));
    }
}
