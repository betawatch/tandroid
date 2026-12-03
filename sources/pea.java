// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pea implements View.OnClickListener {
    public final /* synthetic */ e02 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ sea c;

    public pea(sea seaVar, e02 e02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = seaVar;
        this.a = e02Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.z0();
    }
}
