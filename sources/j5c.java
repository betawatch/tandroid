// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class j5c extends ka {
    public final TLRPC.TL_forumTopic c;

    public j5c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j5c.class == obj.getClass()) {
            j5c j5cVar = (j5c) obj;
            int i = this.a;
            if (i == j5cVar.a && i == 0 && this.c.id == j5cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
