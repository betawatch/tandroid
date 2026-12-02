// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class tub extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final /* synthetic */ uvb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tub(uvb uvbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = uvbVar;
                super(context);
                this.b = new RectF();
                break;
            default:
                this.c = uvbVar;
                this.b = new RectF();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        uvb uvbVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                tub tubVar = uvbVar.F0;
                kvb kvbVar = uvbVar.z0;
                vub vubVar = uvbVar.a;
                etb.s(tubVar, kvbVar, vubVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, vubVar.e("paintChatActionBackground"));
                if (etb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, vubVar.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                tub tubVar2 = uvbVar.G0;
                kvb kvbVar2 = uvbVar.z0;
                vub vubVar2 = uvbVar.a;
                etb.s(tubVar2, kvbVar2, vubVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, vubVar2.e("paintChatActionBackground"));
                if (etb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, vubVar2.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
        }
    }
}
