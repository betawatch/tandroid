// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class u93 extends ulb implements bv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u93(Object obj, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new u93((oa3) obj2, xy2Var, (byte) 0);
            default:
                return new u93((yy5) obj2, xy2Var, (byte) 1);
        }
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((u93) create((hp4) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            default:
                return ((u93) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfcVar);
        }
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        tz2 tz2Var = tz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    j4f.b(obj);
                    this.b = true;
                    if (((oa3) obj2).e(this) == tz2Var) {
                        return tz2Var;
                    }
                } else {
                    if (!z) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                return gfc.a;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    j4f.b(obj);
                    gp4 data = ((yy5) obj2).c.a.getData();
                    this.b = true;
                    obj = qte.b(data, this);
                    if (obj == tz2Var) {
                        return tz2Var;
                    }
                } else {
                    if (!z2) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                tn7 tn7Var = (tn7) obj;
                return tn7Var != null ? tn7Var.a() : c54.a;
        }
    }
}
