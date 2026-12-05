// default package

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class koa extends jw1 {
    public final /* synthetic */ bqa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public koa(bqa bqaVar, Context context, zo5 zo5Var, Bundle bundle) {
        super(context, zo5Var, bundle);
        this.f = bqaVar;
    }

    @Override // jw1
    public final void b(boolean z) {
        s7 s7Var = this.f.q0;
        if (s7Var != null) {
            s7Var.setShowSearchProgress(z);
        }
    }
}
