// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class nsf extends FrameLayout {
    public final /* synthetic */ qsf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nsf(qsf qsfVar, Context context) {
        super(context);
        this.a = qsfVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        ivf ivfVar = this.a.j;
        ivfVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (ivfVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
