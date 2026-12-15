// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kia implements View.OnClickListener {
    public final /* synthetic */ j02 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ nia c;

    public kia(nia niaVar, j02 j02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = niaVar;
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
