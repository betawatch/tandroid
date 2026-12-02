// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb3 implements fb6, kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hb3(tj tjVar, int i, sk8 sk8Var, sk8 sk8Var2) {
        this.b = tjVar;
        this.a = i;
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        z89 z89Var;
        a99 a99Var = (a99) this.b;
        if (this.a == 5 || (z89Var = a99Var.h0) == null || !(view instanceof y89)) {
            return false;
        }
        z89Var.j(a99Var, ((y89) view).e, true, false);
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
    public /* synthetic */ hb3(a99 a99Var, int i) {
        this.b = a99Var;
        this.a = i;
    }
}
