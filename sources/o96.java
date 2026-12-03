// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class o96 extends u1 {
    public final /* synthetic */ byte b = 1;

    public /* synthetic */ o96(Context context) {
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

    public o96(u96 u96Var, Context context) {
        super(context, (byte) 9);
    }
}
