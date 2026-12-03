// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class iha extends ulb implements bv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ kha c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iha(kha khaVar, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.c = khaVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        kha khaVar = this.c;
        switch (b) {
            case 0:
                return new iha(khaVar, xy2Var, (byte) 0);
            default:
                return new iha(khaVar, xy2Var, (byte) 1);
        }
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        sz2 sz2Var = (sz2) obj;
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
        }
        return ((iha) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        kha khaVar = this.c;
        tz2 tz2Var = tz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    j4f.b(obj);
                    gp4 data = khaVar.b.getData();
                    final AtomicReference atomicReference = khaVar.c;
                    hp4 hp4Var = new hp4() { // from class: hha
                        @Override // hp4
                        public final Object c(Object obj2, xy2 xy2Var) {
                            atomicReference.set((yea) obj2);
                            return gfc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof hp4) && (obj2 instanceof hha)) {
                                return new ga(atomicReference).equals(new ga(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.k(hp4Var, this) == tz2Var) {
                        return tz2Var;
                    }
                } else {
                    if (!z) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                return gfc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        j4f.b(obj);
                        return obj;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                gp4 data2 = khaVar.b.getData();
                this.b = true;
                Object a = qte.a(data2, this);
                return a == tz2Var ? tz2Var : a;
        }
    }
}
