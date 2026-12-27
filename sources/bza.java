// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bza extends zx1 {
    public final /* synthetic */ t0b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bza(t0b t0bVar, Context context, ww5 ww5Var, Bundle bundle) {
        super(context, ww5Var, bundle);
        this.f = t0bVar;
    }

    @Override // zx1
    public final void b(boolean z) {
        t7 t7Var = this.f.e0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
