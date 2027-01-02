// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ufa extends su1 {
    public final /* synthetic */ yga f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ufa(yga ygaVar, Context context, hm5 hm5Var, Bundle bundle) {
        super(context, hm5Var, bundle);
        this.f = ygaVar;
    }

    @Override // su1
    public final void b(boolean z) {
        t7 t7Var = this.f.e0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
