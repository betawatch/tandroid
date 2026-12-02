// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class ghb extends ul5 {
    public final /* synthetic */ ohb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ghb(ohb ohbVar, Context context) {
        super(context);
        this.a = ohbVar;
    }

    @Override // ul5, android.view.View
    public final void invalidate() {
        super.invalidate();
        m30 m30Var = this.a.G0;
        if (m30Var != null) {
            m30Var.m();
        }
    }
}
