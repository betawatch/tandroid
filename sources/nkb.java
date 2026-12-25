// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nkb extends yg0 {
    public final /* synthetic */ z6c K;
    public final /* synthetic */ pkb L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nkb(pkb pkbVar, Context context, z6c z6cVar) {
        super(context);
        this.L = pkbVar;
        this.K = z6cVar;
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        pkb pkbVar = this.L;
        ipb ipbVar = pkbVar.r;
        kkb kkbVar = pkbVar.w;
        if (kkbVar == null || !(kkbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = cn.M(1.0f);
        ipbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        ipbVar.a = false;
        ipbVar.b = false;
        ipbVar.v = true;
        ipbVar.o = false;
        ipbVar.z = 1;
        ipbVar.J = this.K;
        lpb.h(0L, canvas, this.a, ipbVar);
    }
}
