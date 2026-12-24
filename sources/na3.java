// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class na3 extends lsb implements qw4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na3(eb3 eb3Var, nz2 nz2Var) {
        super(3, nz2Var);
        this.c = eb3Var;
    }

    @Override // qw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        emc emcVar = emc.a;
        switch (b) {
            case 0:
                return new na3((eb3) this.c, (nz2) obj3).invokeSuspend(emcVar);
            default:
                ((Boolean) obj2).getClass();
                na3 na3Var = new na3(3, (nz2) obj3);
                na3Var.c = (jg4) obj;
                return na3Var.invokeSuspend(emcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        j03 j03Var = j03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    jcf.b(obj);
                    eb3 eb3Var = (eb3) this.c;
                    this.b = true;
                    if (eb3Var.b(this) == j03Var) {
                        return j03Var;
                    }
                } else {
                    if (!z) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jcf.b(obj);
                }
                return emc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        jcf.b(obj);
                        return obj;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jcf.b(obj);
                jg4 jg4Var = (jg4) this.c;
                this.b = true;
                jg4Var.getClass();
                Object a = jg4.a(jg4Var, this);
                return a == j03Var ? j03Var : a;
        }
    }

    public /* synthetic */ na3(int i, nz2 nz2Var) {
        super(i, nz2Var);
    }
}
