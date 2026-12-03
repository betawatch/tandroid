// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p7b extends af0 {
    public final /* synthetic */ rtb H;
    public final /* synthetic */ r7b I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7b(r7b r7bVar, Context context, rtb rtbVar) {
        super(context);
        this.I = r7bVar;
        this.H = rtbVar;
    }

    @Override // af0, android.view.View
    public final void onDraw(Canvas canvas) {
        r7b r7bVar = this.I;
        jcb jcbVar = r7bVar.r;
        l7b l7bVar = r7bVar.w;
        if (l7bVar == null || !(l7bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = ol.M(1.0f);
        jcbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        jcbVar.a = false;
        jcbVar.b = false;
        jcbVar.v = true;
        jcbVar.o = false;
        jcbVar.z = 1;
        jcbVar.J = this.H;
        mcb.h(0L, canvas, this.a, jcbVar);
    }
}
