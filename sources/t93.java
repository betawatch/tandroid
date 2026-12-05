// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class t93 extends hnb implements jv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t93(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new t93((na3) obj2, wy2Var, (byte) 0);
            default:
                return new t93((iz5) obj2, wy2Var, (byte) 1);
        }
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        switch (b) {
            case 0:
                return ((t93) create((pp4) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            default:
                return ((t93) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgcVar);
        }
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    e6f.b(obj);
                    this.b = true;
                    if (((na3) obj2).e(this) == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6f.b(obj);
                }
                return vgc.a;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    e6f.b(obj);
                    op4 data = ((iz5) obj2).c.a.getData();
                    this.b = true;
                    obj = gve.b(data, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z2) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6f.b(obj);
                }
                eo7 eo7Var = (eo7) obj;
                return eo7Var != null ? eo7Var.a() : c54.a;
        }
    }
}
