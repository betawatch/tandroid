// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class l9c extends na {
    public final TLRPC.TL_forumTopic c;

    public l9c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l9c.class == obj.getClass()) {
            l9c l9cVar = (l9c) obj;
            int i = this.a;
            if (i == l9cVar.a && i == 0 && this.c.id == l9cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
