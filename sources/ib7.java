// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ib7 extends xsc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ dc7 b;

    public ib7(dc7 dc7Var, Context context) {
        this.b = dc7Var;
        this.a = context;
    }

    @Override // xsc
    public final View d(int i) {
        return new xb7(this.b, this.a, i);
    }

    @Override // xsc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // xsc
    public final int h(int i) {
        return ((ac7) this.b.e.a.get(i)).a;
    }
}
