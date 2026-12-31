// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uwe extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final qca c;
    public final /* synthetic */ kxe d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uwe(kxe kxeVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = kxeVar;
                super(context);
                this.b = new RectF();
                this.c = new qca(kxeVar.a);
                break;
            default:
                this.d = kxeVar;
                this.b = new RectF();
                this.c = new qca(kxeVar.a);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        qca qcaVar = this.c;
        kxe kxeVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ave.H1(kxeVar.I0, kxeVar.C0, qcaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, qcaVar.b(1.0f, 1));
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ave.H1(kxeVar.J0, kxeVar.C0, qcaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, qcaVar.b(1.0f, 1));
                break;
        }
    }
}
