// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pia extends hnb implements jv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ria c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pia(ria riaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = riaVar;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        ria riaVar = this.c;
        switch (b) {
            case 0:
                return new pia(riaVar, wy2Var, (byte) 0);
            default:
                return new pia(riaVar, wy2Var, (byte) 1);
        }
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((pia) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ria riaVar = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    e6f.b(obj);
                    op4 data = riaVar.b.getData();
                    final AtomicReference atomicReference = riaVar.c;
                    pp4 pp4Var = new pp4() { // from class: oia
                        @Override // pp4
                        public final Object c(Object obj2, wy2 wy2Var) {
                            atomicReference.set((fga) obj2);
                            return vgc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof pp4) && (obj2 instanceof oia)) {
                                return new ga(atomicReference).equals(new ga(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.k(pp4Var, this) == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6f.b(obj);
                }
                return vgc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e6f.b(obj);
                        return obj;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
                op4 data2 = riaVar.b.getData();
                this.b = true;
                Object a = gve.a(data2, this);
                return a == sz2Var ? sz2Var : a;
        }
    }
}
