// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f4c extends nw5 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ h4c r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4c(h4c h4cVar, Context context, int i, gl6 gl6Var, long j, e eVar, long j2) {
        super(context, i, gl6Var, j, eVar, null);
        this.r2 = h4cVar;
        this.q2 = j2;
    }

    @Override // nw5
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && ae2.y(3, M0);
    }
}
