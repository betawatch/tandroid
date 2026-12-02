// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pea implements View.OnClickListener {
    public final /* synthetic */ d02 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ sea c;

    public pea(sea seaVar, d02 d02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = seaVar;
        this.a = d02Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.z0();
    }
}
