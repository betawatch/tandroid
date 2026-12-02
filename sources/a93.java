// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class a93 extends blb implements gu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a93(Object obj, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new a93((u93) obj2, dy2Var, (byte) 0);
            default:
                return new a93((cy5) obj2, dy2Var, (byte) 1);
        }
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        switch (b) {
            case 0:
                return ((a93) create((mo4) obj, (dy2) obj2)).invokeSuspend(lecVar);
            default:
                return ((a93) create((yy2) obj, (dy2) obj2)).invokeSuspend(lecVar);
        }
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        zy2 zy2Var = zy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    m3f.b(obj);
                    this.b = true;
                    if (((u93) obj2).e(this) == zy2Var) {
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
                if (!z2) {
                    m3f.b(obj);
                    lo4 data = ((cy5) obj2).c.a.getData();
                    this.b = true;
                    obj = sse.b(data, this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (!z2) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    m3f.b(obj);
                }
                dn7 dn7Var = (dn7) obj;
                return dn7Var != null ? dn7Var.a() : g44.a;
        }
    }
}
