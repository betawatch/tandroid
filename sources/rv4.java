// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class rv4 extends yv4 {
    public final /* synthetic */ zv4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rv4(zv4 zv4Var) {
        super(zv4Var);
        this.y = zv4Var;
    }

    @Override // yv4
    public final void F(boolean z) {
        zv4 zv4Var = this.y;
        r7 r7Var = zv4Var.H;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        zv4Var.s.e(z, true);
    }

    @Override // bc9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        z7b z7bVar = this.y.s;
        if (isEmpty) {
            z7bVar.setStickerType(11);
            z7bVar.d.setText(ve6.M0(2131745480, null));
        } else {
            z7bVar.setStickerType(1);
            z7bVar.d.setText(ve6.a0(null, null, 2131747889, this.f));
        }
    }
}
