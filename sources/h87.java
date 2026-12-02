// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
