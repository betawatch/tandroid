// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class jmb extends ck6 {
    public final /* synthetic */ kmb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jmb(kmb kmbVar, Context context, float f) {
        super(context, f);
        this.S = kmbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
