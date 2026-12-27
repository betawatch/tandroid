// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class hwb extends oq6 {
    public final /* synthetic */ iwb V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwb(iwb iwbVar, Context context, float f) {
        super(context, f);
        this.V = iwbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.V.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
