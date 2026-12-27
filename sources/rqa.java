// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rqa implements View.OnClickListener {
    public final /* synthetic */ z12 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ uqa c;

    public rqa(uqa uqaVar, z12 z12Var, TLRPC.TL_authorization tL_authorization) {
        this.c = uqaVar;
        this.a = z12Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.A0();
    }
}
