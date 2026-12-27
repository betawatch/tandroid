// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class flb extends vg0 {
    public final /* synthetic */ krd K;
    public final /* synthetic */ hlb L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public flb(hlb hlbVar, Context context, krd krdVar) {
        super(context);
        this.L = hlbVar;
        this.K = krdVar;
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        hlb hlbVar = this.L;
        aqb aqbVar = hlbVar.r;
        clb clbVar = hlbVar.w;
        if (clbVar == null || !(clbVar.a instanceof c7c)) {
            super.onDraw(canvas);
            return;
        }
        float M = an.M(1.0f);
        aqbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        aqbVar.a = false;
        aqbVar.b = false;
        aqbVar.v = true;
        aqbVar.o = false;
        aqbVar.z = 1;
        aqbVar.J = this.K;
        dqb.h(0L, canvas, this.a, aqbVar);
    }
}
