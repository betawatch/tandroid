// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cx4 extends jx4 {
    public final /* synthetic */ kx4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx4(kx4 kx4Var) {
        super(kx4Var);
        this.y = kx4Var;
    }

    @Override // jx4
    public final void F(boolean z) {
        kx4 kx4Var = this.y;
        t7 t7Var = kx4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        kx4Var.s.e(z, true);
    }

    @Override // df9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        gbb gbbVar = this.y.s;
        if (isEmpty) {
            gbbVar.setStickerType(11);
            gbbVar.d.setText(jh6.M0(2131745416, null));
        } else {
            gbbVar.setStickerType(1);
            gbbVar.d.setText(jh6.a0(null, null, 2131747828, this.f));
        }
    }
}
