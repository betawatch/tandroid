// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ubb extends mf0 {
    public final /* synthetic */ ayb H;
    public final /* synthetic */ wbb I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ubb(wbb wbbVar, Context context, ayb aybVar) {
        super(context);
        this.I = wbbVar;
        this.H = aybVar;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        wbb wbbVar = this.I;
        pgb pgbVar = wbbVar.r;
        qbb qbbVar = wbbVar.w;
        if (qbbVar == null || !(qbbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = bm.M(1.0f);
        pgbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        pgbVar.a = false;
        pgbVar.b = false;
        pgbVar.v = true;
        pgbVar.o = false;
        pgbVar.z = 1;
        pgbVar.J = this.H;
        sgb.h(0L, canvas, this.a, pgbVar);
    }
}
