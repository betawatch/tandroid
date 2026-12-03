// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class lw4 extends sw4 {
    public final /* synthetic */ tw4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lw4(tw4 tw4Var) {
        super(tw4Var);
        this.y = tw4Var;
    }

    @Override // sw4
    public final void F(boolean z) {
        tw4 tw4Var = this.y;
        r7 r7Var = tw4Var.H;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        tw4Var.s.e(z, true);
    }

    @Override // sc9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        t8b t8bVar = this.y.s;
        if (isEmpty) {
            t8bVar.setStickerType(11);
            t8bVar.d.setText(qf6.M0(2131745472, null));
        } else {
            t8bVar.setStickerType(1);
            t8bVar.d.setText(qf6.a0(null, null, 2131747884, this.f));
        }
    }
}
