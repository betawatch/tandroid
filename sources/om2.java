// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class om2 extends ane {
    public nm2 A0;

    public om2(Context context) {
        super(context);
        b(new mm2((m99) this, (byte) 0));
    }

    public void setAdapter(nm2 nm2Var) {
        this.A0 = nm2Var;
        super.setAdapter((ia8) nm2Var);
        if (nm2Var != null) {
            x(nm2Var.j(), false);
        }
    }

    @Override // ane
    @Deprecated
    public void setAdapter(ia8 ia8Var) {
        if (ia8Var instanceof nm2) {
            setAdapter((nm2) ia8Var);
        } else {
            le8.d();
        }
    }
}
