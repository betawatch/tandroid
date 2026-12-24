// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ccc extends k06 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ ecc r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ccc(ecc eccVar, Context context, int i, kp6 kp6Var, long j, e eVar, long j2) {
        super(context, i, kp6Var, j, eVar, null);
        this.r2 = eccVar;
        this.q2 = j2;
    }

    @Override // k06
    public final boolean I0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && bf2.y(3, M0);
    }
}
