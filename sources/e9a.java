// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e9a extends qt8 {
    public final /* synthetic */ f9a Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9a(f9a f9aVar, Context context) {
        super(2, null, context);
        this.Q = f9aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        f9a f9aVar = this.Q;
        if (f9aVar.getParent() instanceof View) {
            ((View) f9aVar.getParent()).invalidate();
        }
    }
}
