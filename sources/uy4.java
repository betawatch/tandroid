// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uy4 extends bz4 {
    public final /* synthetic */ cz4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy4(cz4 cz4Var) {
        super(cz4Var);
        this.y = cz4Var;
    }

    @Override // bz4
    public final void F(boolean z) {
        cz4 cz4Var = this.y;
        r7 r7Var = cz4Var.K;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        cz4Var.s.e(z, true);
    }

    @Override // of9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        zab zabVar = this.y.s;
        if (isEmpty) {
            zabVar.setStickerType(11);
            zabVar.d.setText(ki6.M0(2131745322, null));
        } else {
            zabVar.setStickerType(1);
            zabVar.d.setText(ki6.a0(null, null, 2131747735, this.f));
        }
    }
}
