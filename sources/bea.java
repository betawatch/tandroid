// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class bea implements View.OnClickListener {
    public final /* synthetic */ qz1 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ dea c;

    public bea(dea deaVar, qz1 qz1Var, TLRPC.TL_authorization tL_authorization) {
        this.c = deaVar;
        this.a = qz1Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.call_requests_disabled = !r3.h;
        this.c.z0();
    }
}
