// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lta extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ nta c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lta(nta ntaVar, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.c = ntaVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        byte b = this.a;
        nta ntaVar = this.c;
        switch (b) {
            case 0:
                return new lta(ntaVar, o13Var, (byte) 0);
            default:
                return new lta(ntaVar, o13Var, (byte) 1);
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        j23 j23Var = (j23) obj;
        o13 o13Var = (o13) obj2;
        switch (b) {
        }
        return ((lta) create(j23Var, o13Var)).invokeSuspend(fceVar);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        nta ntaVar = this.c;
        k23 k23Var = k23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    c4h.b(obj);
                    bv4 data = ntaVar.b.getData();
                    final AtomicReference atomicReference = ntaVar.c;
                    cv4 cv4Var = new cv4() { // from class: kta
                        @Override // cv4
                        public final Object c(Object obj2, o13 o13Var) {
                            atomicReference.set((ara) obj2);
                            return fce.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof cv4) && (obj2 instanceof kta)) {
                                return new ja(atomicReference).equals(new ja(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.f(cv4Var, this) == k23Var) {
                        return k23Var;
                    }
                } else {
                    if (!z) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c4h.b(obj);
                }
                return fce.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        c4h.b(obj);
                        return obj;
                    }
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c4h.b(obj);
                bv4 data2 = ntaVar.b.getData();
                this.b = true;
                Object a = htg.a(data2, this);
                return a == k23Var ? k23Var : a;
        }
    }
}
