// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class op0 extends View {
    public final /* synthetic */ byte a = 0;
    public final nk2 b;

    public op0(Activity activity) {
        super(activity);
        this.b = new nk2(bm.M(30.0f), bm.M(3.0f), gyb.v0(null, gyb.g5, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        nk2 nk2Var = this.b;
        switch (b) {
            case 0:
                nk2Var.setBounds(0, 0, getWidth(), getHeight());
                nk2Var.b(gyb.v0(null, gyb.g5, false));
                nk2Var.setAlpha(uv7.d4);
                nk2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                break;
            default:
                int M = bm.M(1.0f);
                nk2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                nk2Var.draw(canvas);
                invalidate();
                break;
        }
    }

    public op0(Context context) {
        super(context);
        this.b = new nk2(bm.M(36.0f), bm.M(2.0f), -13522392);
    }
}
