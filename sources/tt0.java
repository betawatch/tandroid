// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tt0 extends ab7 {
    public TL_iv.RichMessage v3;
    public final /* synthetic */ boolean w3;
    public final /* synthetic */ TLRPC.BotInlineResult x3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.w3 = z;
        this.x3 = botInlineResult;
    }

    @Override // ab7
    public final TL_iv.RichMessage E0() {
        if (!this.w3) {
            return super.E0();
        }
        TL_iv.RichMessage richMessage = this.v3;
        if (richMessage != null) {
            return richMessage;
        }
        TL_iv.RichMessage n = nbd.n(nbd.w(this.K1, this.x3));
        this.v3 = n;
        return n;
    }

    @Override // ab7
    public final boolean P3() {
        return false;
    }

    @Override // ab7
    public final boolean Q3() {
        return false;
    }
}
