// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dr0 extends View {
    public final /* synthetic */ byte a = 0;
    public final rm2 b;

    public dr0(Activity activity) {
        super(activity);
        this.b = new rm2(cn.M(30.0f), cn.M(3.0f), d7c.v0(null, d7c.g5, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        rm2 rm2Var = this.b;
        switch (b) {
            case 0:
                rm2Var.setBounds(0, 0, getWidth(), getHeight());
                rm2Var.b(d7c.v0(null, d7c.g5, false));
                rm2Var.setAlpha(v28.d4);
                rm2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                break;
            default:
                int M = cn.M(1.0f);
                rm2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                rm2Var.draw(canvas);
                invalidate();
                break;
        }
    }

    public dr0(Context context) {
        super(context);
        this.b = new rm2(cn.M(36.0f), cn.M(2.0f), -13522392);
    }
}
