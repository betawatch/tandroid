// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hu0 extends ug7 {
    public final /* synthetic */ TLRPC.BotInlineResult A3;
    public TL_iv.RichMessage y3;
    public final /* synthetic */ boolean z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.z3 = z;
        this.A3 = botInlineResult;
    }

    @Override // ug7
    public final TL_iv.RichMessage E0() {
        if (!this.z3) {
            return super.E0();
        }
        TL_iv.RichMessage richMessage = this.y3;
        if (richMessage != null) {
            return richMessage;
        }
        TL_iv.RichMessage n = amd.n(amd.w(this.K1, this.A3));
        this.y3 = n;
        return n;
    }

    @Override // ug7
    public final boolean S3() {
        return false;
    }

    @Override // ug7
    public final boolean T3() {
        return false;
    }
}
