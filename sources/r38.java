// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class r38 extends FrameLayout {
    public final o79 a;

    public r38(Context context) {
        super(context);
        o79 o79Var = new o79(context);
        this.a = o79Var;
        o79Var.setOnClickListener(new ov7(this, (byte) 5));
        int M = ol.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(o79Var, layoutParams);
        setPadding(0, ol.M(32.0f), 0, 0);
        setLayoutParams(new bd9(-1, -2));
    }
}
