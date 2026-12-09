// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ex4 extends lx4 {
    public final /* synthetic */ mx4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex4(mx4 mx4Var) {
        super(mx4Var);
        this.y = mx4Var;
    }

    @Override // lx4
    public final void F(boolean z) {
        mx4 mx4Var = this.y;
        t7 t7Var = mx4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        mx4Var.s.e(z, true);
    }

    @Override // mf9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        kbb kbbVar = this.y.s;
        if (isEmpty) {
            kbbVar.setStickerType(11);
            kbbVar.d.setText(kh6.M0(2131745424, null));
        } else {
            kbbVar.setStickerType(1);
            kbbVar.d.setText(kh6.a0(null, null, 2131747836, this.f));
        }
    }
}
