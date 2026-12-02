// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class kw4 extends rw4 {
    public final /* synthetic */ sw4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw4(sw4 sw4Var) {
        super(sw4Var);
        this.y = sw4Var;
    }

    @Override // rw4
    public final void F(boolean z) {
        sw4 sw4Var = this.y;
        r7 r7Var = sw4Var.H;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        sw4Var.s.e(z, true);
    }

    @Override // sc9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        t8b t8bVar = this.y.s;
        if (isEmpty) {
            t8bVar.setStickerType(11);
            t8bVar.d.setText(pf6.M0(2131745475, null));
        } else {
            t8bVar.setStickerType(1);
            t8bVar.d.setText(pf6.a0(null, null, 2131747884, this.f));
        }
    }
}
