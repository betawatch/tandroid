// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gla extends kv1 {
    public final /* synthetic */ yma f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gla(yma ymaVar, Context context, zm5 zm5Var, Bundle bundle) {
        super(context, zm5Var, bundle);
        this.f = ymaVar;
    }

    @Override // kv1
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
