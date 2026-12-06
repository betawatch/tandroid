// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ip0 extends View {
    public final /* synthetic */ byte a = 0;
    public final xj2 b;

    public ip0(Activity activity) {
        super(activity);
        this.b = new xj2(ul.M(30.0f), ul.M(3.0f), svb.x0(null, svb.m5, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        xj2 xj2Var = this.b;
        switch (b) {
            case 0:
                xj2Var.setBounds(0, 0, getWidth(), getHeight());
                xj2Var.b(svb.x0(null, svb.m5, false));
                xj2Var.setAlpha(yt7.d4);
                xj2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                break;
            default:
                int M = ul.M(1.0f);
                xj2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                xj2Var.draw(canvas);
                invalidate();
                break;
        }
    }

    public ip0(Context context) {
        super(context);
        this.b = new xj2(ul.M(36.0f), ul.M(2.0f), -13522392);
    }
}
