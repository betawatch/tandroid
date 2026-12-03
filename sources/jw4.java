// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class jw4 extends qw4 {
    public final /* synthetic */ rw4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw4(rw4 rw4Var) {
        super(rw4Var);
        this.y = rw4Var;
    }

    @Override // qw4
    public final void F(boolean z) {
        rw4 rw4Var = this.y;
        r7 r7Var = rw4Var.H;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        rw4Var.s.e(z, true);
    }

    @Override // rc9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        s8b s8bVar = this.y.s;
        if (isEmpty) {
            s8bVar.setStickerType(11);
            s8bVar.d.setText(of6.M0(2131745475, null));
        } else {
            s8bVar.setStickerType(1);
            s8bVar.d.setText(of6.a0(null, null, 2131747884, this.f));
        }
    }
}
