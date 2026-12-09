// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ga3 extends lob implements vv4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga3(xa3 xa3Var, gz2 gz2Var) {
        super(3, gz2Var);
        this.c = xa3Var;
    }

    @Override // vv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        whc whcVar = whc.a;
        switch (b) {
            case 0:
                return new ga3((xa3) this.c, (gz2) obj3).invokeSuspend(whcVar);
            default:
                ((Boolean) obj2).getClass();
                ga3 ga3Var = new ga3(3, (gz2) obj3);
                ga3Var.c = (wf4) obj;
                return ga3Var.invokeSuspend(whcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        c03 c03Var = c03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    f7f.b(obj);
                    xa3 xa3Var = (xa3) this.c;
                    this.b = true;
                    if (xa3Var.b(this) == c03Var) {
                        return c03Var;
                    }
                } else {
                    if (!z) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f7f.b(obj);
                }
                return whc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        f7f.b(obj);
                        return obj;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                wf4 wf4Var = (wf4) this.c;
                this.b = true;
                wf4Var.getClass();
                Object a = wf4.a(wf4Var, this);
                return a == c03Var ? c03Var : a;
        }
    }

    public /* synthetic */ ga3(int i, gz2 gz2Var) {
        super(i, gz2Var);
    }
}
