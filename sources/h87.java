// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
