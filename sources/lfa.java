// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lfa extends ajb implements vu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ nfa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lfa(nfa nfaVar, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = nfaVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        nfa nfaVar = this.c;
        switch (b) {
            case 0:
                return new lfa(nfaVar, hx2Var, (byte) 0);
            default:
                return new lfa(nfaVar, hx2Var, (byte) 1);
        }
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        cy2 cy2Var = (cy2) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
        }
        return ((lfa) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        nfa nfaVar = this.c;
        dy2 dy2Var = dy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    x7i.b(obj);
                    to4 data = nfaVar.b.getData();
                    final AtomicReference atomicReference = nfaVar.c;
                    uo4 uo4Var = new uo4() { // from class: kfa
                        @Override // uo4
                        public final Object c(Object obj2, hx2 hx2Var) {
                            atomicReference.set((dda) obj2);
                            return fgf.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof uo4) && (obj2 instanceof kfa)) {
                                return new ja(atomicReference).equals(new ja(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.o(uo4Var, this) == dy2Var) {
                        return dy2Var;
                    }
                } else {
                    if (!z) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x7i.b(obj);
                }
                return fgf.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        x7i.b(obj);
                        return obj;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x7i.b(obj);
                to4 data2 = nfaVar.b.getData();
                this.b = true;
                Object a = pxh.a(data2, this);
                return a == dy2Var ? dy2Var : a;
        }
    }
}
