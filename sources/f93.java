// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f93 extends yib implements mt4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f93(w93 w93Var, fy2 fy2Var) {
        super(3, fy2Var);
        this.c = w93Var;
    }

    @Override // mt4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        icc iccVar = icc.a;
        switch (b) {
            case 0:
                return new f93((w93) this.c, (fy2) obj3).invokeSuspend(iccVar);
            default:
                ((Boolean) obj2).getClass();
                f93 f93Var = new f93(3, (fy2) obj3);
                f93Var.c = (od4) obj;
                return f93Var.invokeSuspend(iccVar);
        }
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        bz2 bz2Var = bz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    w0f.b(obj);
                    w93 w93Var = (w93) this.c;
                    this.b = true;
                    if (w93Var.b(this) == bz2Var) {
                        return bz2Var;
                    }
                } else {
                    if (!z) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w0f.b(obj);
                }
                return icc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        w0f.b(obj);
                        return obj;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
                od4 od4Var = (od4) this.c;
                this.b = true;
                od4Var.getClass();
                Object a = od4.a(od4Var, this);
                return a == bz2Var ? bz2Var : a;
        }
    }

    public /* synthetic */ f93(int i, fy2 fy2Var) {
        super(i, fy2Var);
    }
}
