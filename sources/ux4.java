// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ux4 extends cy4 {
    public final /* synthetic */ dy4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux4(dy4 dy4Var) {
        super(dy4Var);
        this.y = dy4Var;
    }

    @Override // cy4
    public final void F(boolean z) {
        dy4 dy4Var = this.y;
        t7 t7Var = dy4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        dy4Var.s.e(z, true);
    }

    @Override // lg9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        zcb zcbVar = this.y.s;
        if (isEmpty) {
            zcbVar.setStickerType(11);
            zcbVar.d.setText(ki6.M0(2131745400, null));
        } else {
            zcbVar.setStickerType(1);
            zcbVar.d.setText(ki6.a0(null, null, 2131747812, this.f));
        }
    }
}
