// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class u25 extends b35 {
    public final /* synthetic */ c35 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u25(c35 c35Var) {
        super(c35Var);
        this.y = c35Var;
    }

    @Override // b35
    public final void F(boolean z) {
        c35 c35Var = this.y;
        t7 t7Var = c35Var.K;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        c35Var.s.e(z, true);
    }

    @Override // to9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        hmb hmbVar = this.y.s;
        if (isEmpty) {
            hmbVar.setStickerType(11);
            hmbVar.d.setText(qo6.M0(2131745322, null));
        } else {
            hmbVar.setStickerType(1);
            hmbVar.d.setText(qo6.a0(null, null, 2131747735, this.f));
        }
    }
}
