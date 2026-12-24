// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hv0 extends fi7 {
    public TL_iv.RichMessage C3;
    public final /* synthetic */ boolean D3;
    public final /* synthetic */ TLRPC.BotInlineResult E3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.D3 = z;
        this.E3 = botInlineResult;
    }

    @Override // fi7
    public final TL_iv.RichMessage H0() {
        if (!this.D3) {
            return super.H0();
        }
        TL_iv.RichMessage richMessage = this.C3;
        if (richMessage != null) {
            return richMessage;
        }
        TL_iv.RichMessage n = ood.n(ood.w(this.K1, this.E3));
        this.C3 = n;
        return n;
    }

    @Override // fi7
    public final boolean Z3() {
        return false;
    }

    @Override // fi7
    public final boolean a4() {
        return false;
    }
}
