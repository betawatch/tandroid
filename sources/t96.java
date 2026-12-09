// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t96 extends ps8 {
    public final /* synthetic */ fa6 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t96(fa6 fa6Var, Context context, iwb iwbVar) {
        super(iwbVar, context, true);
        this.S = fa6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
