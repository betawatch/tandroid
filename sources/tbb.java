// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tbb extends mf0 {
    public final /* synthetic */ yxb H;
    public final /* synthetic */ vbb I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tbb(vbb vbbVar, Context context, yxb yxbVar) {
        super(context);
        this.I = vbbVar;
        this.H = yxbVar;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        vbb vbbVar = this.I;
        ogb ogbVar = vbbVar.r;
        pbb pbbVar = vbbVar.w;
        if (pbbVar == null || !(pbbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = bm.M(1.0f);
        ogbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        ogbVar.a = false;
        ogbVar.b = false;
        ogbVar.v = true;
        ogbVar.o = false;
        ogbVar.z = 1;
        ogbVar.J = this.H;
        rgb.h(0L, canvas, this.a, ogbVar);
    }
}
