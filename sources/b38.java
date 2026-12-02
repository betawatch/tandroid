// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class b38 extends FrameLayout {
    public final w69 a;

    public b38(Context context) {
        super(context);
        w69 w69Var = new w69(context);
        this.a = w69Var;
        w69Var.setOnClickListener(new yu7(this, (byte) 5));
        int M = gl.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView(w69Var, layoutParams);
        setPadding(0, gl.M(32.0f), 0, 0);
        setLayoutParams(new lc9(-1, -2));
    }
}
