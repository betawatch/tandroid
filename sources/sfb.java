// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sfb extends qa6 {
    public final /* synthetic */ ufb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sfb(ufb ufbVar, Context context, float f) {
        super(context, f);
        this.u0 = ufbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
