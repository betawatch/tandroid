// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class eb7 extends nsc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ yb7 b;

    public eb7(yb7 yb7Var, Context context) {
        this.b = yb7Var;
        this.a = context;
    }

    @Override // nsc
    public final View d(int i) {
        return new sb7(this.b, this.a, i);
    }

    @Override // nsc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // nsc
    public final int h(int i) {
        return ((vb7) this.b.e.a.get(i)).a;
    }
}
