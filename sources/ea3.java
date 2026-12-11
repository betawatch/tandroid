// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ea3 extends hob implements tv4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea3(va3 va3Var, dz2 dz2Var) {
        super(3, dz2Var);
        this.c = va3Var;
    }

    @Override // tv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        switch (b) {
            case 0:
                return new ea3((va3) this.c, (dz2) obj3).invokeSuspend(mhcVar);
            default:
                ((Boolean) obj2).getClass();
                ea3 ea3Var = new ea3(3, (dz2) obj3);
                ea3Var.c = (vf4) obj;
                return ea3Var.invokeSuspend(mhcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        zz2 zz2Var = zz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    w6f.b(obj);
                    va3 va3Var = (va3) this.c;
                    this.b = true;
                    if (va3Var.b(this) == zz2Var) {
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
                if (z2) {
                    if (z2) {
                        w6f.b(obj);
                        return obj;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w6f.b(obj);
                vf4 vf4Var = (vf4) this.c;
                this.b = true;
                vf4Var.getClass();
                Object a = vf4.a(vf4Var, this);
                return a == zz2Var ? zz2Var : a;
        }
    }

    public /* synthetic */ ea3(int i, dz2 dz2Var) {
        super(i, dz2Var);
    }
}
