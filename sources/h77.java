// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h77 extends mmc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ b87 b;

    public h77(b87 b87Var, Context context) {
        this.b = b87Var;
        this.a = context;
    }

    @Override // mmc
    public final View d(int i) {
        return new v77(this.b, this.a, i);
    }

    @Override // mmc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // mmc
    public final int h(int i) {
        return ((y77) this.b.e.a.get(i)).a;
    }
}
