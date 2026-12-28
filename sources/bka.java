// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bka extends dob implements kx4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ dka c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bka(dka dkaVar, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = dkaVar;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        dka dkaVar = this.c;
        switch (b) {
            case 0:
                return new bka(dkaVar, uy2Var, (byte) 0);
            default:
                return new bka(dkaVar, uy2Var, (byte) 1);
        }
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        pz2 pz2Var = (pz2) obj;
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
        }
        return ((bka) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        dka dkaVar = this.c;
        qz2 qz2Var = qz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    gwh.b(obj);
                    er4 data = dkaVar.b.getData();
                    final AtomicReference atomicReference = dkaVar.c;
                    fr4 fr4Var = new fr4() { // from class: aka
                        @Override // fr4
                        public final Object c(Object obj2, uy2 uy2Var) {
                            atomicReference.set((rha) obj2);
                            return j4f.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof fr4) && (obj2 instanceof aka)) {
                                return new ha(atomicReference).equals(new ha(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.f(fr4Var, this) == qz2Var) {
                        return qz2Var;
                    }
                } else {
                    if (!z) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gwh.b(obj);
                }
                return j4f.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        gwh.b(obj);
                        return obj;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gwh.b(obj);
                er4 data2 = dkaVar.b.getData();
                this.b = true;
                Object a = slh.a(data2, this);
                return a == qz2Var ? qz2Var : a;
        }
    }
}
