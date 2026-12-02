// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class rhb extends rg6 {
    public final /* synthetic */ shb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rhb(shb shbVar, Context context, float f) {
        super(context, f);
        this.S = shbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
