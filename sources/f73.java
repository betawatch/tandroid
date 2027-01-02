// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f73 extends sdb implements dt4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f73(w73 w73Var, iw2 iw2Var) {
        super(3, iw2Var);
        this.c = w73Var;
    }

    @Override // dt4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        egf egfVar = egf.a;
        switch (b) {
            case 0:
                return new f73((w73) this.c, (iw2) obj3).invokeSuspend(egfVar);
            default:
                ((Boolean) obj2).getClass();
                f73 f73Var = new f73(3, (iw2) obj3);
                f73Var.c = (id4) obj;
                return f73Var.invokeSuspend(egfVar);
        }
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        dx2 dx2Var = dx2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    d8i.b(obj);
                    w73 w73Var = (w73) this.c;
                    this.b = true;
                    if (w73Var.b(this) == dx2Var) {
                        return dx2Var;
                    }
                } else {
                    if (!z) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d8i.b(obj);
                }
                return egf.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        d8i.b(obj);
                        return obj;
                    }
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d8i.b(obj);
                id4 id4Var = (id4) this.c;
                this.b = true;
                id4Var.getClass();
                Object a = id4.a(id4Var, this);
                return a == dx2Var ? dx2Var : a;
        }
    }

    public /* synthetic */ f73(int i, iw2 iw2Var) {
        super(i, iw2Var);
    }
}
