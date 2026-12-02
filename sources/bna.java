// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class bna extends jw1 {
    public final /* synthetic */ uoa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bna(uoa uoaVar, Context context, ro5 ro5Var, Bundle bundle) {
        super(context, ro5Var, bundle);
        this.f = uoaVar;
    }

    @Override // jw1
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
