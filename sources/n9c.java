// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n9c extends zz5 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ p9c r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9c(p9c p9cVar, Context context, int i, wo6 wo6Var, long j, e eVar, long j2) {
        super(context, i, wo6Var, j, eVar, null);
        this.r2 = p9cVar;
        this.q2 = j2;
    }

    @Override // zz5
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && bf2.y(3, M0);
    }
}
