// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qc6 extends t1 {
    public final /* synthetic */ byte b = 1;

    public /* synthetic */ qc6(Context context) {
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

    public qc6(wc6 wc6Var, Context context) {
        super(context, (byte) 12);
    }
}
