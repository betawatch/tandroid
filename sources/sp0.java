// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sp0 extends View {
    public final /* synthetic */ byte a = 0;
    public final qh2 b;

    public sp0(Activity activity) {
        super(activity);
        this.b = new qh2(pm.M(30.0f), pm.M(3.0f), eve.v0(null, eve.g5, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        qh2 qh2Var = this.b;
        switch (b) {
            case 0:
                qh2Var.setBounds(0, 0, getWidth(), getHeight());
                qh2Var.b(eve.v0(null, eve.g5, false));
                qh2Var.setAlpha(jq7.d4);
                qh2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                break;
            default:
                int M = pm.M(1.0f);
                qh2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                qh2Var.draw(canvas);
                invalidate();
                break;
        }
    }

    public sp0(Context context) {
        super(context);
        this.b = new qh2(pm.M(36.0f), pm.M(2.0f), -13522392);
    }
}
