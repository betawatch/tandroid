// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class v0b extends vjc {
    public final /* synthetic */ a1b Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0b(a1b a1bVar, gg9 gg9Var, Context context, int i, ir8 ir8Var, cyb cybVar) {
        super(gg9Var, context, i, 0, true, ir8Var, cybVar);
        this.Q = a1bVar;
    }

    @Override // vjc, lg9
    public final void t(hh9 hh9Var, int i) {
        super.t(hh9Var, i);
        View view = hh9Var.a;
        if (view instanceof y0b) {
            y0b y0bVar = (y0b) view;
            w0b w0bVar = y0bVar.w;
            boolean V0 = this.Q.V0(w0bVar);
            y0bVar.c.g(V0, false);
            y0bVar.r.a(V0, false);
            y0bVar.setOnClickListener(new ny8(this, w0bVar, (byte) 19));
        }
    }
}
