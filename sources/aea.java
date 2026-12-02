// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class aea implements View.OnClickListener {
    public final /* synthetic */ qz1 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ dea c;

    public aea(dea deaVar, qz1 qz1Var, TLRPC.TL_authorization tL_authorization) {
        this.c = deaVar;
        this.a = qz1Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.z0();
    }
}
