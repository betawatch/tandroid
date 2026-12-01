// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class jj2 extends hnc {
    public ij2 x0;

    public jj2(Context context) {
        super(context);
        b(new hj2((wx8) this, (byte) 0));
    }

    public void setAdapter(ij2 ij2Var) {
        this.x0 = ij2Var;
        super.setAdapter((cz7) ij2Var);
        if (ij2Var != null) {
            x(ij2Var.j(), false);
        }
    }

    @Override // hnc
    @Deprecated
    public void setAdapter(cz7 cz7Var) {
        if (cz7Var instanceof ij2) {
            setAdapter((ij2) cz7Var);
        } else {
            ze8.d();
        }
    }
}
