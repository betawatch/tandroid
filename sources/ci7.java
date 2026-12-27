// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ci7 extends xoe {
    public final /* synthetic */ Context a;
    public final /* synthetic */ xi7 b;

    public ci7(xi7 xi7Var, Context context) {
        this.b = xi7Var;
        this.a = context;
    }

    @Override // xoe
    public final View d(int i) {
        return new ri7(this.b, this.a, i);
    }

    @Override // xoe
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // xoe
    public final int h(int i) {
        return ((ui7) this.b.e.a.get(i)).a;
    }
}
