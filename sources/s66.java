// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s66 extends u1 {
    public final /* synthetic */ byte b = 1;

    public /* synthetic */ s66(Context context) {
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

    public s66(y66 y66Var, Context context) {
        super(context, (byte) 9);
    }
}
