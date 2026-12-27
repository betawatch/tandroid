// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class t25 extends a35 {
    public final /* synthetic */ b35 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t25(b35 b35Var) {
        super(b35Var);
        this.y = b35Var;
    }

    @Override // a35
    public final void F(boolean z) {
        b35 b35Var = this.y;
        t7 t7Var = b35Var.K;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        b35Var.s.e(z, true);
    }

    @Override // un9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        ilb ilbVar = this.y.s;
        if (isEmpty) {
            ilbVar.setStickerType(11);
            ilbVar.d.setText(oo6.M0(2131745322, null));
        } else {
            ilbVar.setStickerType(1);
            ilbVar.d.setText(oo6.a0(null, null, 2131747735, this.f));
        }
    }
}
