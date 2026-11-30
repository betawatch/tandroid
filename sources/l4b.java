// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class l4b extends de0 {
    public final /* synthetic */ kqb H;
    public final /* synthetic */ n4b I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4b(n4b n4bVar, Context context, kqb kqbVar) {
        super(context);
        this.I = n4bVar;
        this.H = kqbVar;
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        n4b n4bVar = this.I;
        f9b f9bVar = n4bVar.r;
        h4b h4bVar = n4bVar.w;
        if (h4bVar == null || !(h4bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = gl.M(1.0f);
        f9bVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        f9bVar.a = false;
        f9bVar.b = false;
        f9bVar.v = true;
        f9bVar.o = false;
        f9bVar.z = 1;
        f9bVar.J = this.H;
        i9b.h(0L, canvas, this.a, f9bVar);
    }
}
