// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gka implements View.OnClickListener {
    public final /* synthetic */ c02 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ jka c;

    public gka(jka jkaVar, c02 c02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = jkaVar;
        this.a = c02Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.A0();
    }
}
