// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tne extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final xia c;
    public final /* synthetic */ ooe d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tne(ooe ooeVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = ooeVar;
                super(context);
                this.b = new RectF();
                this.c = new xia(ooeVar.a);
                break;
            default:
                this.d = ooeVar;
                this.b = new RectF();
                this.c = new xia(ooeVar.a);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        xia xiaVar = this.c;
        ooe ooeVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                yle.H1(ooeVar.I0, ooeVar.C0, xiaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xiaVar.b(1.0f, 1));
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                yle.H1(ooeVar.J0, ooeVar.C0, xiaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xiaVar.b(1.0f, 1));
                break;
        }
    }
}
