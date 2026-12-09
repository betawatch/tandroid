// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class np0 extends View {
    public final /* synthetic */ byte a = 0;
    public final bk2 b;

    public np0(Activity activity) {
        super(activity);
        this.b = new bk2(bm.M(30.0f), bm.M(3.0f), nwb.x0(null, nwb.m5, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        bk2 bk2Var = this.b;
        switch (b) {
            case 0:
                bk2Var.setBounds(0, 0, getWidth(), getHeight());
                bk2Var.b(nwb.x0(null, nwb.m5, false));
                bk2Var.setAlpha(dv7.d4);
                bk2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                break;
            default:
                int M = bm.M(1.0f);
                bk2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                bk2Var.draw(canvas);
                invalidate();
                break;
        }
    }

    public np0(Context context) {
        super(context);
        this.b = new bk2(bm.M(36.0f), bm.M(2.0f), -13522392);
    }
}
