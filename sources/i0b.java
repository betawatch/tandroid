// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i0b extends hy1 {
    public final /* synthetic */ a2b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0b(a2b a2bVar, Context context, hx5 hx5Var, Bundle bundle) {
        super(context, hx5Var, bundle);
        this.f = a2bVar;
    }

    @Override // hy1
    public final void b(boolean z) {
        t7 t7Var = this.f.e0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
