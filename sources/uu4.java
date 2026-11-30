// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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

    @Override // xa9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        u6b u6bVar = this.y.s;
        if (isEmpty) {
            u6bVar.setStickerType(11);
            u6bVar.d.setText(xd6.M0(2131745480, null));
        } else {
            u6bVar.setStickerType(1);
            u6bVar.d.setText(xd6.a0(null, null, 2131747889, this.f));
        }
    }
}
