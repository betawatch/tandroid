// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f34 {
    public final ArrayList a = new ArrayList();
    public final /* synthetic */ x34 b;

    public f34(x34 x34Var) {
        this.b = x34Var;
    }

    public final void a(String str, boolean z) {
        x34 x34Var = this.b;
        int i = x34Var.d1;
        String o = sw6.o("gif_search_", str, "_");
        if (z && x34Var.m0.containsKey(o)) {
            return;
        }
        String str2 = str;
        gj1 gj1Var = new gj1((Object) this, (Object) str2, z, (Object) o, (byte) 5);
        ArrayList arrayList = this.a;
        if (z) {
            arrayList.add(o);
            vi7.a0(i).N(o, gj1Var);
            return;
        }
        fg7 s1 = fg7.s1(i);
        TLObject c2 = s1.c2(s1.p3);
        if (c2 instanceof TLRPC.User) {
            arrayList.add(o);
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str2 == null) {
                str2 = "";
            }
            tL_messages_getInlineBotResults.query = str2;
            tL_messages_getInlineBotResults.bot = s1.q1((TLRPC.User) c2);
            tL_messages_getInlineBotResults.offset = "";
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, gj1Var, 2);
        }
    }
}
