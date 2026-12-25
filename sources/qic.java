// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qic extends h66 {
    public final /* synthetic */ long t2;
    public final /* synthetic */ sic u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qic(sic sicVar, Context context, int i, jv6 jv6Var, long j, e eVar, long j2) {
        super(context, i, jv6Var, j, eVar, null);
        this.u2 = sicVar;
        this.t2 = j2;
    }

    @Override // h66
    public final boolean I0() {
        TLRPC.Chat O0 = this.u2.b.getMessagesController().O0(Long.valueOf(this.t2));
        return O0 != null && fh2.y(3, O0);
    }
}
