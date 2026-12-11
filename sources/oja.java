// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class oja extends hob implements rv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ qja c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oja(qja qjaVar, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.c = qjaVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        qja qjaVar = this.c;
        switch (b) {
            case 0:
                return new oja(qjaVar, dz2Var, (byte) 0);
            default:
                return new oja(qjaVar, dz2Var, (byte) 1);
        }
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        yz2 yz2Var = (yz2) obj;
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
        }
        return ((oja) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        qja qjaVar = this.c;
        zz2 zz2Var = zz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    w6f.b(obj);
                    up4 data = qjaVar.b.getData();
                    final AtomicReference atomicReference = qjaVar.c;
                    vp4 vp4Var = new vp4() { // from class: nja
                        @Override // vp4
                        public final Object c(Object obj2, dz2 dz2Var) {
                            atomicReference.set((dha) obj2);
                            return mhc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof vp4) && (obj2 instanceof nja)) {
                                return new ia(atomicReference).equals(new ia(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.i(vp4Var, this) == zz2Var) {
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
                up4 data2 = qjaVar.b.getData();
                this.b = true;
                Object a = wve.a(data2, this);
                return a == zz2Var ? zz2Var : a;
        }
    }
}
