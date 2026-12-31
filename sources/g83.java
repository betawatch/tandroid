// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class g83 extends ajb implements vu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g83(Object obj, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new g83((a93) obj2, hx2Var, (byte) 0);
            default:
                return new g83((ty5) obj2, hx2Var, (byte) 1);
        }
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        switch (b) {
            case 0:
                return ((g83) create((uo4) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            default:
                return ((g83) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgfVar);
        }
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        dy2 dy2Var = dy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    x7i.b(obj);
                    this.b = true;
                    if (((a93) obj2).e(this) == dy2Var) {
                        return dy2Var;
                    }
                } else {
                    if (!z) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x7i.b(obj);
                }
                return fgf.a;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    x7i.b(obj);
                    to4 data = ((ty5) obj2).c.a.getData();
                    this.b = true;
                    obj = pxh.b(data, this);
                    if (obj == dy2Var) {
                        return dy2Var;
                    }
                } else {
                    if (!z2) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x7i.b(obj);
                }
                in7 in7Var = (in7) obj;
                return in7Var != null ? in7Var.a() : g44.a;
        }
    }
}
