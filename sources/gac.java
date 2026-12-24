// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gac extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final ora c;
    public final /* synthetic */ hbc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gac(hbc hbcVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = hbcVar;
                super(context);
                this.b = new RectF();
                this.c = new ora(hbcVar.a);
                break;
            default:
                this.d = hbcVar;
                this.b = new RectF();
                this.c = new ora(hbcVar.a);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        ora oraVar = this.c;
        hbc hbcVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                l8c.H1(hbcVar.I0, hbcVar.C0, oraVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, oraVar.b(1.0f, 1));
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                l8c.H1(hbcVar.J0, hbcVar.C0, oraVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, oraVar.b(1.0f, 1));
                break;
        }
    }
}
