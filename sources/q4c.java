// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class q4c extends ja {
    public final TLRPC.TL_forumTopic c;

    public q4c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q4c.class == obj.getClass()) {
            q4c q4cVar = (q4c) obj;
            int i = this.a;
            if (i == q4cVar.a && i == 0 && this.c.id == q4cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
