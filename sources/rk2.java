// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class rk2 extends rsc {
    public qk2 x0;

    public rk2(Context context) {
        super(context);
        b(new pk2((n29) this, (byte) 0));
    }

    public void setAdapter(qk2 qk2Var) {
        this.x0 = qk2Var;
        super.setAdapter((k38) qk2Var);
        if (qk2Var != null) {
            x(qk2Var.j(), false);
        }
    }

    @Override // rsc
    @Deprecated
    public void setAdapter(k38 k38Var) {
        if (k38Var instanceof qk2) {
            setAdapter((qk2) k38Var);
        } else {
            ld8.h();
        }
    }
}
