// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class t93 extends ulb implements av4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t93(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new t93((na3) obj2, wy2Var, (byte) 0);
            default:
                return new t93((xy5) obj2, wy2Var, (byte) 1);
        }
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((t93) create((gp4) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            default:
                return ((t93) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfcVar);
        }
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    k4f.b(obj);
                    this.b = true;
                    if (((na3) obj2).e(this) == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k4f.b(obj);
                }
                return gfc.a;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    k4f.b(obj);
                    fp4 data = ((xy5) obj2).c.a.getData();
                    this.b = true;
                    obj = rte.b(data, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z2) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k4f.b(obj);
                }
                tn7 tn7Var = (tn7) obj;
                return tn7Var != null ? tn7Var.a() : b54.a;
        }
    }
}
