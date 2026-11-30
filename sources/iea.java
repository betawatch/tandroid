// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class iea extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ kea c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iea(kea keaVar, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = keaVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        kea keaVar = this.c;
        switch (b) {
            case 0:
                return new iea(keaVar, ix2Var, (byte) 0);
            default:
                return new iea(keaVar, ix2Var, (byte) 1);
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        dy2 dy2Var = (dy2) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
        }
        return ((iea) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        kea keaVar = this.c;
        ey2 ey2Var = ey2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    k0f.b(obj);
                    jn4 data = keaVar.b.getData();
                    final AtomicReference atomicReference = keaVar.c;
                    kn4 kn4Var = new kn4() { // from class: hea
                        @Override // kn4
                        public final Object c(Object obj2, ix2 ix2Var) {
                            atomicReference.set((yba) obj2);
                            return xbc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof kn4) && (obj2 instanceof hea)) {
                                return new fa(atomicReference).equals(new fa(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.k(kn4Var, this) == ey2Var) {
                        return ey2Var;
                    }
                } else {
                    if (!z) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k0f.b(obj);
                }
                return xbc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        k0f.b(obj);
                        return obj;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
                jn4 data2 = keaVar.b.getData();
                this.b = true;
                Object a = npe.a(data2, this);
                return a == ey2Var ? ey2Var : a;
        }
    }
}
