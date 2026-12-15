// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tt0 extends bb7 {
    public TL_iv.RichMessage v3;
    public final /* synthetic */ boolean w3;
    public final /* synthetic */ TLRPC.BotInlineResult x3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.w3 = z;
        this.x3 = botInlineResult;
    }

    @Override // bb7
    public final TL_iv.RichMessage E0() {
        if (!this.w3) {
            return super.E0();
        }
        TL_iv.RichMessage richMessage = this.v3;
        if (richMessage != null) {
            return richMessage;
        }
        TL_iv.RichMessage n = pbd.n(pbd.w(this.K1, this.x3));
        this.v3 = n;
        return n;
    }

    @Override // bb7
    public final boolean P3() {
        return false;
    }

    @Override // bb7
    public final boolean Q3() {
        return false;
    }
}
