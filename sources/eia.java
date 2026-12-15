// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class eia implements View.OnClickListener {
    public final /* synthetic */ j02 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ hia c;

    public eia(hia hiaVar, j02 j02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = hiaVar;
        this.a = j02Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.z0();
    }
}
