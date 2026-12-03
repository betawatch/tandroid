// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class g6a extends iq8 {
    public final /* synthetic */ h6a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6a(h6a h6aVar, Context context) {
        super(2, null, context);
        this.N = h6aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        h6a h6aVar = this.N;
        if (h6aVar.getParent() instanceof View) {
            ((View) h6aVar.getParent()).invalidate();
        }
    }
}
