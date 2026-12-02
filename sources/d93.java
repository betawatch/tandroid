// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class d93 extends blb implements iu4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d93(u93 u93Var, dy2 dy2Var) {
        super(3, dy2Var);
        this.c = u93Var;
    }

    @Override // iu4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        lec lecVar = lec.a;
        switch (b) {
            case 0:
                return new d93((u93) this.c, (dy2) obj3).invokeSuspend(lecVar);
            default:
                ((Boolean) obj2).getClass();
                d93 d93Var = new d93(3, (dy2) obj3);
                d93Var.c = (ie4) obj;
                return d93Var.invokeSuspend(lecVar);
        }
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        zy2 zy2Var = zy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    m3f.b(obj);
                    u93 u93Var = (u93) this.c;
                    this.b = true;
                    if (u93Var.b(this) == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (!z) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    m3f.b(obj);
                }
                return lec.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        m3f.b(obj);
                        return obj;
                    }
                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m3f.b(obj);
                ie4 ie4Var = (ie4) this.c;
                this.b = true;
                ie4Var.getClass();
                Object a = ie4.a(ie4Var, this);
                return a == zy2Var ? zy2Var : a;
        }
    }

    public /* synthetic */ d93(int i, dy2 dy2Var) {
        super(i, dy2Var);
    }
}
