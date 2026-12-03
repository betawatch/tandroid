// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
