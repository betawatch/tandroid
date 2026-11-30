// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class esb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final /* synthetic */ ftb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esb(ftb ftbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = ftbVar;
                super(context);
                this.b = new RectF();
                break;
            default:
                this.c = ftbVar;
                this.b = new RectF();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        ftb ftbVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                esb esbVar = ftbVar.F0;
                vsb vsbVar = ftbVar.z0;
                gsb gsbVar = ftbVar.a;
                pqb.s(esbVar, vsbVar, gsbVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, gsbVar.d("paintChatActionBackground"));
                if (pqb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, gsbVar.d("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                esb esbVar2 = ftbVar.G0;
                vsb vsbVar2 = ftbVar.z0;
                gsb gsbVar2 = ftbVar.a;
                pqb.s(esbVar2, vsbVar2, gsbVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, gsbVar2.d("paintChatActionBackground"));
                if (pqb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, gsbVar2.d("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
        }
    }
}
