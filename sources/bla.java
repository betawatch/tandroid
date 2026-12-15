// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bla extends zpb implements gw4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ dla c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bla(dla dlaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = dlaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        dla dlaVar = this.c;
        switch (b) {
            case 0:
                return new bla(dlaVar, qz2Var, (byte) 0);
            default:
                return new bla(dlaVar, qz2Var, (byte) 1);
        }
    }

    @Override // gw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((bla) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        dla dlaVar = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    a9f.b(obj);
                    jq4 data = dlaVar.b.getData();
                    final AtomicReference atomicReference = dlaVar.c;
                    kq4 kq4Var = new kq4() { // from class: ala
                        @Override // kq4
                        public final Object c(Object obj2, qz2 qz2Var) {
                            atomicReference.set((qia) obj2);
                            return mjc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof kq4) && (obj2 instanceof ala)) {
                                return new ja(atomicReference).equals(new ja(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.g(kq4Var, this) == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a9f.b(obj);
                }
                return mjc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        a9f.b(obj);
                        return obj;
                    }
                    prb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a9f.b(obj);
                jq4 data2 = dlaVar.b.getData();
                this.b = true;
                Object a = eye.a(data2, this);
                return a == m03Var ? m03Var : a;
        }
    }
}
