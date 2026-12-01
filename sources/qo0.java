// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qo0 extends View {
    public final /* synthetic */ byte a = 0;
    public final fj2 b;

    public qo0(Activity activity) {
        super(activity);
        this.b = new fj2(gl.M(30.0f), gl.M(3.0f), etb.w0(null, etb.m5, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        fj2 fj2Var = this.b;
        switch (b) {
            case 0:
                fj2Var.setBounds(0, 0, getWidth(), getHeight());
                fj2Var.b(etb.w0(null, etb.m5, false));
                fj2Var.setAlpha(or7.d4);
                fj2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                break;
            default:
                int M = gl.M(1.0f);
                fj2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                fj2Var.draw(canvas);
                invalidate();
                break;
        }
    }

    public qo0(Context context) {
        super(context);
        this.b = new fj2(gl.M(36.0f), gl.M(2.0f), -13522392);
    }
}
