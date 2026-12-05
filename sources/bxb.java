// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bxb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final /* synthetic */ cyb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxb(cyb cybVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = cybVar;
                super(context);
                this.b = new RectF();
                break;
            default:
                this.c = cybVar;
                this.b = new RectF();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        cyb cybVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                bxb bxbVar = cybVar.F0;
                sxb sxbVar = cybVar.z0;
                dxb dxbVar = cybVar.a;
                lvb.s(bxbVar, sxbVar, dxbVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, dxbVar.e("paintChatActionBackground"));
                if (lvb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, dxbVar.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                bxb bxbVar2 = cybVar.G0;
                sxb sxbVar2 = cybVar.z0;
                dxb dxbVar2 = cybVar.a;
                lvb.s(bxbVar2, sxbVar2, dxbVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, dxbVar2.e("paintChatActionBackground"));
                if (lvb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, dxbVar2.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
        }
    }
}
