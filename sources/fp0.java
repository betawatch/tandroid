// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fp0 extends View {
    public final /* synthetic */ byte a = 0;
    public final kj2 b;

    public fp0(Activity activity) {
        super(activity);
        this.b = new kj2(hm.L(30.0f), hm.L(3.0f), brb.w0(null, brb.m5, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        kj2 kj2Var = this.b;
        switch (b) {
            case 0:
                kj2Var.setBounds(0, 0, getWidth(), getHeight());
                kj2Var.b(brb.w0(null, brb.m5, false));
                kj2Var.setAlpha(op7.d4);
                kj2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                break;
            default:
                int L = hm.L(1.0f);
                kj2Var.setBounds(L, L, (getWidth() - L) - L, (getHeight() - L) - L);
                kj2Var.draw(canvas);
                invalidate();
                break;
        }
    }

    public fp0(Context context) {
        super(context);
        this.b = new kj2(hm.L(36.0f), hm.L(2.0f), -13522392);
    }
}
