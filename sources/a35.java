// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class a35 extends h35 {
    public final /* synthetic */ i35 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a35(i35 i35Var) {
        super(i35Var);
        this.y = i35Var;
    }

    @Override // h35
    public final void F(boolean z) {
        i35 i35Var = this.y;
        t7 t7Var = i35Var.K;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        i35Var.s.e(z, true);
    }

    @Override // zo9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        omb ombVar = this.y.s;
        if (isEmpty) {
            ombVar.setStickerType(11);
            ombVar.d.setText(xo6.M0(2131745319, null));
        } else {
            ombVar.setStickerType(1);
            ombVar.d.setText(xo6.a0(null, null, 2131747732, this.f));
        }
    }
}
