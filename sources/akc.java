// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class akc extends k66 {
    public final /* synthetic */ long t2;
    public final /* synthetic */ ckc u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akc(ckc ckcVar, Context context, int i, mv6 mv6Var, long j, e eVar, long j2) {
        super(context, i, mv6Var, j, eVar, null);
        this.u2 = ckcVar;
        this.t2 = j2;
    }

    @Override // k66
    public final boolean I0() {
        TLRPC.Chat N0 = this.u2.b.getMessagesController().N0(Long.valueOf(this.t2));
        return N0 != null && hh2.y(3, N0);
    }
}
