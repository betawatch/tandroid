// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class jw3 extends mmc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ lx3 c;

    public jw3(lx3 lx3Var, boolean z, Context context) {
        this.c = lx3Var;
        this.a = z;
        this.b = context;
    }

    @Override // mmc
    public final void b(View view, int i, int i2) {
        uw3 uw3Var = (uw3) view;
        if (this.a) {
            i = 1;
        }
        uw3Var.a(i);
    }

    @Override // mmc
    public final View d(int i) {
        Context context = this.b;
        lx3 lx3Var = this.c;
        return i == 1 ? new tw3(lx3Var, context) : new ax3(lx3Var, context);
    }

    @Override // mmc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // mmc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
