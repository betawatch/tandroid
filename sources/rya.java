// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rya extends ix1 {
    public final /* synthetic */ m0b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rya(m0b m0bVar, Context context, aw5 aw5Var, Bundle bundle) {
        super(context, aw5Var, bundle);
        this.f = m0bVar;
    }

    @Override // ix1
    public final void b(boolean z) {
        t7 t7Var = this.f.e0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
