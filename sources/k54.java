// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class k54 extends mf0 {
    public final /* synthetic */ l54 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k54(l54 l54Var, Context context) {
        super(context);
        this.H = l54Var;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        l54 l54Var = this.H;
        n54 n54Var = l54Var.d;
        boolean z = l54Var.c;
        if (z) {
            return;
        }
        if (!uz6.e0(n54Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || n54Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - bm.M(8.0f), bm.M(14.0f), bm.M(3.0f), n54Var.t1);
    }
}
