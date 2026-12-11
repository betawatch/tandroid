// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uga implements View.OnClickListener {
    public final /* synthetic */ j02 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ xga c;

    public uga(xga xgaVar, j02 j02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = xgaVar;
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
