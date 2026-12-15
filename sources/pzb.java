// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pzb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final uha c;
    public final /* synthetic */ p0c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pzb(p0c p0cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = p0cVar;
                super(context);
                this.b = new RectF();
                this.c = new uha(p0cVar.a);
                break;
            default:
                this.d = p0cVar;
                this.b = new RectF();
                this.c = new uha(p0cVar.a);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        uha uhaVar = this.c;
        p0c p0cVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                vxb.G1(p0cVar.F0, p0cVar.z0, uhaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, uhaVar.b(1.0f, 1));
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                vxb.G1(p0cVar.G0, p0cVar.z0, uhaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, uhaVar.b(1.0f, 1));
                break;
        }
    }
}
