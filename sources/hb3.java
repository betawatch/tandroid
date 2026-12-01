// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb3 implements fb6, jb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hb3(tj tjVar, int i, qk8 qk8Var, qk8 qk8Var2) {
        this.b = tjVar;
        this.a = i;
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        x89 x89Var;
        y89 y89Var = (y89) this.b;
        if (this.a == 5 || (x89Var = y89Var.h0) == null || !(view instanceof w89)) {
            return false;
        }
        x89Var.j(y89Var, ((w89) view).e, true, false);
        return true;
    }

    @Override // fb6
    public final void invoke(Object obj) {
        tj tjVar = (tj) this.b;
        uj ujVar = (uj) obj;
        ujVar.getClass();
        ujVar.y(tjVar, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hb3(y89 y89Var, int i) {
        this.b = y89Var;
        this.a = i;
    }
}
