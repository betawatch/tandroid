// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qdb extends mf0 {
    public final /* synthetic */ k0c H;
    public final /* synthetic */ sdb I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qdb(sdb sdbVar, Context context, k0c k0cVar) {
        super(context);
        this.I = sdbVar;
        this.H = k0cVar;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        sdb sdbVar = this.I;
        lib libVar = sdbVar.r;
        mdb mdbVar = sdbVar.w;
        if (mdbVar == null || !(mdbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = bm.M(1.0f);
        libVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        libVar.a = false;
        libVar.b = false;
        libVar.v = true;
        libVar.o = false;
        libVar.z = 1;
        libVar.J = this.H;
        oib.h(0L, canvas, this.a, libVar);
    }
}
