// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e3e extends c66 {
    public final /* synthetic */ long t2;
    public final /* synthetic */ g3e u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3e(g3e g3eVar, Context context, int i, fv6 fv6Var, long j, e eVar, long j2) {
        super(context, i, fv6Var, j, eVar, null);
        this.u2 = g3eVar;
        this.t2 = j2;
    }

    @Override // c66
    public final boolean I0() {
        TLRPC.Chat O0 = this.u2.b.getMessagesController().O0(Long.valueOf(this.t2));
        return O0 != null && yg2.y(3, O0);
    }
}
