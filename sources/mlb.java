// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mlb extends yg0 {
    public final /* synthetic */ h8c K;
    public final /* synthetic */ olb L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mlb(olb olbVar, Context context, h8c h8cVar) {
        super(context);
        this.L = olbVar;
        this.K = h8cVar;
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        olb olbVar = this.L;
        hqb hqbVar = olbVar.r;
        jlb jlbVar = olbVar.w;
        if (jlbVar == null || !(jlbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = cn.M(1.0f);
        hqbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        hqbVar.a = false;
        hqbVar.b = false;
        hqbVar.v = true;
        hqbVar.o = false;
        hqbVar.z = 1;
        hqbVar.J = this.K;
        kqb.h(0L, canvas, this.a, hqbVar);
    }
}
