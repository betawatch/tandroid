// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m8a extends ts8 {
    public final /* synthetic */ n8a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8a(n8a n8aVar, Context context) {
        super(2, null, context);
        this.N = n8aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        n8a n8aVar = this.N;
        if (n8aVar.getParent() instanceof View) {
            ((View) n8aVar.getParent()).invalidate();
        }
    }
}
