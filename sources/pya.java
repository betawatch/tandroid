// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pya extends tva {
    public final /* synthetic */ e T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pya(Context context, String str, String str2, f6c f6cVar, e eVar) {
        super(context, null, str, false, str2, false, f6cVar);
        this.T2 = eVar;
    }

    @Override // tva
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        cm.g3(new e59(this.T2, cu6Var, i, (byte) 12), 100L);
    }
}
