// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class m54 extends mf0 {
    public final /* synthetic */ n54 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m54(n54 n54Var, Context context) {
        super(context);
        this.H = n54Var;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        n54 n54Var = this.H;
        p54 p54Var = n54Var.d;
        boolean z = n54Var.c;
        if (z) {
            return;
        }
        if (!sy6.d0(p54Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || p54Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - bm.M(8.0f), bm.M(14.0f), bm.M(3.0f), p54Var.t1);
    }
}
