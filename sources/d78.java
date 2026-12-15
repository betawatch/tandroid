// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d78 extends FrameLayout {
    public final db9 a;

    public d78(Context context) {
        super(context);
        db9 db9Var = new db9(context);
        this.a = db9Var;
        db9Var.setOnClickListener(new zb7(this, (byte) 9));
        int M = bm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(db9Var, layoutParams);
        setPadding(0, bm.M(32.0f), 0, 0);
        setLayoutParams(new ng9(-1, -2));
    }
}
