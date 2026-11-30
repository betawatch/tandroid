// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q08 extends FrameLayout {
    public final m49 a;

    public q08(Context context) {
        super(context);
        m49 m49Var = new m49(context);
        this.a = m49Var;
        m49Var.setOnClickListener(new ls7(this, (byte) 5));
        int M = gl.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(m49Var, layoutParams);
        setPadding(0, gl.M(32.0f), 0, 0);
        setLayoutParams(new z99(-1, -2));
    }
}
