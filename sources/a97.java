// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a97 extends noc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ u97 b;

    public a97(u97 u97Var, Context context) {
        this.b = u97Var;
        this.a = context;
    }

    @Override // noc
    public final View d(int i) {
        return new o97(this.b, this.a, i);
    }

    @Override // noc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // noc
    public final int h(int i) {
        return ((r97) this.b.e.a.get(i)).a;
    }
}
