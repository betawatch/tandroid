// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class tkb extends hk6 {
    public final /* synthetic */ ukb V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tkb(ukb ukbVar, Context context, float f) {
        super(context, f);
        this.V = ukbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.V.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
