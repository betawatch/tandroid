// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p5a extends sp8 {
    public final /* synthetic */ q5a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5a(q5a q5aVar, Context context) {
        super(2, null, context);
        this.N = q5aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        q5a q5aVar = this.N;
        if (q5aVar.getParent() instanceof View) {
            ((View) q5aVar.getParent()).invalidate();
        }
    }
}
