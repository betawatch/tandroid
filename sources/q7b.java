// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class q7b extends af0 {
    public final /* synthetic */ stb H;
    public final /* synthetic */ s7b I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7b(s7b s7bVar, Context context, stb stbVar) {
        super(context);
        this.I = s7bVar;
        this.H = stbVar;
    }

    @Override // af0, android.view.View
    public final void onDraw(Canvas canvas) {
        s7b s7bVar = this.I;
        kcb kcbVar = s7bVar.r;
        m7b m7bVar = s7bVar.w;
        if (m7bVar == null || !(m7bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = ol.M(1.0f);
        kcbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        kcbVar.a = false;
        kcbVar.b = false;
        kcbVar.v = true;
        kcbVar.o = false;
        kcbVar.z = 1;
        kcbVar.J = this.H;
        ncb.h(0L, canvas, this.a, kcbVar);
    }
}
