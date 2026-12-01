// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class qv4 extends xv4 {
    public final /* synthetic */ yv4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv4(yv4 yv4Var) {
        super(yv4Var);
        this.y = yv4Var;
    }

    @Override // xv4
    public final void F(boolean z) {
        yv4 yv4Var = this.y;
        r7 r7Var = yv4Var.H;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        yv4Var.s.e(z, true);
    }

    @Override // cc9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        a8b a8bVar = this.y.s;
        if (isEmpty) {
            a8bVar.setStickerType(11);
            a8bVar.d.setText(ue6.M0(2131745478, null));
        } else {
            a8bVar.setStickerType(1);
            a8bVar.d.setText(ue6.a0(null, null, 2131747887, this.f));
        }
    }
}
