// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sa6 extends lt8 {
    public final /* synthetic */ eb6 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa6(eb6 eb6Var, Context context, cyb cybVar) {
        super(cybVar, context, true);
        this.S = eb6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
