// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class d9b extends bf0 {
    public final /* synthetic */ hvb H;
    public final /* synthetic */ f9b I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9b(f9b f9bVar, Context context, hvb hvbVar) {
        super(context);
        this.I = f9bVar;
        this.H = hvbVar;
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        f9b f9bVar = this.I;
        aeb aebVar = f9bVar.r;
        z8b z8bVar = f9bVar.w;
        if (z8bVar == null || !(z8bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            super.onDraw(canvas);
            return;
        }
        float M = pl.M(1.0f);
        aebVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        aebVar.a = false;
        aebVar.b = false;
        aebVar.v = true;
        aebVar.o = false;
        aebVar.z = 1;
        aebVar.J = this.H;
        deb.h(0L, canvas, this.a, aebVar);
    }
}
