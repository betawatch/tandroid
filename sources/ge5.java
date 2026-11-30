// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge5 implements ur4, fd, qu7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te5 b;

    public /* synthetic */ ge5(te5 te5Var, byte b) {
        this.a = b;
        this.b = te5Var;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        int i = hl.I0(a7dVar, false).d;
        te5 te5Var = this.b;
        te5Var.n0 = i;
        c81 c81Var = te5Var.G;
        if (c81Var != null) {
            c81Var.setPadding(0, 0, 0, i);
        }
        te5Var.k0();
        te5Var.i0();
        return a7d.b;
    }

    @Override // ur4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        te5 te5Var = this.b;
        switch (b) {
            case 1:
                te5Var.r0();
                break;
            default:
                te5Var.finishFragment();
                break;
        }
    }
}
