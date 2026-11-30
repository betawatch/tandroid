// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class pi2 extends wkc {
    public oi2 x0;

    public pi2(Context context) {
        super(context);
        b(new ni2((kv8) this, (byte) 0));
    }

    public void setAdapter(oi2 oi2Var) {
        this.x0 = oi2Var;
        super.setAdapter((rw7) oi2Var);
        if (oi2Var != null) {
            x(oi2Var.j(), false);
        }
    }

    @Override // wkc
    @Deprecated
    public void setAdapter(rw7 rw7Var) {
        if (rw7Var instanceof oi2) {
            setAdapter((oi2) rw7Var);
        } else {
            q09.c();
        }
    }
}
