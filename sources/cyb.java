// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cyb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final /* synthetic */ dzb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cyb(dzb dzbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = dzbVar;
                super(context);
                this.b = new RectF();
                break;
            default:
                this.c = dzbVar;
                this.b = new RectF();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        dzb dzbVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                cyb cybVar = dzbVar.F0;
                tyb tybVar = dzbVar.z0;
                eyb eybVar = dzbVar.a;
                nwb.s(cybVar, tybVar, eybVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, eybVar.e("paintChatActionBackground"));
                if (nwb.d1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, eybVar.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                cyb cybVar2 = dzbVar.G0;
                tyb tybVar2 = dzbVar.z0;
                eyb eybVar2 = dzbVar.a;
                nwb.s(cybVar2, tybVar2, eybVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, eybVar2.e("paintChatActionBackground"));
                if (nwb.d1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, eybVar2.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
        }
    }
}
