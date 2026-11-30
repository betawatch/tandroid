// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd5 implements pr4, ed, it7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd5 b;

    public /* synthetic */ cd5(pd5 pd5Var, byte b) {
        this.a = b;
        this.b = pd5Var;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        int i = gl.I0(i5dVar, false).d;
        pd5 pd5Var = this.b;
        pd5Var.n0 = i;
        c81 c81Var = pd5Var.G;
        if (c81Var != null) {
            c81Var.setPadding(0, 0, 0, i);
        }
        pd5Var.j0();
        pd5Var.h0();
        return i5d.b;
    }

    @Override // pr4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        pd5 pd5Var = this.b;
        switch (b) {
            case 1:
                pd5Var.q0();
                break;
            default:
                pd5Var.finishFragment();
                break;
        }
    }
}
