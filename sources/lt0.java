// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lt0 extends s67 {
    public TL_iv.RichMessage u3;
    public final /* synthetic */ boolean v3;
    public final /* synthetic */ TLRPC.BotInlineResult w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.v3 = z;
        this.w3 = botInlineResult;
    }

    @Override // s67
    public final TL_iv.RichMessage E0() {
        if (!this.v3) {
            return super.E0();
        }
        TL_iv.RichMessage richMessage = this.u3;
        if (richMessage != null) {
            return richMessage;
        }
        TL_iv.RichMessage n = r3d.n(r3d.w(this.K1, this.w3));
        this.u3 = n;
        return n;
    }

    @Override // s67
    public final boolean N3() {
        return false;
    }

    @Override // s67
    public final boolean O3() {
        return false;
    }
}
