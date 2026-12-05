// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class uw4 extends bx4 {
    public final /* synthetic */ cx4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw4(cx4 cx4Var) {
        super(cx4Var);
        this.y = cx4Var;
    }

    @Override // bx4
    public final void F(boolean z) {
        cx4 cx4Var = this.y;
        s7 s7Var = cx4Var.H;
        if (s7Var != null) {
            s7Var.setShowSearchProgress(z);
        }
        cx4Var.s.e(z, true);
    }

    @Override // yd9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        gab gabVar = this.y.s;
        if (isEmpty) {
            gabVar.setStickerType(11);
            gabVar.d.setText(ag6.M0(2131745432, null));
        } else {
            gabVar.setStickerType(1);
            gabVar.d.setText(ag6.a0(null, null, 2131747844, this.f));
        }
    }
}
