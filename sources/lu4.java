// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class lu4 extends su4 {
    public final /* synthetic */ tu4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu4(tu4 tu4Var) {
        super(tu4Var);
        this.y = tu4Var;
    }

    @Override // su4
    public final void F(boolean z) {
        tu4 tu4Var = this.y;
        r7 r7Var = tu4Var.H;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        tu4Var.s.e(z, true);
    }

    @Override // r99
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        o5b o5bVar = this.y.s;
        if (isEmpty) {
            o5bVar.setStickerType(11);
            o5bVar.d.setText(sc6.M0(2131745480, null));
        } else {
            o5bVar.setStickerType(1);
            o5bVar.d.setText(sc6.a0(null, null, 2131747889, this.f));
        }
    }
}
