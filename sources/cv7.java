// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cv7 implements ob1 {
    public final mq4 a;
    public final /* synthetic */ dv7 b;

    public cv7(dv7 dv7Var, mq4 mq4Var) {
        this.b = dv7Var;
        this.a = mq4Var;
    }

    @Override // ob1
    public final void cancel() {
        dv7 dv7Var = this.b;
        wt wtVar = dv7Var.b;
        mq4 mq4Var = this.a;
        wtVar.remove(mq4Var);
        if (mt5.a(dv7Var.c, mq4Var)) {
            mq4Var.a();
            dv7Var.c = null;
        }
        mq4Var.b.remove(this);
        ls4 ls4Var = mq4Var.c;
        if (ls4Var != null) {
            ls4Var.invoke();
        }
        mq4Var.c = null;
    }
}
