// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gv0 extends qh7 {
    public TL_iv.RichMessage C3;
    public final /* synthetic */ boolean D3;
    public final /* synthetic */ TLRPC.BotInlineResult E3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.D3 = z;
        this.E3 = botInlineResult;
    }

    @Override // qh7
    public final TL_iv.RichMessage H0() {
        if (!this.D3) {
            return super.H0();
        }
        TL_iv.RichMessage richMessage = this.C3;
        if (richMessage != null) {
            return richMessage;
        }
        TL_iv.RichMessage n = gnd.n(gnd.w(this.K1, this.E3));
        this.C3 = n;
        return n;
    }

    @Override // qh7
    public final boolean Z3() {
        return false;
    }

    @Override // qh7
    public final boolean a4() {
        return false;
    }
}
