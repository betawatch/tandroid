// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
