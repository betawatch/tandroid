// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cd3 extends i0c implements s15 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd3(td3 td3Var, x13 x13Var) {
        super(3, x13Var);
        this.c = td3Var;
    }

    @Override // s15
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        switch (b) {
            case 0:
                return new cd3((td3) this.c, (x13) obj3).invokeSuspend(nucVar);
            default:
                ((Boolean) obj2).getClass();
                cd3 cd3Var = new cd3(3, (x13) obj3);
                cd3Var.c = (el4) obj;
                return cd3Var.invokeSuspend(nucVar);
        }
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        t23 t23Var = t23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    jmf.b(obj);
                    td3 td3Var = (td3) this.c;
                    this.b = true;
                    if (td3Var.b(this) == t23Var) {
                        return t23Var;
                    }
                } else {
                    if (!z) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jmf.b(obj);
                }
                return nuc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        jmf.b(obj);
                        return obj;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                el4 el4Var = (el4) this.c;
                this.b = true;
                el4Var.getClass();
                Object a = el4.a(el4Var, this);
                return a == t23Var ? t23Var : a;
        }
    }

    public /* synthetic */ cd3(int i, x13 x13Var) {
        super(i, x13Var);
    }
}
