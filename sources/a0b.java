// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a0b extends ay1 {
    public final /* synthetic */ s1b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0b(s1b s1bVar, Context context, yw5 yw5Var, Bundle bundle) {
        super(context, yw5Var, bundle);
        this.f = s1bVar;
    }

    @Override // ay1
    public final void b(boolean z) {
        t7 t7Var = this.f.e0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
