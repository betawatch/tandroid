// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mtb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final /* synthetic */ nub c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mtb(nub nubVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = nubVar;
                super(context);
                this.b = new RectF();
                break;
            default:
                this.c = nubVar;
                this.b = new RectF();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        nub nubVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                mtb mtbVar = nubVar.F0;
                dub dubVar = nubVar.z0;
                otb otbVar = nubVar.a;
                xrb.s(mtbVar, dubVar, otbVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, otbVar.d("paintChatActionBackground"));
                if (xrb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, otbVar.d("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                mtb mtbVar2 = nubVar.G0;
                dub dubVar2 = nubVar.z0;
                otb otbVar2 = nubVar.a;
                xrb.s(mtbVar2, dubVar2, otbVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, otbVar2.d("paintChatActionBackground"));
                if (xrb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, otbVar2.d("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
        }
    }
}
