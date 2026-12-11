// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dab extends lf0 {
    public final /* synthetic */ ewb H;
    public final /* synthetic */ fab I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dab(fab fabVar, Context context, ewb ewbVar) {
        super(context);
        this.I = fabVar;
        this.H = ewbVar;
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        fab fabVar = this.I;
        zeb zebVar = fabVar.r;
        z9b z9bVar = fabVar.w;
        if (z9bVar == null || !(z9bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = am.M(1.0f);
        zebVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        zebVar.a = false;
        zebVar.b = false;
        zebVar.v = true;
        zebVar.o = false;
        zebVar.z = 1;
        zebVar.J = this.H;
        cfb.h(0L, canvas, this.a, zebVar);
    }
}
