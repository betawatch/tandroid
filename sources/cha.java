// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cha implements View.OnClickListener {
    public final /* synthetic */ m02 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ fha c;

    public cha(fha fhaVar, m02 m02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = fhaVar;
        this.a = m02Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.z0();
    }
}
