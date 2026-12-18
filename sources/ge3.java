// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge3 implements yj6, rm9, mm9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ge3(pk pkVar, int i, qv8 qv8Var, qv8 qv8Var2) {
        this.b = pkVar;
        this.a = i;
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        gk9 gk9Var;
        hk9 hk9Var = (hk9) this.b;
        if (this.a == 5 || (gk9Var = hk9Var.k0) == null || !(view instanceof fk9)) {
            return false;
        }
        gk9Var.z(hk9Var, ((fk9) view).e, true, false);
        return true;
    }

    @Override // yj6
    public final void invoke(Object obj) {
        pk pkVar = (pk) this.b;
        qk qkVar = (qk) obj;
        qkVar.getClass();
        qkVar.x(pkVar, this.a);
    }

    @Override // mm9
    public final int run() {
        k6b k6bVar = (k6b) this.b;
        return k6bVar.a.H1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ge3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
