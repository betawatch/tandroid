// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class a5c extends ix5 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ c5c r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5c(c5c c5cVar, Context context, int i, bm6 bm6Var, long j, e eVar, long j2) {
        super(context, i, bm6Var, j, eVar, null);
        this.r2 = c5cVar;
        this.q2 = j2;
    }

    @Override // ix5
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && oe2.y(3, M0);
    }
}
