// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rgb extends cd6 {
    public final /* synthetic */ tgb x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rgb(tgb tgbVar, Context context, float f) {
        super(context, f);
        this.x0 = tgbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
