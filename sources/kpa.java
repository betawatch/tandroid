// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kpa extends pw1 {
    public final /* synthetic */ era f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kpa(era eraVar, Context context, iq5 iq5Var, Bundle bundle) {
        super(context, iq5Var, bundle);
        this.f = eraVar;
    }

    @Override // pw1
    public final void b(boolean z) {
        t7 t7Var = this.f.q0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
