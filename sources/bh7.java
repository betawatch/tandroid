// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bh7 extends h3d {
    public final /* synthetic */ Context a;
    public final /* synthetic */ vh7 b;

    public bh7(vh7 vh7Var, Context context) {
        this.b = vh7Var;
        this.a = context;
    }

    @Override // h3d
    public final View d(int i) {
        return new ph7(this.b, this.a, i);
    }

    @Override // h3d
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // h3d
    public final int h(int i) {
        return ((sh7) this.b.e.a.get(i)).a;
    }
}
