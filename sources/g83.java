// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class g83 extends oib implements ht4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g83(x83 x83Var, ix2 ix2Var) {
        super(3, ix2Var);
        this.c = x83Var;
    }

    @Override // ht4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        switch (b) {
            case 0:
                return new g83((x83) this.c, (ix2) obj3).invokeSuspend(xbcVar);
            default:
                ((Boolean) obj2).getClass();
                g83 g83Var = new g83(3, (ix2) obj3);
                g83Var.c = (hd4) obj;
                return g83Var.invokeSuspend(xbcVar);
        }
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ey2 ey2Var = ey2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    k0f.b(obj);
                    x83 x83Var = (x83) this.c;
                    this.b = true;
                    if (x83Var.b(this) == ey2Var) {
                        return ey2Var;
                    }
                } else {
                    if (!z) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k0f.b(obj);
                }
                return xbc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        k0f.b(obj);
                        return obj;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
                hd4 hd4Var = (hd4) this.c;
                this.b = true;
                hd4Var.getClass();
                Object a = hd4.a(hd4Var, this);
                return a == ey2Var ? ey2Var : a;
        }
    }

    public /* synthetic */ g83(int i, ix2 ix2Var) {
        super(i, ix2Var);
    }
}
