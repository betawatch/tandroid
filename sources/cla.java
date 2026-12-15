// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cla extends dqb implements hw4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ela c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cla(ela elaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = elaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        ela elaVar = this.c;
        switch (b) {
            case 0:
                return new cla(elaVar, qz2Var, (byte) 0);
            default:
                return new cla(elaVar, qz2Var, (byte) 1);
        }
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((cla) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ela elaVar = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    c9f.b(obj);
                    kq4 data = elaVar.b.getData();
                    final AtomicReference atomicReference = elaVar.c;
                    lq4 lq4Var = new lq4() { // from class: bla
                        @Override // lq4
                        public final Object c(Object obj2, qz2 qz2Var) {
                            atomicReference.set((ria) obj2);
                            return ojc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof lq4) && (obj2 instanceof bla)) {
                                return new ja(atomicReference).equals(new ja(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.g(lq4Var, this) == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c9f.b(obj);
                }
                return ojc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        c9f.b(obj);
                        return obj;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c9f.b(obj);
                kq4 data2 = elaVar.b.getData();
                this.b = true;
                Object a = gye.a(data2, this);
                return a == m03Var ? m03Var : a;
        }
    }
}
