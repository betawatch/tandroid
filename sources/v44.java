// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v44 extends lf0 {
    public final /* synthetic */ w44 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v44(w44 w44Var, Context context) {
        super(context);
        this.H = w44Var;
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        w44 w44Var = this.H;
        y44 y44Var = w44Var.d;
        boolean z = w44Var.c;
        if (z) {
            return;
        }
        if (!rx6.d0(y44Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || y44Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - am.M(8.0f), am.M(14.0f), am.M(3.0f), y44Var.t1);
    }
}
