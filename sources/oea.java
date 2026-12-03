// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oea implements View.OnClickListener {
    public final /* synthetic */ d02 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ rea c;

    public oea(rea reaVar, d02 d02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = reaVar;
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
