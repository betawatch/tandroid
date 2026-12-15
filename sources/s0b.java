// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s0b extends rjc {
    public final /* synthetic */ x0b Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0b(x0b x0bVar, dg9 dg9Var, Context context, int i, fr8 fr8Var, yxb yxbVar) {
        super(dg9Var, context, i, 0, true, fr8Var, yxbVar);
        this.Q = x0bVar;
    }

    @Override // rjc, ig9
    public final void t(eh9 eh9Var, int i) {
        super.t(eh9Var, i);
        View view = eh9Var.a;
        if (view instanceof v0b) {
            v0b v0bVar = (v0b) view;
            t0b t0bVar = v0bVar.w;
            boolean V0 = this.Q.V0(t0bVar);
            v0bVar.c.g(V0, false);
            v0bVar.r.a(V0, false);
            v0bVar.setOnClickListener(new ky8(this, t0bVar, (byte) 19));
        }
    }
}
