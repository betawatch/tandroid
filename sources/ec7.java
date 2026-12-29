// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ec7 extends dc7 {
    public final /* synthetic */ byte D3;
    public final /* synthetic */ hc7 E3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ec7(hc7 hc7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.E3 = hc7Var;
        this.D3 = i2;
    }

    @Override // dc7
    public final boolean D5() {
        if (this.E3.k) {
            return false;
        }
        return super.D5();
    }

    @Override // dc7
    public final void o0(k2d k2dVar) {
        super.o0(k2dVar);
        if (this.D3 == 2) {
            this.E3.b(this);
        }
    }
}
