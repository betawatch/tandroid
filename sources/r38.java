// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class r38 extends FrameLayout {
    public final o79 a;

    public r38(Context context) {
        super(context);
        o79 o79Var = new o79(context);
        this.a = o79Var;
        o79Var.setOnClickListener(new ov7(this, (byte) 5));
        int M = pl.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(o79Var, layoutParams);
        setPadding(0, pl.M(32.0f), 0, 0);
        setLayoutParams(new bd9(-1, -2));
    }
}
