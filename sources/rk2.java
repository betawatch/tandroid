// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class rk2 extends fsc {
    public qk2 x0;

    public rk2(Context context) {
        super(context);
        b(new pk2((h29) this, (byte) 0));
    }

    public void setAdapter(qk2 qk2Var) {
        this.x0 = qk2Var;
        super.setAdapter((c38) qk2Var);
        if (qk2Var != null) {
            x(qk2Var.j(), false);
        }
    }

    @Override // fsc
    @Deprecated
    public void setAdapter(c38 c38Var) {
        if (c38Var instanceof qk2) {
            setAdapter((qk2) c38Var);
        } else {
            fd8.h();
        }
    }
}
