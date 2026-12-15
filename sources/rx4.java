// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rx4 extends zx4 {
    public final /* synthetic */ ay4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx4(ay4 ay4Var) {
        super(ay4Var);
        this.y = ay4Var;
    }

    @Override // zx4
    public final void F(boolean z) {
        ay4 ay4Var = this.y;
        t7 t7Var = ay4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        ay4Var.s.e(z, true);
    }

    @Override // ig9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        wcb wcbVar = this.y.s;
        if (isEmpty) {
            wcbVar.setStickerType(11);
            wcbVar.d.setText(hi6.M0(2131745400, null));
        } else {
            wcbVar.setStickerType(1);
            wcbVar.d.setText(hi6.a0(null, null, 2131747812, this.f));
        }
    }
}
