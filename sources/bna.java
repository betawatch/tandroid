// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
