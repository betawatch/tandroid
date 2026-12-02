// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mvb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final /* synthetic */ nwb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mvb(nwb nwbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = nwbVar;
                super(context);
                this.b = new RectF();
                break;
            default:
                this.c = nwbVar;
                this.b = new RectF();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        nwb nwbVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                mvb mvbVar = nwbVar.F0;
                dwb dwbVar = nwbVar.z0;
                ovb ovbVar = nwbVar.a;
                xtb.s(mvbVar, dwbVar, ovbVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, ovbVar.e("paintChatActionBackground"));
                if (xtb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, ovbVar.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                mvb mvbVar2 = nwbVar.G0;
                dwb dwbVar2 = nwbVar.z0;
                ovb ovbVar2 = nwbVar.a;
                xtb.s(mvbVar2, dwbVar2, ovbVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, ovbVar2.e("paintChatActionBackground"));
                if (xtb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, ovbVar2.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
        }
    }
}
