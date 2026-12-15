// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kb7 extends zsc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ fc7 b;

    public kb7(fc7 fc7Var, Context context) {
        this.b = fc7Var;
        this.a = context;
    }

    @Override // zsc
    public final View d(int i) {
        return new zb7(this.b, this.a, i);
    }

    @Override // zsc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // zsc
    public final int h(int i) {
        return ((cc7) this.b.e.a.get(i)).a;
    }
}
