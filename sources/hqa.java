// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hqa implements View.OnClickListener {
    public final /* synthetic */ k12 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ kqa c;

    public hqa(kqa kqaVar, k12 k12Var, TLRPC.TL_authorization tL_authorization) {
        this.c = kqaVar;
        this.a = k12Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.y0();
    }
}
