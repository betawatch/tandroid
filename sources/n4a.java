// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n4a extends no8 {
    public final /* synthetic */ o4a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4a(o4a o4aVar, Context context) {
        super(2, null, context);
        this.N = o4aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        o4a o4aVar = this.N;
        if (o4aVar.getParent() instanceof View) {
            ((View) o4aVar.getParent()).invalidate();
        }
    }
}
