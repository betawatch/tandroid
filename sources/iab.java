// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class iab extends lf0 {
    public final /* synthetic */ iwb H;
    public final /* synthetic */ kab I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iab(kab kabVar, Context context, iwb iwbVar) {
        super(context);
        this.I = kabVar;
        this.H = iwbVar;
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        kab kabVar = this.I;
        efb efbVar = kabVar.r;
        eab eabVar = kabVar.w;
        if (eabVar == null || !(eabVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = bm.M(1.0f);
        efbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        efbVar.a = false;
        efbVar.b = false;
        efbVar.v = true;
        efbVar.o = false;
        efbVar.z = 1;
        efbVar.J = this.H;
        hfb.h(0L, canvas, this.a, efbVar);
    }
}
