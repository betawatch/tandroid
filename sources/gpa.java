// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gpa extends gw1 {
    public final /* synthetic */ uqa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gpa(uqa uqaVar, Context context, jr5 jr5Var, Bundle bundle) {
        super(context, jr5Var, bundle);
        this.f = uqaVar;
    }

    @Override // gw1
    public final void b(boolean z) {
        r7 r7Var = this.f.e0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
