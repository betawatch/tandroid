// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qra implements View.OnClickListener {
    public final /* synthetic */ a22 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ tra c;

    public qra(tra traVar, a22 a22Var, TLRPC.TL_authorization tL_authorization) {
        this.c = traVar;
        this.a = a22Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.A0();
    }
}
