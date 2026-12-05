// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cv8 implements k39 {
    public final /* synthetic */ byte a = 1;
    public final k39 b;
    public final ru5 c;

    public cv8(ru5 ru5Var, k39 k39Var) {
        this.c = ru5Var;
        this.b = k39Var;
    }

    @Override // l39
    public final Object get() {
        byte b = this.a;
        ru5 ru5Var = this.c;
        k39 k39Var = this.b;
        switch (b) {
            case 0:
                return new bv8((Context) ru5Var.a, (lkc) k39Var.get());
            default:
                return new rg9((fs) k39Var.get(), (jz2) ru5Var.a);
        }
    }

    public cv8(k39 k39Var, ru5 ru5Var) {
        this.b = k39Var;
        this.c = ru5Var;
    }
}
