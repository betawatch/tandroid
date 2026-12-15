// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class op0 extends View {
    public final /* synthetic */ byte a = 0;
    public final nk2 b;

    public op0(Activity activity) {
        super(activity);
        this.b = new nk2(bm.M(30.0f), bm.M(3.0f), eyb.v0(null, eyb.g5, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        nk2 nk2Var = this.b;
        switch (b) {
            case 0:
                nk2Var.setBounds(0, 0, getWidth(), getHeight());
                nk2Var.b(eyb.v0(null, eyb.g5, false));
                nk2Var.setAlpha(sv7.d4);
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
