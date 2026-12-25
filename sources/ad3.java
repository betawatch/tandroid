// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ad3 extends bzb implements q15 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad3(rd3 rd3Var, v13 v13Var) {
        super(3, v13Var);
        this.c = rd3Var;
    }

    @Override // q15
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        etc etcVar = etc.a;
        switch (b) {
            case 0:
                return new ad3((rd3) this.c, (v13) obj3).invokeSuspend(etcVar);
            default:
                ((Boolean) obj2).getClass();
                ad3 ad3Var = new ad3(3, (v13) obj3);
                ad3Var.c = (cl4) obj;
                return ad3Var.invokeSuspend(etcVar);
        }
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        r23 r23Var = r23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    blf.b(obj);
                    rd3 rd3Var = (rd3) this.c;
                    this.b = true;
                    if (rd3Var.b(this) == r23Var) {
                        return r23Var;
                    }
                } else {
                    if (!z) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    blf.b(obj);
                }
                return etc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        blf.b(obj);
                        return obj;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
                cl4 cl4Var = (cl4) this.c;
                this.b = true;
                cl4Var.getClass();
                Object a = cl4.a(cl4Var, this);
                return a == r23Var ? r23Var : a;
        }
    }

    public /* synthetic */ ad3(int i, v13 v13Var) {
        super(i, v13Var);
    }
}
