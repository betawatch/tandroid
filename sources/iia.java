// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class iia implements View.OnClickListener {
    public final /* synthetic */ j02 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ lia c;

    public iia(lia liaVar, j02 j02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = liaVar;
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
