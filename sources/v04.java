// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v04 extends bf0 {
    public final /* synthetic */ y04 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v04(y04 y04Var, Context context) {
        super(context);
        this.H = y04Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (um5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (um5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
