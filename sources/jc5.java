// default package

import android.view.TextureView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jc5 implements uk8 {
    public final /* synthetic */ td5 a;

    public jc5(td5 td5Var) {
        this.a = td5Var;
    }

    @Override // uk8
    public final void b(k97 k97Var) {
        td5 td5Var = this.a;
        td5Var.F1.N0(true);
        td5Var.R3.f.r0(ul.M(13.0f), ul.M(13.0f), 0, 0);
        td5Var.b.invalidate();
    }

    @Override // uk8
    public final TextureView k() {
        return null;
    }

    @Override // uk8
    public final void m(k97 k97Var) {
        this.a.b.invalidate();
    }
}
