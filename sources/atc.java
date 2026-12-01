// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class atc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ctc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ atc(ctc ctcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ctcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        ctc ctcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                ctcVar.j(canvas, rectF, ctcVar.h0 ? -1 : ctcVar.i0, 1.0f);
                break;
            default:
                RectF rectF2 = gl.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                ctcVar.e(canvas, rectF2, ctcVar.h0 ? -1 : ctcVar.i0, 1.0f);
                break;
        }
    }
}
