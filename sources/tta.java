// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class tta extends bzb implements o15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ vta c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tta(vta vtaVar, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = vtaVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        vta vtaVar = this.c;
        switch (b) {
            case 0:
                return new tta(vtaVar, v13Var, (byte) 0);
            default:
                return new tta(vtaVar, v13Var, (byte) 1);
        }
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        q23 q23Var = (q23) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
        }
        return ((tta) create(q23Var, v13Var)).invokeSuspend(etcVar);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        vta vtaVar = this.c;
        r23 r23Var = r23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    blf.b(obj);
                    gv4 data = vtaVar.b.getData();
                    final AtomicReference atomicReference = vtaVar.c;
                    hv4 hv4Var = new hv4() { // from class: sta
                        @Override // hv4
                        public final Object c(Object obj2, v13 v13Var) {
                            atomicReference.set((hra) obj2);
                            return etc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof hv4) && (obj2 instanceof sta)) {
                                return new ja(atomicReference).equals(new ja(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.e(hv4Var, this) == r23Var) {
                        return r23Var;
                    }
                } else {
                    if (!z) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    blf.b(obj);
                }
                return etc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        blf.b(obj);
                        return obj;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
                gv4 data2 = vtaVar.b.getData();
                this.b = true;
                Object a = gaf.a(data2, this);
                return a == r23Var ? r23Var : a;
        }
    }
}
