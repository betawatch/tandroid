// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b18 extends FrameLayout {
    public final t49 a;

    public b18(Context context) {
        super(context);
        t49 t49Var = new t49(context);
        this.a = t49Var;
        t49Var.setOnClickListener(new b97(this, (byte) 7));
        int L = hm.L(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(L, L);
        layoutParams.gravity = 1;
        addView(t49Var, layoutParams);
        setPadding(0, hm.L(32.0f), 0, 0);
        setLayoutParams(new ja9(-1, -2));
    }
}
