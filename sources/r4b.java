// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r4b extends df0 {
    public final /* synthetic */ wqb H;
    public final /* synthetic */ t4b I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4b(t4b t4bVar, Context context, wqb wqbVar) {
        super(context);
        this.I = t4bVar;
        this.H = wqbVar;
    }

    @Override // df0, android.view.View
    public final void onDraw(Canvas canvas) {
        t4b t4bVar = this.I;
        n9b n9bVar = t4bVar.r;
        n4b n4bVar = t4bVar.w;
        if (n4bVar == null || !(n4bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float L = hm.L(1.0f);
        n9bVar.F.set(L, L, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        n9bVar.a = false;
        n9bVar.b = false;
        n9bVar.v = true;
        n9bVar.o = false;
        n9bVar.z = 1;
        n9bVar.J = this.H;
        q9b.h(0L, canvas, this.a, n9bVar);
    }
}
