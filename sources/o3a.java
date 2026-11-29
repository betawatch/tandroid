// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o3a extends on8 {
    public final /* synthetic */ p3a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3a(p3a p3aVar, Context context) {
        super(2, null, context);
        this.N = p3aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        p3a p3aVar = this.N;
        if (p3aVar.getParent() instanceof View) {
            ((View) p3aVar.getParent()).invalidate();
        }
    }
}
