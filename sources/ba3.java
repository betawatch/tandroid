// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ba3 extends hob implements rv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ba3(Object obj, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new ba3((va3) obj2, dz2Var, (byte) 0);
            default:
                return new ba3((p06) obj2, dz2Var, (byte) 1);
        }
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        switch (b) {
            case 0:
                return ((ba3) create((vp4) obj, (dz2) obj2)).invokeSuspend(mhcVar);
            default:
                return ((ba3) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        zz2 zz2Var = zz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    w6f.b(obj);
                    this.b = true;
                    if (((va3) obj2).e(this) == zz2Var) {
                        return zz2Var;
                    }
                } else {
                    if (!z) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w6f.b(obj);
                }
                return mhc.a;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    w6f.b(obj);
                    up4 data = ((p06) obj2).c.a.getData();
                    this.b = true;
                    obj = wve.b(data, this);
                    if (obj == zz2Var) {
                        return zz2Var;
                    }
                } else {
                    if (!z2) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w6f.b(obj);
                }
                ep7 ep7Var = (ep7) obj;
                return ep7Var != null ? ep7Var.a() : i54.a;
        }
    }
}
