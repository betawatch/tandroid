// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class uu4 extends bv4 {
    public final /* synthetic */ cv4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu4(cv4 cv4Var) {
        super(cv4Var);
        this.y = cv4Var;
    }

    @Override // bv4
    public final void F(boolean z) {
        cv4 cv4Var = this.y;
        r7 r7Var = cv4Var.H;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        cv4Var.s.e(z, true);
    }

    @Override // aa9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        v5b v5bVar = this.y.s;
        if (isEmpty) {
            v5bVar.setStickerType(11);
            v5bVar.d.setText(nd6.M0(2131745456, null));
        } else {
            v5bVar.setStickerType(1);
            v5bVar.d.setText(nd6.a0(null, null, 2131747865, this.f));
        }
    }
}
