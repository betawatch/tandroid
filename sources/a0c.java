// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class a0c extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final aia c;
    public final /* synthetic */ a1c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0c(a1c a1cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = a1cVar;
                super(context);
                this.b = new RectF();
                this.c = new aia(a1cVar.a);
                break;
            default:
                this.d = a1cVar;
                this.b = new RectF();
                this.c = new aia(a1cVar.a);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        aia aiaVar = this.c;
        a1c a1cVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                gyb.G1(a1cVar.F0, a1cVar.z0, aiaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, aiaVar.b(1.0f, 1));
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                gyb.G1(a1cVar.G0, a1cVar.z0, aiaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, aiaVar.b(1.0f, 1));
                break;
        }
    }
}
