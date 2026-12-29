// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class e98 extends FrameLayout {
    public final lc9 a;

    public e98(Context context) {
        super(context);
        lc9 lc9Var = new lc9(context);
        this.a = lc9Var;
        lc9Var.setOnClickListener(new cr6(this, (byte) 12));
        int M = nm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(lc9Var, layoutParams);
        setPadding(0, nm.M(32.0f), 0, 0);
        setLayoutParams(new oh9(-1, -2));
    }
}
