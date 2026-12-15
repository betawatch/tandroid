// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qbb extends mf0 {
    public final /* synthetic */ rxb H;
    public final /* synthetic */ sbb I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qbb(sbb sbbVar, Context context, rxb rxbVar) {
        super(context);
        this.I = sbbVar;
        this.H = rxbVar;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        sbb sbbVar = this.I;
        lgb lgbVar = sbbVar.r;
        mbb mbbVar = sbbVar.w;
        if (mbbVar == null || !(mbbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = bm.M(1.0f);
        lgbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        lgbVar.a = false;
        lgbVar.b = false;
        lgbVar.v = true;
        lgbVar.o = false;
        lgbVar.z = 1;
        lgbVar.J = this.H;
        ogb.h(0L, canvas, this.a, lgbVar);
    }
}
