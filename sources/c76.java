// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class c76 extends fp8 {
    public final /* synthetic */ o76 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c76(o76 o76Var, Context context, atb atbVar) {
        super(atbVar, context, true);
        this.S = o76Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
