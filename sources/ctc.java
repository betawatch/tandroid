// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class ctc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ etc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ctc(etc etcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = etcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        etc etcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                etcVar.j(canvas, rectF, etcVar.h0 ? -1 : etcVar.i0, 1.0f);
                break;
            default:
                RectF rectF2 = gl.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                etcVar.e(canvas, rectF2, etcVar.h0 ? -1 : etcVar.i0, 1.0f);
                break;
        }
    }
}
