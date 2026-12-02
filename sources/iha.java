// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class iha extends ulb implements av4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ kha c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iha(kha khaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = khaVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        kha khaVar = this.c;
        switch (b) {
            case 0:
                return new iha(khaVar, wy2Var, (byte) 0);
            default:
                return new iha(khaVar, wy2Var, (byte) 1);
        }
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((iha) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        kha khaVar = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    k4f.b(obj);
                    fp4 data = khaVar.b.getData();
                    final AtomicReference atomicReference = khaVar.c;
                    gp4 gp4Var = new gp4() { // from class: hha
                        @Override // gp4
                        public final Object c(Object obj2, wy2 wy2Var) {
                            atomicReference.set((yea) obj2);
                            return gfc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof gp4) && (obj2 instanceof hha)) {
                                return new ga(atomicReference).equals(new ga(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.k(gp4Var, this) == sz2Var) {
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
                if (z2) {
                    if (z2) {
                        k4f.b(obj);
                        return obj;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k4f.b(obj);
                fp4 data2 = khaVar.b.getData();
                this.b = true;
                Object a = rte.a(data2, this);
                return a == sz2Var ? sz2Var : a;
        }
    }
}
