// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mc6 extends t1 {
    public final /* synthetic */ byte b = 1;

    public /* synthetic */ mc6(Context context) {
        super(context, (byte) 12);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.b) {
            case 0:
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                invalidate();
                break;
        }
    }

    public mc6(sc6 sc6Var, Context context) {
        super(context, (byte) 12);
    }
}
