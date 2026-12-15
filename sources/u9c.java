// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u9c extends na {
    public final TLRPC.TL_forumTopic c;

    public u9c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u9c.class == obj.getClass()) {
            u9c u9cVar = (u9c) obj;
            int i = this.a;
            if (i == u9cVar.a && i == 0 && this.c.id == u9cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
