// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class uh2 extends drf {
    public th2 A0;

    public uh2(Context context) {
        super(context);
        b(new sh2((wu8) this, (byte) 0));
    }

    public void setAdapter(th2 th2Var) {
        this.A0 = th2Var;
        super.setAdapter((iy7) th2Var);
        if (th2Var != null) {
            x(th2Var.j(), false);
        }
    }

    @Override // drf
    @Deprecated
    public void setAdapter(iy7 iy7Var) {
        if (iy7Var instanceof th2) {
            setAdapter((th2) iy7Var);
        } else {
            r28.d();
        }
    }
}
