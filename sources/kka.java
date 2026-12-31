// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kka extends ev1 {
    public final /* synthetic */ tla f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kka(tla tlaVar, Context context, fo5 fo5Var, Bundle bundle) {
        super(context, fo5Var, bundle);
        this.f = tlaVar;
    }

    @Override // ev1
    public final void b(boolean z) {
        t7 t7Var = this.f.e0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
