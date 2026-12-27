// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ar0 extends View {
    public final /* synthetic */ byte a = 0;
    public final lm2 b;

    public ar0(Activity activity) {
        super(activity);
        this.b = new lm2(an.M(30.0f), an.M(3.0f), ord.v0(null, ord.g5, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        lm2 lm2Var = this.b;
        switch (b) {
            case 0:
                lm2Var.setBounds(0, 0, getWidth(), getHeight());
                lm2Var.b(ord.v0(null, ord.g5, false));
                lm2Var.setAlpha(e38.d4);
                lm2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                break;
            default:
                int M = an.M(1.0f);
                lm2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                lm2Var.draw(canvas);
                invalidate();
                break;
        }
    }

    public ar0(Context context) {
        super(context);
        this.b = new lm2(an.M(36.0f), an.M(2.0f), -13522392);
    }
}
