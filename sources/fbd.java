// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class fbd extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hbd b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fbd(hbd hbdVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = hbdVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        hbd hbdVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                hbdVar.j(canvas, rectF, hbdVar.m0 ? -1 : hbdVar.n0, 1.0f);
                break;
            default:
                RectF rectF2 = cn.P;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                hbdVar.e(canvas, rectF2, hbdVar.m0 ? -1 : hbdVar.n0, 1.0f);
                break;
        }
    }
}
