// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ib6 extends u1 {
    public final /* synthetic */ byte b = 1;

    public /* synthetic */ ib6(Context context) {
        super(context, (byte) 9);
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

    public ib6(ob6 ob6Var, Context context) {
        super(context, (byte) 9);
    }
}
