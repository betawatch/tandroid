// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class rk2 extends psc {
    public qk2 x0;

    public rk2(Context context) {
        super(context);
        b(new pk2((l29) this, (byte) 0));
    }

    public void setAdapter(qk2 qk2Var) {
        this.x0 = qk2Var;
        super.setAdapter((h38) qk2Var);
        if (qk2Var != null) {
            x(qk2Var.j(), false);
        }
    }

    @Override // psc
    @Deprecated
    public void setAdapter(h38 h38Var) {
        if (h38Var instanceof qk2) {
            setAdapter((qk2) h38Var);
        } else {
            jd8.h();
        }
    }
}
