// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cu0 extends xa7 {
    public ylc C3;
    public final /* synthetic */ boolean D3;
    public final /* synthetic */ frb E3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu0(int i, TLRPC.TL_message tL_message, boolean z, frb frbVar) {
        super(i, tL_message, true, true);
        this.D3 = z;
        this.E3 = frbVar;
    }

    @Override // xa7
    public final ylc H0() {
        if (!this.D3) {
            return super.H0();
        }
        ylc ylcVar = this.C3;
        if (ylcVar != null) {
            return ylcVar;
        }
        ylc n = fyf.n(fyf.w(this.K1, this.E3));
        this.C3 = n;
        return n;
    }

    @Override // xa7
    public final boolean a4() {
        return false;
    }

    @Override // xa7
    public final boolean b4() {
        return false;
    }
}
