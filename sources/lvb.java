// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lvb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final /* synthetic */ mwb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lvb(mwb mwbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = mwbVar;
                super(context);
                this.b = new RectF();
                break;
            default:
                this.c = mwbVar;
                this.b = new RectF();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        mwb mwbVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                lvb lvbVar = mwbVar.F0;
                cwb cwbVar = mwbVar.z0;
                nvb nvbVar = mwbVar.a;
                wtb.s(lvbVar, cwbVar, nvbVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, nvbVar.e("paintChatActionBackground"));
                if (wtb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, nvbVar.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                lvb lvbVar2 = mwbVar.G0;
                cwb cwbVar2 = mwbVar.z0;
                nvb nvbVar2 = mwbVar.a;
                wtb.s(lvbVar2, cwbVar2, nvbVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, nvbVar2.e("paintChatActionBackground"));
                if (wtb.b1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, nvbVar2.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
        }
    }
}
