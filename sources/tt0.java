// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tt0 extends db7 {
    public TL_iv.RichMessage v3;
    public final /* synthetic */ boolean w3;
    public final /* synthetic */ TLRPC.BotInlineResult x3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.w3 = z;
        this.x3 = botInlineResult;
    }

    @Override // db7
    public final TL_iv.RichMessage E0() {
        if (!this.w3) {
            return super.E0();
        }
        TL_iv.RichMessage richMessage = this.v3;
        if (richMessage != null) {
            return richMessage;
        }
        TL_iv.RichMessage n = rbd.n(rbd.w(this.K1, this.x3));
        this.v3 = n;
        return n;
    }

    @Override // db7
    public final boolean P3() {
        return false;
    }

    @Override // db7
    public final boolean Q3() {
        return false;
    }
}
