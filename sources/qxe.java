// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qxe extends la {
    public final TLRPC.TL_forumTopic c;

    public qxe(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qxe.class == obj.getClass()) {
            qxe qxeVar = (qxe) obj;
            int i = this.a;
            if (i == qxeVar.a && i == 0 && this.c.id == qxeVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
