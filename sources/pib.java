// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pib extends ad6 {
    public final /* synthetic */ rib u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pib(rib ribVar, Context context, float f) {
        super(context, f);
        this.u0 = ribVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
