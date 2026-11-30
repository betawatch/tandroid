// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g3a extends fn8 {
    public final /* synthetic */ h3a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3a(h3a h3aVar, Context context) {
        super(2, null, context);
        this.N = h3aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        h3a h3aVar = this.N;
        if (h3aVar.getParent() instanceof View) {
            ((View) h3aVar.getParent()).invalidate();
        }
    }
}
