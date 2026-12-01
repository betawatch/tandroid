// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
