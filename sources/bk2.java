// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class bk2 extends dff {
    public ak2 A0;

    public bk2(Context context) {
        super(context);
        b(new zj2((s19) this, (byte) 0));
    }

    public void setAdapter(ak2 ak2Var) {
        this.A0 = ak2Var;
        super.setAdapter((p38) ak2Var);
        if (ak2Var != null) {
            x(ak2Var.j(), false);
        }
    }

    @Override // dff
    @Deprecated
    public void setAdapter(p38 p38Var) {
        if (p38Var instanceof ak2) {
            setAdapter((ak2) p38Var);
        } else {
            q78.d();
        }
    }
}
