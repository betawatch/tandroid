// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hia implements View.OnClickListener {
    public final /* synthetic */ j02 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ kia c;

    public hia(kia kiaVar, j02 j02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = kiaVar;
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
