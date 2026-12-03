// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
