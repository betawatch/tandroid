// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j9c extends wz5 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ l9c r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9c(l9c l9cVar, Context context, int i, to6 to6Var, long j, e eVar, long j2) {
        super(context, i, to6Var, j, eVar, null);
        this.r2 = l9cVar;
        this.q2 = j2;
    }

    @Override // wz5
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && bf2.y(3, M0);
    }
}
