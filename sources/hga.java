// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hga implements View.OnClickListener {
    public final /* synthetic */ i02 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ kga c;

    public hga(kga kgaVar, i02 i02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = kgaVar;
        this.a = i02Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.z0();
    }
}
