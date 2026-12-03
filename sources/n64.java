// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class n64 {
    public final ArrayList a = new ArrayList();
    public final zl6 b = new zl6();
    public final zl6 c = new zl6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, s87 s87Var) {
        long B0 = s87.B0(tL_message);
        this.a.add(ephemeralMessage);
        zl6 zl6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) zl6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            zl6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        zl6 zl6Var2 = this.c;
        ArrayList arrayList = (ArrayList) zl6Var2.f(B0);
        if (arrayList == null) {
            arrayList = ig4.s(zl6Var2, B0);
        }
        arrayList.add(s87Var);
    }
}
