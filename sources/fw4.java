// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fw4 extends mw4 {
    public final /* synthetic */ nw4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw4(nw4 nw4Var) {
        super(nw4Var);
        this.y = nw4Var;
    }

    @Override // mw4
    public final void F(boolean z) {
        nw4 nw4Var = this.y;
        t7 t7Var = nw4Var.K;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        nw4Var.s.e(z, true);
    }

    @Override // vb9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        r5b r5bVar = this.y.s;
        if (isEmpty) {
            r5bVar.setStickerType(11);
            r5bVar.d.setText(rf6.M0(2131745289, null));
        } else {
            r5bVar.setStickerType(1);
            r5bVar.d.setText(rf6.a0(null, null, 2131747702, this.f));
        }
    }
}
