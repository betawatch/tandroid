// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hb7 extends vsc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ cc7 b;

    public hb7(cc7 cc7Var, Context context) {
        this.b = cc7Var;
        this.a = context;
    }

    @Override // vsc
    public final View d(int i) {
        return new wb7(this.b, this.a, i);
    }

    @Override // vsc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // vsc
    public final int h(int i) {
        return ((zb7) this.b.e.a.get(i)).a;
    }
}
