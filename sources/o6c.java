// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class o6c extends qx5 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ q6c r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6c(q6c q6cVar, Context context, int i, lm6 lm6Var, long j, e eVar, long j2) {
        super(context, i, lm6Var, j, eVar, null);
        this.r2 = q6cVar;
        this.q2 = j2;
    }

    @Override // qx5
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && ne2.y(3, M0);
    }
}
