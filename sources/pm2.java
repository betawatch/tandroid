// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class pm2 extends poe {
    public om2 A0;

    public pm2(Context context) {
        super(context);
        b(new nm2((la9) this, (byte) 0));
    }

    public void setAdapter(om2 om2Var) {
        this.A0 = om2Var;
        super.setAdapter((ib8) om2Var);
        if (om2Var != null) {
            x(om2Var.j(), false);
        }
    }

    @Override // poe
    @Deprecated
    public void setAdapter(ib8 ib8Var) {
        if (ib8Var instanceof om2) {
            setAdapter((om2) ib8Var);
        } else {
            lf8.d();
        }
    }
}
