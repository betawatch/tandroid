// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class j54 extends mf0 {
    public final /* synthetic */ k54 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j54(k54 k54Var, Context context) {
        super(context);
        this.H = k54Var;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        k54 k54Var = this.H;
        m54 m54Var = k54Var.d;
        boolean z = k54Var.c;
        if (z) {
            return;
        }
        if (!my6.d0(m54Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || m54Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - bm.M(8.0f), bm.M(14.0f), bm.M(3.0f), m54Var.t1);
    }
}
