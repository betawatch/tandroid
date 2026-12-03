// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class a5c extends hx5 {
    public final /* synthetic */ long q2;
    public final /* synthetic */ c5c r2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5c(c5c c5cVar, Context context, int i, am6 am6Var, long j, e eVar, long j2) {
        super(context, i, am6Var, j, eVar, null);
        this.r2 = c5cVar;
        this.q2 = j2;
    }

    @Override // hx5
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        return M0 != null && ne2.y(3, M0);
    }
}
