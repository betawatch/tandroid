// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s1c extends lu5 {
    public final /* synthetic */ long u2;
    public final /* synthetic */ u1c v2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1c(u1c u1cVar, Context context, int i, ej6 ej6Var, long j, e eVar, long j2) {
        super(context, i, ej6Var, j, eVar, null);
        this.v2 = u1cVar;
        this.u2 = j2;
    }

    @Override // lu5
    public final boolean N0() {
        TLRPC.Chat M0 = this.v2.b.getMessagesController().M0(Long.valueOf(this.u2));
        return M0 != null && fd2.y(3, M0);
    }
}
