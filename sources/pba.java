// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pba implements View.OnClickListener {
    public final /* synthetic */ fz1 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ sba c;

    public pba(sba sbaVar, fz1 fz1Var, TLRPC.TL_authorization tL_authorization) {
        this.c = sbaVar;
        this.a = fz1Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.F0();
    }
}
