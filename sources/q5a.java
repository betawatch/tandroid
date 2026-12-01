// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
