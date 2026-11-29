// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d2c extends gv5 {
    public final /* synthetic */ long u2;
    public final /* synthetic */ f2c v2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2c(f2c f2cVar, Context context, int i, zj6 zj6Var, long j, e eVar, long j2) {
        super(context, i, zj6Var, j, eVar, null);
        this.v2 = f2cVar;
        this.u2 = j2;
    }

    @Override // gv5
    public final boolean N0() {
        TLRPC.Chat N0 = this.v2.b.getMessagesController().N0(Long.valueOf(this.u2));
        return N0 != null && de2.y(3, N0);
    }
}
