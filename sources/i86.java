// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class i86 extends dr8 {
    public final /* synthetic */ u86 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i86(u86 u86Var, Context context, hvb hvbVar) {
        super(hvbVar, context, true);
        this.S = u86Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
