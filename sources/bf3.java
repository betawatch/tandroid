// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf3 implements zk6, fn9, an9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bf3(nl nlVar, int i, yv8 yv8Var, yv8 yv8Var2) {
        this.b = nlVar;
        this.a = i;
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        vk9 vk9Var;
        wk9 wk9Var = (wk9) this.b;
        if (this.a == 5 || (vk9Var = wk9Var.k0) == null || !(view instanceof uk9)) {
            return false;
        }
        vk9Var.o(wk9Var, ((uk9) view).e, true, false);
        return true;
    }

    @Override // zk6
    public final void invoke(Object obj) {
        nl nlVar = (nl) this.b;
        ol olVar = (ol) obj;
        olVar.getClass();
        olVar.v(nlVar, this.a);
    }

    @Override // an9
    public final int run() {
        a7b a7bVar = (a7b) this.b;
        return a7bVar.a.J1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bf3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
