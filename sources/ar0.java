// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ar0 extends View {
    public final /* synthetic */ byte a = 0;
    public final km2 b;

    public ar0(Activity activity) {
        super(activity);
        this.b = new km2(an.M(30.0f), an.M(3.0f), fqd.v0(null, fqd.g5, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        km2 km2Var = this.b;
        switch (b) {
            case 0:
                km2Var.setBounds(0, 0, getWidth(), getHeight());
                km2Var.b(fqd.v0(null, fqd.g5, false));
                km2Var.setAlpha(q28.d4);
                km2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                break;
            default:
                int M = an.M(1.0f);
                km2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                km2Var.draw(canvas);
                invalidate();
                break;
        }
    }

    public ar0(Context context) {
        super(context);
        this.b = new km2(an.M(36.0f), an.M(2.0f), -13522392);
    }
}
