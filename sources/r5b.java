// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r5b extends de0 {
    public final /* synthetic */ trb H;
    public final /* synthetic */ t5b I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5b(t5b t5bVar, Context context, trb trbVar) {
        super(context);
        this.I = t5bVar;
        this.H = trbVar;
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        t5b t5bVar = this.I;
        mab mabVar = t5bVar.r;
        n5b n5bVar = t5bVar.w;
        if (n5bVar == null || !(n5bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = hl.M(1.0f);
        mabVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        mabVar.a = false;
        mabVar.b = false;
        mabVar.v = true;
        mabVar.o = false;
        mabVar.z = 1;
        mabVar.J = this.H;
        pab.h(0L, canvas, this.a, mabVar);
    }
}
