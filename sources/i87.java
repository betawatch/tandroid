// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i87 extends pnc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ c97 b;

    public i87(c97 c97Var, Context context) {
        this.b = c97Var;
        this.a = context;
    }

    @Override // pnc
    public final View d(int i) {
        return new w87(this.b, this.a, i);
    }

    @Override // pnc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // pnc
    public final int h(int i) {
        return ((z87) this.b.e.a.get(i)).a;
    }
}
