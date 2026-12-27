// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cv0 extends vh7 {
    public r7c C3;
    public final /* synthetic */ boolean D3;
    public final /* synthetic */ TLRPC.BotInlineResult E3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.D3 = z;
        this.E3 = botInlineResult;
    }

    @Override // vh7
    public final r7c H0() {
        if (!this.D3) {
            return super.H0();
        }
        r7c r7cVar = this.C3;
        if (r7cVar != null) {
            return r7cVar;
        }
        r7c n = v7f.n(v7f.w(this.K1, this.E3));
        this.C3 = n;
        return n;
    }

    @Override // vh7
    public final boolean Z3() {
        return false;
    }

    @Override // vh7
    public final boolean a4() {
        return false;
    }
}
