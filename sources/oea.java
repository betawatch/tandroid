// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class oea extends yib implements kt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ qea c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oea(qea qeaVar, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = qeaVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        qea qeaVar = this.c;
        switch (b) {
            case 0:
                return new oea(qeaVar, fy2Var, (byte) 0);
            default:
                return new oea(qeaVar, fy2Var, (byte) 1);
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        az2 az2Var = (az2) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
        }
        return ((oea) create(az2Var, fy2Var)).invokeSuspend(iccVar);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        qea qeaVar = this.c;
        bz2 bz2Var = bz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    w0f.b(obj);
                    pn4 data = qeaVar.b.getData();
                    final AtomicReference atomicReference = qeaVar.c;
                    qn4 qn4Var = new qn4() { // from class: nea
                        @Override // qn4
                        public final Object c(Object obj2, fy2 fy2Var) {
                            atomicReference.set((eca) obj2);
                            return icc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof qn4) && (obj2 instanceof nea)) {
                                return new ga(atomicReference).equals(new ga(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.j(qn4Var, this) == bz2Var) {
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
                if (z2) {
                    if (z2) {
                        w0f.b(obj);
                        return obj;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
                pn4 data2 = qeaVar.b.getData();
                this.b = true;
                Object a = cqe.a(data2, this);
                return a == bz2Var ? bz2Var : a;
        }
    }
}
