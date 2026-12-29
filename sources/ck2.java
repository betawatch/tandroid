// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ck2 extends ajf {
    public bk2 A0;

    public ck2(Context context) {
        super(context);
        b(new ak2((j39) this, (byte) 0));
    }

    public void setAdapter(bk2 bk2Var) {
        this.A0 = bk2Var;
        super.setAdapter((i58) bk2Var);
        if (bk2Var != null) {
            x(bk2Var.j(), false);
        }
    }

    @Override // ajf
    @Deprecated
    public void setAdapter(i58 i58Var) {
        if (i58Var instanceof bk2) {
            setAdapter((bk2) i58Var);
        } else {
            s98.d();
        }
    }
}
