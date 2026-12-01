// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class tga extends blb implements gu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ vga c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tga(vga vgaVar, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = vgaVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        vga vgaVar = this.c;
        switch (b) {
            case 0:
                return new tga(vgaVar, dy2Var, (byte) 0);
            default:
                return new tga(vgaVar, dy2Var, (byte) 1);
        }
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
        }
        return ((tga) create(yy2Var, dy2Var)).invokeSuspend(lecVar);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        vga vgaVar = this.c;
        zy2 zy2Var = zy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    m3f.b(obj);
                    lo4 data = vgaVar.b.getData();
                    final AtomicReference atomicReference = vgaVar.c;
                    mo4 mo4Var = new mo4() { // from class: sga
                        @Override // mo4
                        public final Object c(Object obj2, dy2 dy2Var) {
                            atomicReference.set((jea) obj2);
                            return lec.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof mo4) && (obj2 instanceof sga)) {
                                return new fa(atomicReference).equals(new fa(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return ((((((((((AtomicReference.class.hashCode() + ((atomicReference != null ? r1.hashCode() : 0) * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.k(mo4Var, this) == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (!z) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    m3f.b(obj);
                }
                return lec.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        m3f.b(obj);
                        return obj;
                    }
                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m3f.b(obj);
                lo4 data2 = vgaVar.b.getData();
                this.b = true;
                Object a = sse.a(data2, this);
                return a == zy2Var ? zy2Var : a;
        }
    }
}
