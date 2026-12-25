// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class if3 implements fl6, kn9, fn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ if3(pl plVar, int i, dw8 dw8Var, dw8 dw8Var2) {
        this.b = plVar;
        this.a = i;
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        al9 al9Var;
        bl9 bl9Var = (bl9) this.b;
        if (this.a == 5 || (al9Var = bl9Var.k0) == null || !(view instanceof zk9)) {
            return false;
        }
        al9Var.y(bl9Var, ((zk9) view).e, true, false);
        return true;
    }

    @Override // fl6
    public final void invoke(Object obj) {
        pl plVar = (pl) this.b;
        ql qlVar = (ql) obj;
        qlVar.getClass();
        qlVar.v(plVar, this.a);
    }

    @Override // fn9
    public final int run() {
        h7b h7bVar = (h7b) this.b;
        return h7bVar.a.J1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ if3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
