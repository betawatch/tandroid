// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c93 extends yib implements kt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c93(Object obj, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new c93((w93) obj2, fy2Var, (byte) 0);
            default:
                return new c93((ww5) obj2, fy2Var, (byte) 1);
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        switch (b) {
            case 0:
                return ((c93) create((qn4) obj, (fy2) obj2)).invokeSuspend(iccVar);
            default:
                return ((c93) create((az2) obj, (fy2) obj2)).invokeSuspend(iccVar);
        }
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        bz2 bz2Var = bz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    w0f.b(obj);
                    this.b = true;
                    if (((w93) obj2).e(this) == bz2Var) {
                        return bz2Var;
                    }
                } else {
                    if (!z) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w0f.b(obj);
                }
                return icc.a;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    w0f.b(obj);
                    pn4 data = ((ww5) obj2).c.a.getData();
                    this.b = true;
                    obj = cqe.b(data, this);
                    if (obj == bz2Var) {
                        return bz2Var;
                    }
                } else {
                    if (!z2) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w0f.b(obj);
                }
                wl7 wl7Var = (wl7) obj;
                return wl7Var != null ? wl7Var.a() : d44.a;
        }
    }
}
