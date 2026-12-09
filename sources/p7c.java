// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p7c extends az5 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ r7c r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7c(r7c r7cVar, Context context, int i, wn6 wn6Var, long j, e eVar, long j2) {
        super(context, i, wn6Var, j, eVar, null);
        this.r2 = r7cVar;
        this.q2 = j2;
    }

    @Override // az5
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && we2.y(3, M0);
    }
}
