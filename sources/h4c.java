// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class h4c extends mw5 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ j4c r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4c(j4c j4cVar, Context context, int i, fl6 fl6Var, long j, e eVar, long j2) {
        super(context, i, fl6Var, j, eVar, null);
        this.r2 = j4cVar;
        this.q2 = j2;
    }

    @Override // mw5
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && ae2.y(3, M0);
    }
}
