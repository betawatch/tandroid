// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c9c extends uz5 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ e9c r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9c(e9c e9cVar, Context context, int i, ro6 ro6Var, long j, e eVar, long j2) {
        super(context, i, ro6Var, j, eVar, null);
        this.r2 = e9cVar;
        this.q2 = j2;
    }

    @Override // uz5
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && bf2.y(3, M0);
    }
}
