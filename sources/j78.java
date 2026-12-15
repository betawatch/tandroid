// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j78 extends FrameLayout {
    public final jb9 a;

    public j78(Context context) {
        super(context);
        jb9 jb9Var = new jb9(context);
        this.a = jb9Var;
        jb9Var.setOnClickListener(new gc7(this, (byte) 9));
        int M = bm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(jb9Var, layoutParams);
        setPadding(0, bm.M(32.0f), 0, 0);
        setLayoutParams(new tg9(-1, -2));
    }
}
