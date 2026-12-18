// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e8c extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final xpa c;
    public final /* synthetic */ f9c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8c(f9c f9cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = f9cVar;
                super(context);
                this.b = new RectF();
                this.c = new xpa(f9cVar.a);
                break;
            default:
                this.d = f9cVar;
                this.b = new RectF();
                this.c = new xpa(f9cVar.a);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        xpa xpaVar = this.c;
        f9c f9cVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                j6c.G1(f9cVar.I0, f9cVar.C0, xpaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xpaVar.b(1.0f, 1));
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                j6c.G1(f9cVar.J0, f9cVar.C0, xpaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xpaVar.b(1.0f, 1));
                break;
        }
    }
}
