// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r1e extends a66 {
    public final /* synthetic */ long t2;
    public final /* synthetic */ t1e u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1e(t1e t1eVar, Context context, int i, dv6 dv6Var, long j, e eVar, long j2) {
        super(context, i, dv6Var, j, eVar, null);
        this.u2 = t1eVar;
        this.t2 = j2;
    }

    @Override // a66
    public final boolean I0() {
        TLRPC.Chat O0 = this.u2.b.getMessagesController().O0(Long.valueOf(this.t2));
        return O0 != null && xg2.y(3, O0);
    }
}
