// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class c97 extends ooc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ w97 b;

    public c97(w97 w97Var, Context context) {
        this.b = w97Var;
        this.a = context;
    }

    @Override // ooc
    public final View d(int i) {
        return new q97(this.b, this.a, i);
    }

    @Override // ooc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // ooc
    public final int h(int i) {
        return ((t97) this.b.e.a.get(i)).a;
    }
}
