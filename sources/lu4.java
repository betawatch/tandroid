// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        t7 t7Var = tu4Var.K;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        tu4Var.s.e(z, true);
    }

    @Override // d89
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        r0b r0bVar = this.y.s;
        if (isEmpty) {
            r0bVar.setStickerType(11);
            r0bVar.d.setText(md6.M0(2131745289, null));
        } else {
            r0bVar.setStickerType(1);
            r0bVar.d.setText(md6.a0(null, null, 2131747702, this.f));
        }
    }
}
