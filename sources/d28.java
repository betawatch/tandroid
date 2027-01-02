// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d28 extends FrameLayout {
    public final p39 a;

    public d28(Context context) {
        super(context);
        p39 p39Var = new p39(context);
        this.a = p39Var;
        p39Var.setOnClickListener(new gl6(this, (byte) 12));
        int M = pm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(p39Var, layoutParams);
        setPadding(0, pm.M(32.0f), 0, 0);
        setLayoutParams(new l89(-1, -2));
    }
}
