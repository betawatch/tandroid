// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ana extends jw1 {
    public final /* synthetic */ toa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ana(toa toaVar, Context context, qo5 qo5Var, Bundle bundle) {
        super(context, qo5Var, bundle);
        this.f = toaVar;
    }

    @Override // jw1
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
