// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class px4 extends xx4 {
    public final /* synthetic */ yx4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px4(yx4 yx4Var) {
        super(yx4Var);
        this.y = yx4Var;
    }

    @Override // xx4
    public final void F(boolean z) {
        yx4 yx4Var = this.y;
        t7 t7Var = yx4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        yx4Var.s.e(z, true);
    }

    @Override // fg9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        tcb tcbVar = this.y.s;
        if (isEmpty) {
            tcbVar.setStickerType(11);
            tcbVar.d.setText(fi6.M0(2131745400, null));
        } else {
            tcbVar.setStickerType(1);
            tcbVar.d.setText(fi6.a0(null, null, 2131747812, this.f));
        }
    }
}
