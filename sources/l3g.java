// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class l3g extends FrameLayout {
    public final /* synthetic */ n3g a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3g(n3g n3gVar, Context context) {
        super(context);
        this.a = n3gVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        d3g d3gVar = this.a.j;
        d3gVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (d3gVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
