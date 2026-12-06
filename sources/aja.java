// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class aja extends pnb implements ov4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ cja c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aja(cja cjaVar, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = cjaVar;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        cja cjaVar = this.c;
        switch (b) {
            case 0:
                return new aja(cjaVar, bz2Var, (byte) 0);
            default:
                return new aja(cjaVar, bz2Var, (byte) 1);
        }
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        wz2 wz2Var = (wz2) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
        }
        return ((aja) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        cja cjaVar = this.c;
        xz2 xz2Var = xz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    i6f.b(obj);
                    qp4 data = cjaVar.b.getData();
                    final AtomicReference atomicReference = cjaVar.c;
                    rp4 rp4Var = new rp4() { // from class: zia
                        @Override // rp4
                        public final Object c(Object obj2, bz2 bz2Var) {
                            atomicReference.set((qga) obj2);
                            return chc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof rp4) && (obj2 instanceof zia)) {
                                return new ia(atomicReference).equals(new ia(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.j(rp4Var, this) == xz2Var) {
                        return xz2Var;
                    }
                } else {
                    if (!z) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i6f.b(obj);
                }
                return chc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        i6f.b(obj);
                        return obj;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                qp4 data2 = cjaVar.b.getData();
                this.b = true;
                Object a = lve.a(data2, this);
                return a == xz2Var ? xz2Var : a;
        }
    }
}
