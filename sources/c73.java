// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c73 extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c73(Object obj, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new c73((w73) obj2, iw2Var, (byte) 0);
            default:
                return new c73((qw5) obj2, iw2Var, (byte) 1);
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        switch (b) {
            case 0:
                return ((c73) create((an4) obj, (iw2) obj2)).invokeSuspend(egfVar);
            default:
                return ((c73) create((cx2) obj, (iw2) obj2)).invokeSuspend(egfVar);
        }
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        dx2 dx2Var = dx2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    d8i.b(obj);
                    this.b = true;
                    if (((w73) obj2).e(this) == dx2Var) {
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
                if (!z2) {
                    d8i.b(obj);
                    zm4 data = ((qw5) obj2).c.a.getData();
                    this.b = true;
                    obj = vxh.b(data, this);
                    if (obj == dx2Var) {
                        return dx2Var;
                    }
                } else {
                    if (!z2) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d8i.b(obj);
                }
                tk7 tk7Var = (tk7) obj;
                return tk7Var != null ? tk7Var.a() : n24.a;
        }
    }
}
