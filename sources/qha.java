// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qha extends r09 {
    public final /* synthetic */ rha Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qha(rha rhaVar, Context context) {
        super(2, null, context);
        this.Q = rhaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        rha rhaVar = this.Q;
        if (rhaVar.getParent() instanceof View) {
            ((View) rhaVar.getParent()).invalidate();
        }
    }
}
