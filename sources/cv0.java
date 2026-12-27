// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cv0 extends hh7 {
    public j6c C3;
    public final /* synthetic */ boolean D3;
    public final /* synthetic */ TLRPC.BotInlineResult E3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.D3 = z;
        this.E3 = botInlineResult;
    }

    @Override // hh7
    public final j6c H0() {
        if (!this.D3) {
            return super.H0();
        }
        j6c j6cVar = this.C3;
        if (j6cVar != null) {
            return j6cVar;
        }
        j6c n = g6f.n(g6f.w(this.K1, this.E3));
        this.C3 = n;
        return n;
    }

    @Override // hh7
    public final boolean Z3() {
        return false;
    }

    @Override // hh7
    public final boolean a4() {
        return false;
    }
}
