// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class j7c extends yy5 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ l7c r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7c(l7c l7cVar, Context context, int i, vn6 vn6Var, long j, e eVar, long j2) {
        super(context, i, vn6Var, j, eVar, null);
        this.r2 = l7cVar;
        this.q2 = j2;
    }

    @Override // yy5
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && ve2.y(3, M0);
    }
}
