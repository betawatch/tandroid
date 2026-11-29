// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hka extends hw1 {
    public final /* synthetic */ zla f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hka(zla zlaVar, Context context, qm5 qm5Var, Bundle bundle) {
        super(context, qm5Var, bundle);
        this.f = zlaVar;
    }

    @Override // hw1
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
