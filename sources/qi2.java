// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class qi2 extends emc {
    public pi2 x0;

    public qi2(Context context) {
        super(context);
        b(new oi2((tw8) this, (byte) 0));
    }

    public void setAdapter(pi2 pi2Var) {
        this.x0 = pi2Var;
        super.setAdapter((yx7) pi2Var);
        if (pi2Var != null) {
            x(pi2Var.j(), false);
        }
    }

    @Override // emc
    @Deprecated
    public void setAdapter(yx7 yx7Var) {
        if (yx7Var instanceof pi2) {
            setAdapter((pi2) yx7Var);
        } else {
            vd8.d();
        }
    }
}
