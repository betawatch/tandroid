// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hha extends tlb implements zu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ jha c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hha(jha jhaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = jhaVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        jha jhaVar = this.c;
        switch (b) {
            case 0:
                return new hha(jhaVar, wy2Var, (byte) 0);
            default:
                return new hha(jhaVar, wy2Var, (byte) 1);
        }
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((hha) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        jha jhaVar = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    j4f.b(obj);
                    ep4 data = jhaVar.b.getData();
                    final AtomicReference atomicReference = jhaVar.c;
                    fp4 fp4Var = new fp4() { // from class: gha
                        @Override // fp4
                        public final Object c(Object obj2, wy2 wy2Var) {
                            atomicReference.set((xea) obj2);
                            return ffc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof fp4) && (obj2 instanceof gha)) {
                                return new ga(atomicReference).equals(new ga(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.k(fp4Var, this) == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                return ffc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        j4f.b(obj);
                        return obj;
                    }
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                ep4 data2 = jhaVar.b.getData();
                this.b = true;
                Object a = qte.a(data2, this);
                return a == sz2Var ? sz2Var : a;
        }
    }
}
