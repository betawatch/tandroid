// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bv7 implements o46, ob1 {
    public final j46 a;
    public final mq4 b;
    public cv7 c;
    public final /* synthetic */ dv7 d;

    public bv7(dv7 dv7Var, j46 j46Var, mq4 mq4Var) {
        mq4Var.getClass();
        this.d = dv7Var;
        this.a = j46Var;
        this.b = mq4Var;
        j46Var.a(this);
    }

    @Override // o46
    public final void b(r46 r46Var, h46 h46Var) {
        if (h46Var == h46.ON_START) {
            dv7 dv7Var = this.d;
            wt wtVar = dv7Var.b;
            mq4 mq4Var = this.b;
            wtVar.addLast(mq4Var);
            cv7 cv7Var = new cv7(dv7Var, mq4Var);
            mq4Var.b.add(cv7Var);
            dv7Var.c();
            mq4Var.c = new qz2(0, dv7Var, dv7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = cv7Var;
            return;
        }
        if (h46Var != h46.ON_STOP) {
            if (h46Var == h46.ON_DESTROY) {
                cancel();
            }
        } else {
            cv7 cv7Var2 = this.c;
            if (cv7Var2 != null) {
                cv7Var2.cancel();
            }
        }
    }

    @Override // ob1
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        cv7 cv7Var = this.c;
        if (cv7Var != null) {
            cv7Var.cancel();
        }
        this.c = null;
    }
}
