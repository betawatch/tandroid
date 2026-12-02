// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class jj2 extends lnc {
    public ij2 x0;

    public jj2(Context context) {
        super(context);
        b(new hj2((xx8) this, (byte) 0));
    }

    public void setAdapter(ij2 ij2Var) {
        this.x0 = ij2Var;
        super.setAdapter((dz7) ij2Var);
        if (ij2Var != null) {
            x(ij2Var.j(), false);
        }
    }

    @Override // lnc
    @Deprecated
    public void setAdapter(dz7 dz7Var) {
        if (dz7Var instanceof ij2) {
            setAdapter((ij2) dz7Var);
        } else {
            af8.d();
        }
    }
}
