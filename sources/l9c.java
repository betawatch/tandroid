// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class l9c extends xz5 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ n9c r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9c(n9c n9cVar, Context context, int i, uo6 uo6Var, long j, e eVar, long j2) {
        super(context, i, uo6Var, j, eVar, null);
        this.r2 = n9cVar;
        this.q2 = j2;
    }

    @Override // xz5
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && bf2.y(3, M0);
    }
}
