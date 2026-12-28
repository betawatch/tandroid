// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class m78 extends FrameLayout {
    public final sa9 a;

    public m78(Context context) {
        super(context);
        sa9 sa9Var = new sa9(context);
        this.a = sa9Var;
        sa9Var.setOnClickListener(new hq6(this, (byte) 12));
        int M = nm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(sa9Var, layoutParams);
        setPadding(0, nm.M(32.0f), 0, 0);
        setLayoutParams(new wf9(-1, -2));
    }
}
