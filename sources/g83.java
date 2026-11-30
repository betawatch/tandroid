// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class g83 extends vjb implements kt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g83(Object obj, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new g83((a93) obj2, kx2Var, (byte) 0);
            default:
                return new g83((ex5) obj2, kx2Var, (byte) 1);
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        switch (b) {
            case 0:
                return ((g83) create((pn4) obj, (kx2) obj2)).invokeSuspend(edcVar);
            default:
                return ((g83) create((fy2) obj, (kx2) obj2)).invokeSuspend(edcVar);
        }
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        gy2 gy2Var = gy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    e2f.b(obj);
                    this.b = true;
                    if (((a93) obj2).e(this) == gy2Var) {
                        return gy2Var;
                    }
                } else {
                    if (!z) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e2f.b(obj);
                }
                return edc.a;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    e2f.b(obj);
                    on4 data = ((ex5) obj2).c.a.getData();
                    this.b = true;
                    obj = ore.b(data, this);
                    if (obj == gy2Var) {
                        return gy2Var;
                    }
                } else {
                    if (!z2) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e2f.b(obj);
                }
                dm7 dm7Var = (dm7) obj;
                return dm7Var != null ? dm7Var.a() : k34.a;
        }
    }
}
