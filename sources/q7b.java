// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class q7b extends bf0 {
    public final /* synthetic */ stb H;
    public final /* synthetic */ s7b I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7b(s7b s7bVar, Context context, stb stbVar) {
        super(context);
        this.I = s7bVar;
        this.H = stbVar;
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        s7b s7bVar = this.I;
        lcb lcbVar = s7bVar.r;
        m7b m7bVar = s7bVar.w;
        if (m7bVar == null || !(m7bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = pl.M(1.0f);
        lcbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        lcbVar.a = false;
        lcbVar.b = false;
        lcbVar.v = true;
        lcbVar.o = false;
        lcbVar.z = 1;
        lcbVar.J = this.H;
        ocb.h(0L, canvas, this.a, lcbVar);
    }
}
