// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class qvb extends sq6 {
    public final /* synthetic */ rvb V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qvb(rvb rvbVar, Context context, float f) {
        super(context, f);
        this.V = rvbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.V.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
