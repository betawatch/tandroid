// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class omb extends cl6 {
    public final /* synthetic */ pmb V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public omb(pmb pmbVar, Context context, float f) {
        super(context, f);
        this.V = pmbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.V.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
