// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p44 extends bf0 {
    public final /* synthetic */ q44 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p44(q44 q44Var, Context context) {
        super(context);
        this.H = q44Var;
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        q44 q44Var = this.H;
        s44 s44Var = q44Var.d;
        boolean z = q44Var.c;
        if (z) {
            return;
        }
        if (!sw6.d0(s44Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || s44Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - pl.M(8.0f), pl.M(14.0f), pl.M(3.0f), s44Var.t1);
    }
}
