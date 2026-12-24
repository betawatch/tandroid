// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf3 implements hl6, ko9, fo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kf3(pl plVar, int i, dx8 dx8Var, dx8 dx8Var2) {
        this.b = plVar;
        this.a = i;
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        am9 am9Var;
        bm9 bm9Var = (bm9) this.b;
        if (this.a == 5 || (am9Var = bm9Var.k0) == null || !(view instanceof zl9)) {
            return false;
        }
        am9Var.y(bm9Var, ((zl9) view).e, true, false);
        return true;
    }

    @Override // hl6
    public final void invoke(Object obj) {
        pl plVar = (pl) this.b;
        ql qlVar = (ql) obj;
        qlVar.getClass();
        qlVar.v(plVar, this.a);
    }

    @Override // fo9
    public final int run() {
        g8b g8bVar = (g8b) this.b;
        return g8bVar.a.I1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kf3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
