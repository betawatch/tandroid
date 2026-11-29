// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class oj2 extends hlc {
    public nj2 x0;

    public oj2(Context context) {
        super(context);
        b(new mj2((tv8) this, (byte) 0));
    }

    public void setAdapter(nj2 nj2Var) {
        this.x0 = nj2Var;
        super.setAdapter((bx7) nj2Var);
        if (nj2Var != null) {
            x(nj2Var.j(), false);
        }
    }

    @Override // hlc
    @Deprecated
    public void setAdapter(bx7 bx7Var) {
        if (bx7Var instanceof nj2) {
            setAdapter((nj2) bx7Var);
        } else {
            vr8.c();
        }
    }
}
