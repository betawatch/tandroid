// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class q5a extends tp8 {
    public final /* synthetic */ r5a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5a(r5a r5aVar, Context context) {
        super(2, null, context);
        this.N = r5aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        r5a r5aVar = this.N;
        if (r5aVar.getParent() instanceof View) {
            ((View) r5aVar.getParent()).invalidate();
        }
    }
}
