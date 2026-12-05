// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dp0 extends View {
    public final /* synthetic */ byte a = 0;
    public final sj2 b;

    public dp0(Activity activity) {
        super(activity);
        this.b = new sj2(pl.M(30.0f), pl.M(3.0f), lvb.w0(null, lvb.m5, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        sj2 sj2Var = this.b;
        switch (b) {
            case 0:
                sj2Var.setBounds(0, 0, getWidth(), getHeight());
                sj2Var.b(lvb.w0(null, lvb.m5, false));
                sj2Var.setAlpha(rt7.d4);
                sj2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                break;
            default:
                int M = pl.M(1.0f);
                sj2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                sj2Var.draw(canvas);
                invalidate();
                break;
        }
    }

    public dp0(Context context) {
        super(context);
        this.b = new sj2(pl.M(36.0f), pl.M(2.0f), -13522392);
    }
}
