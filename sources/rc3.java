// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc3 implements gf6, rh9, mh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rc3(ok okVar, int i, pq8 pq8Var, pq8 pq8Var2) {
        this.b = okVar;
        this.a = i;
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        gf9 gf9Var;
        hf9 hf9Var = (hf9) this.b;
        if (this.a == 5 || (gf9Var = hf9Var.h0) == null || !(view instanceof ff9)) {
            return false;
        }
        gf9Var.b(hf9Var, ((ff9) view).e, true, false);
        return true;
    }

    @Override // gf6
    public final void invoke(Object obj) {
        ok okVar = (ok) this.b;
        pk pkVar = (pk) obj;
        pkVar.getClass();
        pkVar.y(okVar, this.a);
    }

    @Override // mh9
    public final int run() {
        m0b m0bVar = (m0b) this.b;
        return m0bVar.a.I1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
