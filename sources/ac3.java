// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac3 implements yb6, bc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ac3(bk bkVar, int i, hl8 hl8Var, hl8 hl8Var2) {
        this.b = bkVar;
        this.a = i;
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        p99 p99Var;
        q99 q99Var = (q99) this.b;
        if (this.a == 5 || (p99Var = q99Var.h0) == null || !(view instanceof o99)) {
            return false;
        }
        p99Var.k(q99Var, ((o99) view).e, true, false);
        return true;
    }

    @Override // yb6
    public final void invoke(Object obj) {
        bk bkVar = (bk) this.b;
        ck ckVar = (ck) obj;
        ckVar.getClass();
        ckVar.y(bkVar, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ac3(q99 q99Var, int i) {
        this.b = q99Var;
        this.a = i;
    }
}
