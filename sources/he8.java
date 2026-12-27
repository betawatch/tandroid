// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class he8 extends FrameLayout {
    public final ti9 a;

    public he8(Context context) {
        super(context);
        ti9 ti9Var = new ti9(context);
        this.a = ti9Var;
        ti9Var.setOnClickListener(new nw6(this, (byte) 12));
        int M = an.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(ti9Var, layoutParams);
        setPadding(0, an.M(32.0f), 0, 0);
        setLayoutParams(new co9(-1, -2));
    }
}
