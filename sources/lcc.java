// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lcc extends na {
    public final TLRPC.TL_forumTopic c;

    public lcc(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lcc.class == obj.getClass()) {
            lcc lccVar = (lcc) obj;
            int i = this.a;
            if (i == lccVar.a && i == 0 && this.c.id == lccVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
