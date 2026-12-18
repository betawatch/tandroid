// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class nub extends mp6 {
    public final /* synthetic */ oub V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nub(oub oubVar, Context context, float f) {
        super(context, f);
        this.V = oubVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.V.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
