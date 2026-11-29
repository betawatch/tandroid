// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rsb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final /* synthetic */ stb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rsb(stb stbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = stbVar;
                super(context);
                this.b = new RectF();
                break;
            default:
                this.c = stbVar;
                this.b = new RectF();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        stb stbVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rsb rsbVar = stbVar.F0;
                itb itbVar = stbVar.z0;
                tsb tsbVar = stbVar.a;
                brb.s(rsbVar, itbVar, tsbVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, tsbVar.d("paintChatActionBackground"));
                if (brb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, tsbVar.d("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rsb rsbVar2 = stbVar.G0;
                itb itbVar2 = stbVar.z0;
                tsb tsbVar2 = stbVar.a;
                brb.s(rsbVar2, itbVar2, tsbVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, tsbVar2.d("paintChatActionBackground"));
                if (brb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, tsbVar2.d("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
        }
    }
}
