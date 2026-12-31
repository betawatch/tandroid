// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d96 extends t1 {
    public final /* synthetic */ byte b = 1;

    public /* synthetic */ d96(Context context) {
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

    public d96(i96 i96Var, Context context) {
        super(context, (byte) 12);
    }
}
