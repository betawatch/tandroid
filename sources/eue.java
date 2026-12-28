// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eue extends k06 {
    public final /* synthetic */ long t2;
    public final /* synthetic */ gue u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eue(gue gueVar, Context context, int i, xo6 xo6Var, long j, e eVar, long j2) {
        super(context, i, xo6Var, j, eVar, null);
        this.u2 = gueVar;
        this.t2 = j2;
    }

    @Override // k06
    public final boolean I0() {
        tub O0 = this.u2.b.getMessagesController().O0(Long.valueOf(this.t2));
        return O0 != null && pe2.y(3, O0);
    }
}
