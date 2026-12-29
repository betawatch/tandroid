// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cu0 extends dc7 {
    public qoc D3;
    public final /* synthetic */ boolean E3;
    public final /* synthetic */ ntb F3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu0(int i, TLRPC.TL_message tL_message, boolean z, ntb ntbVar) {
        super(i, tL_message, true, true);
        this.E3 = z;
        this.F3 = ntbVar;
    }

    @Override // dc7
    public final qoc H0() {
        if (!this.E3) {
            return super.H0();
        }
        qoc qocVar = this.D3;
        if (qocVar != null) {
            return qocVar;
        }
        qoc n = z1g.n(z1g.w(this.K1, this.F3));
        this.D3 = n;
        return n;
    }

    @Override // dc7
    public final boolean b4() {
        return false;
    }

    @Override // dc7
    public final boolean c4() {
        return false;
    }
}
