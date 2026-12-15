// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class sx4 extends ay4 {
    public final /* synthetic */ by4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx4(by4 by4Var) {
        super(by4Var);
        this.y = by4Var;
    }

    @Override // ay4
    public final void F(boolean z) {
        by4 by4Var = this.y;
        t7 t7Var = by4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        by4Var.s.e(z, true);
    }

    @Override // jg9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        xcb xcbVar = this.y.s;
        if (isEmpty) {
            xcbVar.setStickerType(11);
            xcbVar.d.setText(ii6.M0(2131745400, null));
        } else {
            xcbVar.setStickerType(1);
            xcbVar.d.setText(ii6.a0(null, null, 2131747812, this.f));
        }
    }
}
