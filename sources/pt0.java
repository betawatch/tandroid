// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pt0 extends fc7 {
    public TL_iv.RichMessage B3;
    public final /* synthetic */ boolean C3;
    public final /* synthetic */ TLRPC.BotInlineResult D3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.C3 = z;
        this.D3 = botInlineResult;
    }

    @Override // fc7
    public final TL_iv.RichMessage H0() {
        if (!this.C3) {
            return super.H0();
        }
        TL_iv.RichMessage richMessage = this.B3;
        if (richMessage != null) {
            return richMessage;
        }
        TL_iv.RichMessage n = zed.n(zed.w(this.K1, this.D3));
        this.B3 = n;
        return n;
    }

    @Override // fc7
    public final boolean X3() {
        return false;
    }

    @Override // fc7
    public final boolean Y3() {
        return false;
    }
}
