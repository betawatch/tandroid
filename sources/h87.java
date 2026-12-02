// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class h87 extends tnc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ b97 b;

    public h87(b97 b97Var, Context context) {
        this.b = b97Var;
        this.a = context;
    }

    @Override // tnc
    public final View d(int i) {
        return new v87(this.b, this.a, i);
    }

    @Override // tnc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // tnc
    public final int h(int i) {
        return ((y87) this.b.e.a.get(i)).a;
    }
}
