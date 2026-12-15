// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class p0b extends kjc {
    public final /* synthetic */ u0b Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0b(u0b u0bVar, ag9 ag9Var, Context context, int i, cr8 cr8Var, rxb rxbVar) {
        super(ag9Var, context, i, 0, true, cr8Var, rxbVar);
        this.Q = u0bVar;
    }

    @Override // kjc, fg9
    public final void t(bh9 bh9Var, int i) {
        super.t(bh9Var, i);
        View view = bh9Var.a;
        if (view instanceof s0b) {
            s0b s0bVar = (s0b) view;
            q0b q0bVar = s0bVar.w;
            boolean V0 = this.Q.V0(q0bVar);
            s0bVar.c.g(V0, false);
            s0bVar.r.a(V0, false);
            s0bVar.setOnClickListener(new gy8(this, q0bVar, (byte) 19));
        }
    }
}
