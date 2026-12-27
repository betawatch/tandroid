// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class gb4 {
    public final ArrayList a = new ArrayList();
    public final dv6 b = new dv6();
    public final dv6 c = new dv6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, hh7 hh7Var) {
        long E0 = hh7.E0(tL_message);
        this.a.add(ephemeralMessage);
        dv6 dv6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) dv6Var.f(E0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            dv6Var.k(E0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        dv6 dv6Var2 = this.c;
        ArrayList arrayList = (ArrayList) dv6Var2.f(E0);
        if (arrayList == null) {
            arrayList = cz6.r(dv6Var2, E0);
        }
        arrayList.add(hh7Var);
    }
}
