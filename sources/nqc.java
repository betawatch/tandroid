// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class nqc extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pqc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nqc(pqc pqcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pqcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        pqc pqcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                pqcVar.j(canvas, rectF, pqcVar.h0 ? -1 : pqcVar.i0, 1.0f);
                break;
            default:
                RectF rectF2 = gl.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                pqcVar.e(canvas, rectF2, pqcVar.h0 ? -1 : pqcVar.i0, 1.0f);
                break;
        }
    }
}
