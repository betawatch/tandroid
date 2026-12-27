// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gkb extends vg0 {
    public final /* synthetic */ bqd K;
    public final /* synthetic */ ikb L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gkb(ikb ikbVar, Context context, bqd bqdVar) {
        super(context);
        this.L = ikbVar;
        this.K = bqdVar;
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        ikb ikbVar = this.L;
        bpb bpbVar = ikbVar.r;
        dkb dkbVar = ikbVar.w;
        if (dkbVar == null || !(dkbVar.a instanceof u5c)) {
            super.onDraw(canvas);
            return;
        }
        float M = an.M(1.0f);
        bpbVar.F.set(M, M, getMeasuredWidth() - r0, getMeasuredHeight() - r0);
        bpbVar.a = false;
        bpbVar.b = false;
        bpbVar.v = true;
        bpbVar.o = false;
        bpbVar.z = 1;
        bpbVar.J = this.K;
        epb.h(0L, canvas, this.a, bpbVar);
    }
}
