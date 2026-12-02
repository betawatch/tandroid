// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
