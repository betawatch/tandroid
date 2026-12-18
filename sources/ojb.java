// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ojb extends xf0 {
    public final /* synthetic */ f6c K;
    public final /* synthetic */ qjb L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ojb(qjb qjbVar, Context context, f6c f6cVar) {
        super(context);
        this.L = qjbVar;
        this.K = f6cVar;
    }

    @Override // xf0, android.view.View
    public final void onDraw(Canvas canvas) {
        qjb qjbVar = this.L;
        job jobVar = qjbVar.r;
        ljb ljbVar = qjbVar.w;
        if (ljbVar == null || !(ljbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = cm.M(1.0f);
        jobVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        jobVar.a = false;
        jobVar.b = false;
        jobVar.v = true;
        jobVar.o = false;
        jobVar.z = 1;
        jobVar.J = this.K;
        mob.h(0L, canvas, this.a, jobVar);
    }
}
