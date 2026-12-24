// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rsa extends iw1 {
    public final /* synthetic */ kua f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rsa(kua kuaVar, Context context, tr5 tr5Var, Bundle bundle) {
        super(context, tr5Var, bundle);
        this.f = kuaVar;
    }

    @Override // iw1
    public final void b(boolean z) {
        t7 t7Var = this.f.b0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
