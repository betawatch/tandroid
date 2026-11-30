// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class j83 extends vjb implements mt4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j83(a93 a93Var, kx2 kx2Var) {
        super(3, kx2Var);
        this.c = a93Var;
    }

    @Override // mt4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        edc edcVar = edc.a;
        switch (b) {
            case 0:
                return new j83((a93) this.c, (kx2) obj3).invokeSuspend(edcVar);
            default:
                ((Boolean) obj2).getClass();
                j83 j83Var = new j83(3, (kx2) obj3);
                j83Var.c = (nd4) obj;
                return j83Var.invokeSuspend(edcVar);
        }
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gy2 gy2Var = gy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    e2f.b(obj);
                    a93 a93Var = (a93) this.c;
                    this.b = true;
                    if (a93Var.b(this) == gy2Var) {
                        return gy2Var;
                    }
                } else {
                    if (!z) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e2f.b(obj);
                }
                return edc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e2f.b(obj);
                        return obj;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                nd4 nd4Var = (nd4) this.c;
                this.b = true;
                nd4Var.getClass();
                Object a = nd4.a(nd4Var, this);
                return a == gy2Var ? gy2Var : a;
        }
    }

    public /* synthetic */ j83(int i, kx2 kx2Var) {
        super(i, kx2Var);
    }
}
